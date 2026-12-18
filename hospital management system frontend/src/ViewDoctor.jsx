
import axios from 'axios';
import React, { useEffect, useState } from 'react';
import { Link, useNavigate } from 'react-router';
import Cookies from 'universal-cookie';

const ViewDoctor = () => {

    const [doctor, setDoctor] = useState([]);
    const cookies = new Cookies();
    const token = cookies.get('token');
    const navigate=useNavigate()
    const [search, setSearch] = useState("");
const [speciality, setSpeciality] = useState("All");

const specialities = [
    "All",
    ...new Set(doctor.map((d) => d.speciality).filter(Boolean)),
];

const filtered = doctor.filter((d) => {
    const q = search.toLowerCase();
    const matchesSearch =
        d.username?.toLowerCase().includes(q) ||
        d.speciality?.toLowerCase().includes(q);
    const matchesSpeciality =
        speciality === "All" || d.speciality === speciality;
    return matchesSearch && matchesSpeciality;
});
    const fetchAllDoctor = async () => {
        try {
            const response = await axios.get(
                "http://localhost:8081/d/doctor",
                {
                   
                }
            );

            if (Array.isArray(response.data)) {
                setDoctor(response.data);
            }

            console.log("Doctor response:", response.data);

        } catch (e) {
            console.log("error", e);
        }
    };

    useEffect(() => {
        fetchAllDoctor();
    }, []);

    if (doctor.length === 0) {
        return <div>No doctors found</div>;
    }

    return (
    <div className="max-w-7xl mx-auto px-4 py-10">

        {/* Header */}
        <div className="text-center mb-8">
            <h2 className="text-3xl font-bold text-gray-800">Find Your Doctor</h2>
            <p className="text-gray-500 mt-1">
                Browse our specialists and book an appointment
            </p>
        </div>

        {/* Search + filter */}
        <div className="flex flex-col md:flex-row gap-3 justify-center mb-6">
            <input
                type="text"
                placeholder="Search by name or speciality..."
                value={search}
                onChange={(e) => setSearch(e.target.value)}
                className="w-full md:w-1/2 px-5 py-3 rounded-full border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent"
            />
            <select
                value={speciality}
                onChange={(e) => setSpeciality(e.target.value)}
                className="w-full md:w-1/4 px-5 py-3 rounded-full border border-gray-300 bg-white focus:outline-none focus:ring-2 focus:ring-blue-500"
            >
                {specialities.map((s) => (
                    <option key={s} value={s}>
                        {s}
                    </option>
                ))}
            </select>
        </div>

        <p className="text-sm text-gray-500 mb-4">
            Showing {filtered.length} of {doctor.length} doctors
        </p>

        {/* Cards */}
        {filtered.length === 0 ? (
            <div className="text-center text-gray-500 py-16">
                <h5 className="text-lg font-semibold">No doctors found</h5>
                <p>Try a different name or speciality.</p>
            </div>
        ) : (
            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
                {filtered.map((d) => (
                    <div
                        key={d.id}
                        className="bg-white rounded-2xl shadow-md hover:shadow-xl hover:-translate-y-1 transition duration-200 flex flex-col overflow-hidden"
                    >
                        {/* Top band */}
                        <div className="h-20 bg-gradient-to-br from-blue-600 to-teal-400" />

                        <div className="flex flex-col items-center text-center px-5 pb-5 flex-1">
                            <img
                                src={
                                    d.imageUrl
                                        ? `http://localhost:8081${d.imageUrl}`
                                        : "/default-avatar.png"
                                }
                                onError={(e) => {
                                    e.currentTarget.src = "/default-avatar.png";
                                }}
                                alt={d.username}
                                className="w-24 h-24 -mt-12 rounded-full object-cover border-4 border-white shadow-md bg-white"
                            />

                            <h5 className="mt-3 text-lg font-semibold text-gray-800">
                                Dr. {d.username}
                            </h5>

                            <span className="mt-2 px-3 py-1 text-sm font-medium text-blue-600 bg-blue-50 rounded-full">
                                {d.speciality || "General"}
                            </span>

                            <div className="mt-4 space-y-1 text-sm text-gray-500">
                                <p>🎓 {d.education || "N/A"}</p>
                                <p>📞 {d.phoneNumber || "N/A"}</p>
                            </div>

                            <button
                                onClick={() =>
                                    navigate("/appointments", {
                                        state: { d },
                                    })
                                }
                                className="mt-auto w-full pt-0 translate-y-0"
                            >
                                <span className="block mt-5 w-full py-2.5 rounded-full bg-blue-600 text-white font-medium hover:bg-blue-700 active:scale-95 transition">
                                    Make Appointment
                                </span>
                            </button>
                        </div>
                    </div>
                ))}
            </div>
        )}
    </div>
);

    
};

export default ViewDoctor;
