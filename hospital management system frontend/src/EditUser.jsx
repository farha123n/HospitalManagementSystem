import axios from "axios";
import React, { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router";
import Cookies from "universal-cookie";

const API = "http://localhost:8081";

const EditUser = () => {
    const { id } = useParams();
    const navigate = useNavigate();
    const cookies = new Cookies();
    const token = cookies.get("token");
    const authHeader = { headers: { Authorization: `Bearer ${token}` } };

    const [formData, setFormData] = useState({ username: "", email: "" });
    const [loading, setLoading] = useState(true);
    const [saving, setSaving] = useState(false);
    const [error, setError] = useState("");

    // Load the user
    useEffect(() => {
        const fetchUser = async () => {
            try {
                const res = await axios.get(`http://localhost:8081/user/${id}`, authHeader);
                setFormData({
                    username: res.data.username || "",
                    email: res.data.email || "",
                });
            } catch (err) {
                console.log(err);
                setError("Could not load this user.");
            } finally {
                setLoading(false);
            }
        };
        fetchUser();
    }, [id]);

    const handleChange = (e) => {
        setFormData({ ...formData, [e.target.name]: e.target.value });
    };

    // Save changes
    const handleSubmit = async (e) => {
        e.preventDefault();
        setSaving(true);
        setError("");
        try {
            await axios.put(`http://localhost:8081/user/${id}`, formData, authHeader);
            navigate(-1); // back to the users list
        } catch (err) {
            console.log(err);
            setError("Failed to save changes. Please try again.");
        } finally {
            setSaving(false);
        }
    };

    const initials = (formData.username || "?")
        .split(" ")
        .filter(Boolean)
        .map((n) => n[0])
        .slice(0, 2)
        .join("")
        .toUpperCase();

    return (
        <div className="min-h-screen bg-slate-100 px-4 py-10">
            <div className="mx-auto max-w-xl">

                {/* Back link */}
                <button
                    onClick={() => navigate(-1)}
                    className="mb-6 flex items-center gap-2 text-sm font-medium text-slate-600 hover:text-slate-900"
                >
                    ← Back to patients
                </button>

                <div className="rounded-2xl bg-white shadow-sm ring-1 ring-slate-200">

                    {/* Header */}
                    <div className="flex items-center gap-4 border-b border-slate-200 px-6 py-5">
                        <div className="flex h-12 w-12 items-center justify-center rounded-full bg-blue-100 text-base font-bold text-blue-700">
                            {initials}
                        </div>
                        <div>
                            <h1 className="text-xl font-bold text-slate-900">Edit patient</h1>
                            <p className="text-sm text-slate-500">ID #{id}</p>
                        </div>
                    </div>

                    {loading ? (
                        <p className="px-6 py-12 text-center text-slate-400">Loading...</p>
                    ) : (
                        <form onSubmit={handleSubmit}>
                            <div className="space-y-5 px-6 py-6">
                                {error && (
                                    <div className="rounded-lg bg-red-50 px-4 py-3 text-sm text-red-700 ring-1 ring-red-200">
                                        {error}
                                    </div>
                                )}

                                <div>
                                    <label htmlFor="username" className="mb-1.5 block text-sm font-semibold text-slate-700">
                                        User name
                                    </label>
                                    <input
                                        id="username"
                                        name="username"
                                        value={formData.username}
                                        onChange={handleChange}
                                        required
                                        className="h-11 w-full rounded-lg border border-slate-300 px-3.5 text-sm outline-none focus:border-blue-600 focus:ring-2 focus:ring-blue-200"
                                    />
                                </div>

                                <div>
                                    <label htmlFor="email" className="mb-1.5 block text-sm font-semibold text-slate-700">
                                        Email
                                    </label>
                                    <input
                                        id="email"
                                        type="email"
                                        name="email"
                                        value={formData.email}
                                        onChange={handleChange}
                                        required
                                        className="h-11 w-full rounded-lg border border-slate-300 px-3.5 text-sm outline-none focus:border-blue-600 focus:ring-2 focus:ring-blue-200"
                                    />
                                </div>
                            </div>

                            {/* Footer */}
                            <div className="flex justify-end gap-3 border-t border-slate-200 px-6 py-4">
                                <button
                                    type="button"
                                    onClick={() => navigate(-1)}
                                    className="h-11 rounded-lg border border-slate-300 px-5 text-sm font-semibold text-slate-700 hover:bg-slate-50"
                                >
                                    Cancel
                                </button>
                                <button
                                    type="submit"
                                    disabled={saving}
                                    className="h-11 rounded-lg bg-blue-600 px-6 text-sm font-semibold text-white hover:bg-blue-700 disabled:opacity-60"
                                >
                                    {saving ? "Saving..." : "Save changes"}
                                </button>
                            </div>
                        </form>
                    )}
                </div>
            </div>
        </div>
    );
};
export default EditUser;