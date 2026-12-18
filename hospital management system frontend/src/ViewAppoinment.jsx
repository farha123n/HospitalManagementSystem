import axios from "axios";
import React, { useState } from "react";
import { useLocation, useNavigate } from "react-router";
import Cookies from "universal-cookie";

const cookies = new Cookies();

const TIME_SLOTS = [
    "09:00", "09:30", "10:00", "10:30", "11:00", "11:30",
    "14:00", "14:30", "15:00", "15:30", "16:00", "16:30",
];

const BookAppointment = () => {
    const { state } = useLocation();
    const navigate = useNavigate();
    const d = state?.d;

    const [date, setDate] = useState("");
    const [time, setTime] = useState("");
    const [reason, setReason] = useState("");
    const [loading, setLoading] = useState(false);
    const [message, setMessage] = useState({ type: "", text: "" });

    const today = new Date().toISOString().split("T")[0];

    // If the page is opened directly without choosing a doctor
    if (!d) {
        return (
            <div className="max-w-md mx-auto mt-20 text-center bg-white p-8 rounded-2xl shadow">
                <div className="text-5xl mb-3">🩺</div>
                <h2 className="text-xl font-semibold text-gray-800">No doctor selected</h2>
                <p className="text-gray-500 mt-1">Please choose a doctor first.</p>
                <button
                    onClick={() => navigate("/")}
                    className="mt-5 px-6 py-2.5 rounded-full bg-blue-600 text-white font-medium hover:bg-blue-700 transition"
                >
                    Go to Doctor List
                </button>
            </div>
        );
    }

    const handleSubmit = async (e) => {
        e.preventDefault();
        if (!date || !time) {
            setMessage({ type: "error", text: "Please choose a date and a time slot." });
            return;
        }

        setLoading(true);
        setMessage({ type: "", text: "" });

        try {
            const token = cookies.get("token");
            await axios.post(
                "http://localhost:8081/appointment",
                {
                    doctorId: d.id,
                    appointmentDate: date,
                    appointmentTime: time,
                    reason,
                },
                { headers: { Authorization: `Bearer ${token}` } }
            );
            setMessage({ type: "success", text: "Appointment booked successfully!" });
            setDate("");
            setTime("");
            setReason("");
        } catch (err) {
            console.error(err);
            setMessage({ type: "error", text: "Booking failed. Please try again." });
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="min-h-screen bg-gray-50 py-10 px-4">
            <div className="max-w-5xl mx-auto">
                {/* Back link */}
                <button
                    onClick={() => navigate(-1)}
                    className="text-sm text-gray-500 hover:text-blue-600 mb-6"
                >
                    ← Back to doctors
                </button>

                <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
                    {/* Doctor card */}
                    <div className="bg-white rounded-2xl shadow-md overflow-hidden h-fit">
                        <div className="h-24 bg-gradient-to-br from-blue-600 to-teal-400" />
                        <div className="flex flex-col items-center text-center px-6 pb-6">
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
                                className="w-28 h-28 -mt-14 rounded-full object-cover border-4 border-white shadow-md bg-white"
                            />
                            <h3 className="mt-3 text-xl font-semibold text-gray-800">
                                Dr. {d.username}
                            </h3>
                            <span className="mt-2 px-3 py-1 text-sm font-medium text-blue-600 bg-blue-50 rounded-full">
                                {d.speciality || "General"}
                            </span>

                            <div className="w-full mt-5 pt-5 border-t border-gray-100 space-y-2 text-sm text-gray-600 text-left">
                                <p>🎓 {d.education || "N/A"}</p>
                                <p>📞 {d.phoneNumber || "N/A"}</p>
                            </div>
                        </div>
                    </div>

                    {/* Booking form */}
                    <form
                        onSubmit={handleSubmit}
                        className="lg:col-span-2 bg-white rounded-2xl shadow-md p-6 sm:p-8"
                    >
                        <h2 className="text-2xl font-bold text-gray-800">Book an Appointment</h2>
                        <p className="text-gray-500 mt-1 mb-6">
                            Choose a date and time that works for you.
                        </p>

                        {/* Date */}
                        <label className="block text-sm font-medium text-gray-700 mb-2">
                            Date
                        </label>
                        <input
                            type="date"
                            min={today}
                            value={date}
                            onChange={(e) => setDate(e.target.value)}
                            className="w-full px-4 py-3 rounded-xl border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
                        />

                        {/* Time slots */}
                        <label className="block text-sm font-medium text-gray-700 mt-6 mb-2">
                            Time Slot
                        </label>
                        <div className="grid grid-cols-3 sm:grid-cols-4 md:grid-cols-6 gap-2">
                            {TIME_SLOTS.map((slot) => (
                                <button
                                    type="button"
                                    key={slot}
                                    onClick={() => setTime(slot)}
                                    className={`py-2 rounded-lg text-sm font-medium border transition ${
                                        time === slot
                                            ? "bg-blue-600 text-white border-blue-600"
                                            : "bg-white text-gray-700 border-gray-300 hover:border-blue-500 hover:text-blue-600"
                                    }`}
                                >
                                    {slot}
                                </button>
                            ))}
                        </div>

                        {/* Reason */}
                        <label className="block text-sm font-medium text-gray-700 mt-6 mb-2">
                            Reason for visit <span className="text-gray-400">(optional)</span>
                        </label>
                        <textarea
                            rows="4"
                            value={reason}
                            onChange={(e) => setReason(e.target.value)}
                            placeholder="Briefly describe your symptoms or reason..."
                            className="w-full px-4 py-3 rounded-xl border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500 resize-none"
                        />

                        {/* Message */}
                        {message.text && (
                            <div
                                className={`mt-5 px-4 py-3 rounded-xl text-sm font-medium ${
                                    message.type === "success"
                                        ? "bg-green-50 text-green-700"
                                        : "bg-red-50 text-red-700"
                                }`}
                            >
                                {message.text}
                            </div>
                        )}

                        {/* Submit */}
                        <button
                            type="submit"
                            disabled={loading}
                            className="mt-6 w-full py-3 rounded-full bg-blue-600 text-white font-semibold hover:bg-blue-700 active:scale-[0.98] transition disabled:opacity-60 disabled:cursor-not-allowed"
                        >
                            {loading ? "Booking..." : "Confirm Appointment"}
                        </button>
                    </form>
                </div>
            </div>
        </div>
    );
};

export default BookAppointment;