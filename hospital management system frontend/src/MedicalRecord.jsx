import React, { useEffect, useMemo, useState } from 'react';
import Cookies from 'universal-cookie';

// Change these to match your Spring Boot controllers
const API_BASE = 'http://localhost:8081/';
const RECORDS_URL = `${API_BASE}medicalRecord/`;
const PATIENTS_URL = `${API_BASE}patient/`;
const DOCTORS_URL = `${API_BASE}d/doctor`;

const emptyForm = {
    id: null,
    diagnosis: '',
    notes: '',
    visitDate: '',
    doctorId: '',
    patientId: '',
};

// Works whether your entities use "name" or "firstName"/"lastName"
const displayName = (person) => {
    if (!person) return '—';
    const user = person.userEntity || person; // look inside userEntity if it exists
    const name =
        user.name ||
        [user.firstName, user.lastName].filter(Boolean).join(' ') ||
        user.username;
    return name || `#${person.id}`;
};

const MedicalRecord = () => {
    const [records, setRecords] = useState([]);
    const [patients, setPatients] = useState([]);
    const [doctors, setDoctors] = useState([]);
    const [form, setForm] = useState(emptyForm);
    const [errors, setErrors] = useState({});
    const [search, setSearch] = useState('');
    const [loading, setLoading] = useState(true);
    const [message, setMessage] = useState(null); // { type: 'success' | 'error', text }
    const [showForm, setShowForm] = useState(false);
    const [selected, setSelected] = useState(null);
      console.log("hello")
    const loadAll = async () => {
        setLoading(true);
        const cookies=new Cookies();
         const token=cookies.get("token")
         const options = { headers: { Authorization: `Bearer ${token}` } };
        try {
            const [r, p, d] = await Promise.all([
                fetch(RECORDS_URL,options).then((res) => res.json(),),
                fetch(PATIENTS_URL,options).then((res) => res.json()),
                fetch(DOCTORS_URL,options).then((res) => res.json()),
            ]);
            setRecords(r);
            setPatients(p);
            setDoctors(d);
            console.log(p)
            console.log(d)
        } catch (err) {
            setMessage({ type: 'error', text: 'Could not load data from the server.' });
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        loadAll();
    }, []);

    const filtered = useMemo(() => {
        const q = search.toLowerCase().trim();
        if (!q) return records;
        return records.filter(
            (r) =>
                r.diagnosis?.toLowerCase().includes(q) ||
                displayName(r.patientEntity).toLowerCase().includes(q) ||
                displayName(r.doctorEntity).toLowerCase().includes(q)
        );
    }, [records, search]);

    const handleChange = (e) => {
        const { name, value } = e.target;
        setForm((prev) => ({ ...prev, [name]: value }));
        setErrors((prev) => ({ ...prev, [name]: undefined }));
    };

    const validate = () => {
        const e = {};
        if (!form.diagnosis.trim()) e.diagnosis = 'Diagnosis is required';
        if (!form.visitDate) e.visitDate = 'Visit date is required';
        if (!form.patientId) e.patientId = 'Patient is required';
        setErrors(e);
        return Object.keys(e).length === 0;
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        if (!validate()) return;

        const payload = {
            diagnosis: form.diagnosis,
            notes: form.notes,
            visitDate: form.visitDate, // "YYYY-MM-DD" maps to LocalDate
            patientEntity: { id: Number(form.patientId) },
            doctorEntity: form.doctorId ? { id: Number(form.doctorId) } : null,
        };

        const isEdit = form.id !== null;
        try {
            const res = await fetch(isEdit ? `${RECORDS_URL}/${form.id}` : RECORDS_URL, {
                method: isEdit ? 'PUT' : 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(payload),
            });
            if (!res.ok) throw new Error();
            setMessage({ type: 'success', text: isEdit ? 'Record updated.' : 'Record added.' });
            resetForm();
            loadAll();
        } catch {
            setMessage({ type: 'error', text: 'Saving failed. Check the server and try again.' });
        }
    };

    const handleEdit = (record) => {
        setForm({
            id: record.id,
            diagnosis: record.diagnosis || '',
            notes: record.notes || '',
            visitDate: record.visitDate || '',
            doctorId: record.doctorEntity?.id ?? '',
            patientId: record.patientEntity?.id ?? '',
        });
        setErrors({});
        setShowForm(true);
        window.scrollTo({ top: 0, behavior: 'smooth' });
    };

    const handleDelete = async (id) => {
        if (!window.confirm('Delete this medical record? This cannot be undone.')) return;
        try {
            const res = await fetch(`${RECORDS_URL}/${id}`, { method: 'DELETE' });
            if (!res.ok) throw new Error();
            setMessage({ type: 'success', text: 'Record deleted.' });
            if (selected?.id === id) setSelected(null);
            loadAll();
        } catch {
            setMessage({ type: 'error', text: 'Delete failed.' });
        }
    };

    const resetForm = () => {
        setForm(emptyForm);
        setErrors({});
        setShowForm(false);
    };

    const inputClass = (field) =>
        `w-full rounded-lg border px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500 ${
            errors[field] ? 'border-red-500' : 'border-gray-300'
        }`;

    return (
        <div className="min-h-screen bg-gray-50 p-6">
            <div className="mx-auto max-w-6xl space-y-6">
                {/* Header */}
                <div className="flex flex-wrap items-center justify-between gap-4">
                    <div>
                        <h1 className="text-2xl font-bold text-gray-800">Medical Records</h1>
                        <p className="text-sm text-gray-500">
                            {records.length} record{records.length !== 1 && 's'} in total
                        </p>
                    </div>
                    <button
                        onClick={() => (showForm ? resetForm() : setShowForm(true))}
                        className="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
                    >
                        {showForm ? 'Close form' : '+ New Record'}
                    </button>
                </div>

                {/* Alert */}
                {message && (
                    <div
                        className={`flex items-center justify-between rounded-lg px-4 py-3 text-sm ${
                            message.type === 'success'
                                ? 'bg-green-100 text-green-800'
                                : 'bg-red-100 text-red-800'
                        }`}
                    >
                        <span>{message.text}</span>
                        <button onClick={() => setMessage(null)} className="font-bold">
                            ×
                        </button>
                    </div>
                )}

                {/* Form */}
                {showForm && (
                    <form
                        onSubmit={handleSubmit}
                        className="grid gap-4 rounded-xl bg-white p-6 shadow md:grid-cols-2"
                    >
                        <h2 className="text-lg font-semibold text-gray-700 md:col-span-2">
                            {form.id ? `Edit Record #${form.id}` : 'Add New Record'}
                        </h2>

                        <div>
                            <label className="mb-1 block text-sm font-medium text-gray-600">
                                Patient *
                            </label>
                            <select
                                name="patientId"
                                value={form.patientId}
                                onChange={handleChange}
                                className={inputClass('patientId')}
                            >
                                <option value="">Select patient</option>
                                {patients.map((p) => (
                                    <option key={p.id} value={p.id}>
                                        {displayName(p)}
                                    </option>
                                ))}
                            </select>
                            {errors.patientId && (
                                <p className="mt-1 text-xs text-red-600">{errors.patientId}</p>
                            )}
                        </div>

                        <div>
                            <label className="mb-1 block text-sm font-medium text-gray-600">
                                Doctor
                            </label>
                            <select
                                name="doctorId"
                                value={form.doctorId}
                                onChange={handleChange}
                                className={inputClass('doctorId')}
                            >
                                <option value="">Select doctor</option>
                                {doctors.map((d) => (
                                    <option key={d.id} value={d.id}>
                                        {displayName(d)}
                                        {d.specialization ? ` — ${d.specialization}` : ''}
                                    </option>
                                ))}
                            </select>
                        </div>

                        <div>
                            <label className="mb-1 block text-sm font-medium text-gray-600">
                                Diagnosis *
                            </label>
                            <input
                                type="text"
                                name="diagnosis"
                                value={form.diagnosis}
                                onChange={handleChange}
                                placeholder="e.g. Type 2 Diabetes"
                                className={inputClass('diagnosis')}
                            />
                            {errors.diagnosis && (
                                <p className="mt-1 text-xs text-red-600">{errors.diagnosis}</p>
                            )}
                        </div>

                        <div>
                            <label className="mb-1 block text-sm font-medium text-gray-600">
                                Visit Date *
                            </label>
                            <input
                                type="date"
                                name="visitDate"
                                value={form.visitDate}
                                onChange={handleChange}
                                className={inputClass('visitDate')}
                            />
                            {errors.visitDate && (
                                <p className="mt-1 text-xs text-red-600">{errors.visitDate}</p>
                            )}
                        </div>

                        <div className="md:col-span-2">
                            <label className="mb-1 block text-sm font-medium text-gray-600">
                                Notes
                            </label>
                            <textarea
                                name="notes"
                                rows={3}
                                value={form.notes}
                                onChange={handleChange}
                                placeholder="Symptoms, observations, follow-up instructions…"
                                className={inputClass('notes')}
                            />
                        </div>

                        <div className="flex justify-end gap-3 md:col-span-2">
                            <button
                                type="button"
                                onClick={resetForm}
                                className="rounded-lg border border-gray-300 px-4 py-2 text-sm hover:bg-gray-100"
                            >
                                Cancel
                            </button>
                            <button
                                type="submit"
                                className="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
                            >
                                {form.id ? 'Update Record' : 'Save Record'}
                            </button>
                        </div>
                    </form>
                )}

                {/* Search */}
                <input
                    type="text"
                    value={search}
                    onChange={(e) => setSearch(e.target.value)}
                    placeholder="Search by diagnosis, patient or doctor…"
                    className="w-full rounded-lg border border-gray-300 bg-white px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500"
                />

                {/* Table */}
                <div className="overflow-x-auto rounded-xl bg-white shadow">
                    {loading ? (
                        <p className="p-6 text-center text-gray-500">Loading records…</p>
                    ) : filtered.length === 0 ? (
                        <p className="p-6 text-center text-gray-500">No medical records found.</p>
                    ) : (
                        <table className="min-w-full text-left text-sm">
                            <thead className="bg-gray-100 text-xs uppercase text-gray-600">
                                <tr>
                                    <th className="px-4 py-3">ID</th>
                                    <th className="px-4 py-3">Patient</th>
                                    <th className="px-4 py-3">Doctor</th>
                                    <th className="px-4 py-3">Diagnosis</th>
                                    <th className="px-4 py-3">Visit Date</th>
                                    <th className="px-4 py-3">Prescription</th>
                                    <th className="px-4 py-3 text-right">Actions</th>
                                </tr>
                            </thead>
                            <tbody className="divide-y divide-gray-100">
                                {filtered.map((r) => (
                                    <tr key={r.id} className="hover:bg-gray-50">
                                        <td className="px-4 py-3 text-gray-500">#{r.id}</td>
                                        <td className="px-4 py-3 font-medium text-gray-800">
                                            {displayName(r.patientEntity)}
                                        </td>
                                        <td className="px-4 py-3">{displayName(r.doctorEntity)}</td>
                                        <td className="px-4 py-3">{r.diagnosis}</td>
                                        <td className="px-4 py-3">{r.visitDate}</td>
                                        <td className="px-4 py-3">
                                            {r.prescription ? (
                                                <span className="rounded-full bg-green-100 px-2 py-1 text-xs text-green-700">
                                                    Yes
                                                </span>
                                            ) : (
                                                <span className="rounded-full bg-gray-100 px-2 py-1 text-xs text-gray-500">
                                                    None
                                                </span>
                                            )}
                                        </td>
                                        <td className="space-x-2 px-4 py-3 text-right">
                                            <button
                                                onClick={() => setSelected(r)}
                                                className="text-blue-600 hover:underline"
                                            >
                                                View
                                            </button>
                                            <button
                                                onClick={() => handleEdit(r)}
                                                className="text-amber-600 hover:underline"
                                            >
                                                Edit
                                            </button>
                                            <button
                                                onClick={() => handleDelete(r.id)}
                                                className="text-red-600 hover:underline"
                                            >
                                                Delete
                                            </button>
                                        </td>
                                    </tr>
                                ))}
                            </tbody>
                        </table>
                    )}
                </div>
            </div>

            {/* Detail modal */}
            {selected && (
                <div
                    className="fixed inset-0 z-50 flex items-center justify-center bg-black/40 p-4"
                    onClick={() => setSelected(null)}
                >
                    <div
                        className="w-full max-w-lg rounded-xl bg-white p-6 shadow-xl"
                        onClick={(e) => e.stopPropagation()}
                    >
                        <div className="mb-4 flex items-center justify-between">
                            <h3 className="text-lg font-semibold text-gray-800">
                                Medical Record #{selected.id}
                            </h3>
                            <button
                                onClick={() => setSelected(null)}
                                className="text-2xl leading-none text-gray-400 hover:text-gray-600"
                            >
                                ×
                            </button>
                        </div>
                        <dl className="grid grid-cols-3 gap-y-3 text-sm">
                            <dt className="text-gray-500">Patient</dt>
                            <dd className="col-span-2 font-medium">
                                {displayName(selected.patientEntity)}
                            </dd>
                            <dt className="text-gray-500">Doctor</dt>
                            <dd className="col-span-2">{displayName(selected.doctorEntity)}</dd>
                            <dt className="text-gray-500">Visit Date</dt>
                            <dd className="col-span-2">{selected.visitDate}</dd>
                            <dt className="text-gray-500">Diagnosis</dt>
                            <dd className="col-span-2">{selected.diagnosis}</dd>
                            <dt className="text-gray-500">Notes</dt>
                            <dd className="col-span-2 whitespace-pre-wrap">
                                {selected.notes || '—'}
                            </dd>
                            <dt className="text-gray-500">Prescription</dt>
                            <dd className="col-span-2">
                                {selected.prescription ? (
                                    <pre className="whitespace-pre-wrap rounded bg-gray-50 p-2 text-xs">
                                        {JSON.stringify(
                                            { ...selected.prescription, medicalRecord: undefined },
                                            null,
                                            2
                                        )}
                                    </pre>
                                ) : (
                                    'No prescription yet'
                                )}
                            </dd>
                        </dl>
                    </div>
                </div>
            )}
        </div>
    );
};

export default MedicalRecord;
