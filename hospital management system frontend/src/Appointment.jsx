
import axios from 'axios';
import React, { useState } from 'react';
import { useLocation } from 'react-router';
import Cookies from 'universal-cookie';

const Appointment = () => {

    const location = useLocation();
    const d = location.state?.d;

    const [date, setDate] = useState("");
    const [time, setTime] = useState("");

    const cookies = new Cookies();
    const token = cookies.get("token");

    const createAppointment = async (e) => {
        e.preventDefault();

        try {
            const response = await axios.post(
                `http://localhost:8081/appointment/${d.id}`,
                {
                    date: date,
                    time: time
                },
                {
                    headers: {
                        Authorization: `Bearer ${token}`,
                        "Content-Type": "application/json"
                    }
                }
            );

            console.log(response.data);
            alert("Appointment created successfully!");

        } catch (error) {
            console.log(error);
            alert("Failed to create appointment");
        }
    };

    return (
        <div>
            <h1 className="text-center text-4xl">
                Create Appointment
            </h1>

            <div className="flex justify-center items-center">
                <form onSubmit={createAppointment}
                    className="flex flex-col gap-4 w-96 p-5">

                    <label>Appointment Date</label>
                    <input
                        type="date"
                        value={date}
                        onChange={(e) => setDate(e.target.value)}
                        required
                        className="border p-2 rounded"
                        min={new Date().toISOString().split("T")[0]}
                    />

                    <label>Appointment Time</label>
                    <input
                        type="time"
                        value={time}
                        onChange={(e) => setTime(e.target.value)}
                        required
                        className="border p-2 rounded"
                    />

                    <button
                        type="submit"
                        className="bg-blue-500 text-white p-2 rounded">
                        Book Appointment
                    </button>

                </form>
            </div>
        </div>
    );
};

export default Appointment;
