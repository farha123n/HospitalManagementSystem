
import axios from 'axios';
import React, { useEffect, useState } from 'react';
import Cookies from 'universal-cookie';

const CrudDoctor = () => {
    
      const cookies = new Cookies();
    const [doctor, setDoctor] = useState([]);
    const [editDoctor, setEditDoctor] = useState(null);
  
    const [formData, setFormData] = useState({
        username: '',
        speciality: '',
        phoneNumber: '',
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
           const token=cookies.get("token")
        if (!window.confirm("Are you sure you want to delete?")) {
            return;
        }
        console.log(token)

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
     const token=cookies.get("token")
        setFormData({
            name: doc.name || '',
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

        try {
            await axios.put(
                `http://localhost:8081/d/doctor/${editDoctor.id}`,
                formData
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
        <div className="container mt-4">

            <h2>Doctor Management</h2>

            {/* Doctor Table */}
            <table className="table table-bordered table-striped">

                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Speciality</th>
                        <th>Phone</th>
                        <th>Education</th>
                        <th>Actions</th>
                    </tr>
                </thead>

                <tbody>

                    {doctor.map((doc) => (
                        <tr key={doc.id}>
                            <td>{doc.id}</td>
                            <td>{doc.username}</td>
                            <td>{doc.speciality}</td>
                            <td>{doc.phoneNumber}</td>
                            <td>{doc.education}</td>

                            <td>
                                <button
                                    className="btn btn-primary btn-sm me-2"
                                    onClick={() => handleEdit(doc)}
                                >
                                    Edit
                                </button>

                                <button
                                    className="btn btn-danger btn-sm"
                                    onClick={() => deleteDoctor(doc.id)}
                                >
                                    Delete
                                </button>
                            </td>
                        </tr>
                    ))}

                </tbody>
            </table>

            {/* Update Form */}
            {editDoctor && (

                <div className="mt-4">

                    <h3>Update Doctor</h3>

                    <form onSubmit={updateDoctor}>

                        <div className="mb-3">
                            <label>Name</label>
                            <input
                                className="form-control"
                                name="username"
                                value={formData.username}
                                onChange={handleChange}
                            />
                        </div>

                        <div className="mb-3">
                            <label>Speciality</label>
                            <input
                                className="form-control"
                                name="speciality"
                                value={formData.speciality}
                                onChange={handleChange}
                            />
                        </div>

                        <div className="mb-3">
                            <label>Phone</label>
                            <input
                                className="form-control"
                                name="phoneNumber"
                                value={formData.phoneNumber}
                                onChange={handleChange}
                            />
                        </div>

                        <div className="mb-3">
                            <label>Education</label>
                            <input
                                className="form-control"
                                name="education"
                                value={formData.education}
                                onChange={handleChange}
                            />
                        </div>

                        <button
                            type="submit"
                            className="btn btn-success me-2"
                        >
                            Update Doctor
                        </button>

                        <button
                            type="button"
                            className="btn btn-secondary"
                            onClick={() => setEditDoctor(null)}
                        >
                            Cancel
                        </button>

                    </form>
                </div>
            )}

        </div>
    );
};

export default CrudDoctor;
