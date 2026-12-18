
import axios from 'axios';
import React, { useEffect, useState } from 'react';
import Cookies from 'universal-cookie';

const CrudDoctor = () => {
    
      const cookies = new Cookies();
    const [doctor, setDoctor] = useState([]);
    const [editDoctor, setEditDoctor] = useState(null);
  
    const [formData, setFormData] = useState({
        name: '',
        speciality: '',
        phone: '',
        education: ''
    });
    
    // Get all doctors
    const getDoctorInfo = async () => {
        const token=cookies.get("token")
        try {
            const response = await axios.get(
                "http://localhost:8081/d/admin/doctor",{
                headers:{
                    'Authorization':`Bearer ${token}`
                }
            }
            );
            console.log(response.data)

            if (Array.isArray(response.data)) {
                setDoctor(response.data);
            }

        } catch (e) {
            alert("Doctor data failed to receive");
            console.error(e);
        }
    };
        
    useEffect(() => {
        getDoctorInfo();
    }, []);

    // Delete doctor
    const deleteDoctor = async (id) => {
        const token = cookies.get("token");

        try {
            await axios.delete(
                `http://localhost:8081/d/admin/${id}`,  {
                    headers: {
                        Authorization: `Bearer ${token}`,
                        "Content-Type": "application/json"
                    }
                }
            );

            alert("Doctor deleted successfully");
            getDoctorInfo();

        } catch (e) {
            alert("Delete failed");
            console.error(e);
        }
    };

    // Select doctor for editing
    const handleEdit = (doc) => {
        setEditDoctor(doc);
        setFormData({
            name: doc.username || '',
            speciality: doc.speciality || '',
            phone: doc.phone || '',
            education: doc.education || ''
        });
    };

    // Handle input
    const handleChange = (e) => {
        setFormData({
            ...formData,
            [e.target.name]: e.target.value
        });
    };

    // Update doctor
    const updateDoctor = async (e) => {
    e.preventDefault();
    const token = cookies.get("token");   // add this
     console.log(formData)
    try {
        await axios.put(
            `http://localhost:8081/d/admin/${editDoctor.id}`,
            formData,
            {
                headers: {
                    Authorization: `Bearer ${token}`,
                    "Content-Type": "application/json",
                },
            }
        );
        alert("Doctor updated successfully");
        setEditDoctor(null);
        getDoctorInfo();
    } catch (e) {
        alert("Update failed");
        console.error(e);
    }
};

    return (
        <div className="min-h-screen bg-slate-50 py-10 px-4">
    <div className="mx-auto max-w-6xl">

        {/* Header */}
        <div className="mb-6 flex flex-col gap-1">
            <h2 className="text-3xl font-bold text-slate-800">Doctor Management</h2>
            <p className="text-sm text-slate-500">
                {doctor.length} doctor{doctor.length !== 1 && "s"} registered
            </p>
        </div>

        {/* Doctor Table */}
        <div className="overflow-hidden rounded-2xl bg-white shadow-sm ring-1 ring-slate-200">
            <div className="overflow-x-auto">
                <table className="min-w-full text-left text-sm">
                    <thead className="bg-slate-50 text-xs uppercase tracking-wider text-slate-500">
                        <tr>
                            <th className="px-6 py-4 font-semibold">ID</th>
                             <th className="px-6 py-4 font-semibold">Image</th>
                            <th className="px-6 py-4 font-semibold">Doctor</th>
                            <th className="px-6 py-4 font-semibold">Speciality</th>
                            <th className="px-6 py-4 font-semibold">Phone</th>
                            <th className="px-6 py-4 font-semibold">Education</th>
                            <th className="px-6 py-4 text-right font-semibold">Actions</th>
                        </tr>
                    </thead>

                    <tbody className="divide-y divide-slate-100">
                        {doctor.length === 0 ? (
                            <tr>
                                <td colSpan="7" className="px-6 py-16 text-center text-slate-400">
                                    No doctors added yet.
                                </td>
                            </tr>
                        ) : (
                            doctor.map((doc) => (
                                <tr key={doc.id} className="transition hover:bg-blue-50/50">
                                    <td className="px-6 py-4 text-slate-400">#{doc.id}</td>
                                     <td>
                                <img
                                    src={
                                        doc.imageUrl
                                            ? `http://localhost:8081${doc.imageUrl}`
                                            : "/default-avatar.png"
                                    }
                                    alt="Doctor"
                                    width="60"
                                    height="60"
                                    style={{
                                        borderRadius: "50%",
                                        objectFit: "cover"
                                    }}
                                />
                            </td>
                                    <td className="px-6 py-4">
                                        <div className="flex items-center gap-3">
                                            <div className="flex h-10 w-10 shrink-0 items-center justify-center rounded-full bg-gradient-to-br from-blue-500 to-indigo-600 text-sm font-semibold text-white">
                                                {(doc.username || "?")
                                                    .split(" ")
                                                    .filter(Boolean)
                                                    .map((n) => n[0])
                                                    .slice(0, 2)
                                                    .join("")
                                                    .toUpperCase()}
                                            </div>
                                            <span className="font-medium text-slate-800">{doc.username}</span>
                                        </div>
                                    </td>

                                    <td className="px-6 py-4">
                                        <span className="inline-flex rounded-full bg-blue-100 px-3 py-1 text-xs font-medium text-blue-700">
                                            {doc.speciality || "—"}
                                        </span>
                                    </td>

                                    <td className="px-6 py-4 text-slate-700">{doc.phone || "—"}</td>
                                    <td className="px-6 py-4 text-slate-500">{doc.education || "—"}</td>

                                    <td className="whitespace-nowrap px-6 py-4 text-right">
                                        <button
                                            className="mr-2 rounded-lg border border-blue-200 px-3 py-1.5 text-xs font-medium text-blue-600 transition hover:bg-blue-600 hover:text-white"
                                            onClick={() => handleEdit(doc)}
                                        >
                                            Edit
                                        </button>
                                        <button
                                            className="rounded-lg border border-red-200 px-3 py-1.5 text-xs font-medium text-red-600 transition hover:bg-red-600 hover:text-white"
                                            onClick={() => {
                                                if (window.confirm(`Delete ${doc.username}?`)) {
                                                    deleteDoctor(doc.id);
                                                }
                                            }}
                                        >
                                            Delete
                                        </button>
                                    </td>
                                </tr>
                            ))
                        )}
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    {/* Update Modal */}
    {editDoctor && (
        <div
            className="fixed inset-0 z-50 flex items-center justify-center bg-slate-900/50 p-4 backdrop-blur-sm"
            onClick={() => setEditDoctor(null)}
        >
            <div
                className="w-full max-w-lg rounded-2xl bg-white shadow-xl"
                onClick={(e) => e.stopPropagation()}
            >
                <form onSubmit={updateDoctor}>

                    {/* Modal Header */}
                    <div className="flex items-center justify-between border-b border-slate-100 px-6 py-4">
                        <div>
                            <h3 className="text-lg font-bold text-slate-800">Update Doctor</h3>
                            <p className="text-xs text-slate-400">ID #{editDoctor.id}</p>
                        </div>
                        <button
                            type="button"
                            className="rounded-lg p-2 text-slate-400 hover:bg-slate-100 hover:text-slate-600"
                            onClick={() => setEditDoctor(null)}
                        >
                            ✕
                        </button>
                    </div>

                    {/* Modal Body */}
                    <div className="grid grid-cols-1 gap-4 px-6 py-5 sm:grid-cols-2">
                        <div className="sm:col-span-2">
                            <label className="mb-1 block text-sm font-medium text-slate-700">Name</label>
                           <input
                           className="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm outline-none focus:border-blue-500 focus:ring-2 focus:ring-blue-200"
                            name="name"
                            value={formData.name}
                            onChange={handleChange}
                            required
/>
                        </div>

                        <div>
                            <label className="mb-1 block text-sm font-medium text-slate-700">Speciality</label>
                            <input
                                className="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm outline-none focus:border-blue-500 focus:ring-2 focus:ring-blue-200"
                                name="speciality"
                                value={formData.speciality}
                                onChange={handleChange}
                            />
                        </div>

                        <div>
                            <label className="mb-1 block text-sm font-medium text-slate-700">Phone</label>
                            <input
                                type="tel"
                                className="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm outline-none focus:border-blue-500 focus:ring-2 focus:ring-blue-200"
                                name="phone"
                                value={formData.phone}
                                onChange={handleChange}
                            />
                        </div>

                        <div className="sm:col-span-2">
                            <label className="mb-1 block text-sm font-medium text-slate-700">Education</label>
                            <input
                                className="w-full rounded-lg border border-slate-300 px-3 py-2 text-sm outline-none focus:border-blue-500 focus:ring-2 focus:ring-blue-200"
                                name="education"
                                value={formData.education}
                                onChange={handleChange}
                            />
                        </div>
                    </div>

                    {/* Modal Footer */}
                    <div className="flex justify-end gap-2 border-t border-slate-100 px-6 py-4">
                        <button
                            type="button"
                            className="rounded-lg bg-slate-100 px-4 py-2 text-sm font-medium text-slate-700 hover:bg-slate-200"
                            onClick={() => setEditDoctor(null)}
                        >
                            Cancel
                        </button>
                        <button
                            type="submit"
                            className="rounded-lg bg-blue-600 px-5 py-2 text-sm font-medium text-white shadow-sm hover:bg-blue-700"
                        >
                            Save Changes
                        </button>
                    </div>
                </form>
            </div>
        </div>
    )}
</div>

    );
};

export default CrudDoctor;
