
import axios from 'axios';
import React, { useEffect, useState } from 'react';
import { Link, useNavigate } from 'react-router';
import Cookies from 'universal-cookie';

const ViewDoctor = () => {

    const [doctor, setDoctor] = useState([]);
    const cookies = new Cookies();
    const token = cookies.get('token');
    const navigate=useNavigate()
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
        <div className="container mt-4">

            <h2>Doctor List</h2>

            <table className="table table-bordered table-striped">

                <thead>
                    <tr>
                        <th>Image</th>
                        <th>Name</th>
                        <th>Speciality</th>
                        <th>Phone</th>
                        <th>Education</th>
                        <th>Action</th>
                    </tr>
                </thead>

                <tbody>
                    {doctor.map((d) => (
                        <tr key={d.id}>

                            <td>
                                <img
                                    src={
                                        d.imageUrl
                                            ? `http://localhost:8081${d.imageUrl}`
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

                            <td>{d.username}</td>
                            <td>{d.speciality}</td>
                            <td>{d.phoneNumber || "N/A"}</td>
                            <td>{d.education || "N/A"}</td>
                             <td>  <button onClick={() => navigate('/appointment', {
                                    state: { d }
                                })}>
                                   Make Appointment
                                </button></td>   
                                        </tr>
                    ))}
                </tbody>

            </table>

        </div>
    );
};

export default ViewDoctor;
