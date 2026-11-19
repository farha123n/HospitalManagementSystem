import axios from 'axios';
import React, { useEffect, useState } from 'react';
import { Link, useNavigate } from 'react-router';
import Cookies from 'universal-cookie';
import Doctor from './Doctor';

const ViewUser = () => {
    const cookies=new Cookies();
    const [users,setUsers]=useState([]);
    const token=cookies.get("token")
    const navigate=useNavigate()
    console.log("first",token)
    const fetchAllUsers=async()=>{
        try {
            const response=await axios.get('http://localhost:8081/user/',{
                headers:{
                    'Authorization':`Bearer ${token}`
                }
            })
            console.log("first",token)
            console.log(response.data)
           if (Array.isArray(response.data)) {
            const patientUsers = response.data.filter(user =>
                user.roles?.includes("PATIENT")
            );

            setUsers(patientUsers);
        }
        } catch (error) {
            console.log(error);
        }

    }
   
    useEffect(()=>{
     fetchAllUsers()
    },[])
    return (
        <>
          <div>
            this is view users page
        </div>
        <ul>
            {users.length}
        </ul>
        <table>
                  <thead>
            <tr>
                <th >User ID</th>
                <th>User Name</th>
                <th>Email</th>
                
                <th>Action</th>
                <th>Change to Doctor</th>
            </tr>
        </thead>
        <tbody>
    {users.map(user => (
        <tr key={user.id}>
            <td>{user.id}</td>
            <td>{user.username}</td>
            <td>{user.email}</td>

            <td>
                <button onClick={() => handleEdit(user.id)}>
                    Edit
                </button>

                <button onClick={() => handleDelete(user.id)}>
                    Delete
                </button>

                <button onClick={() => handleView(user.id)}>
                    View
                </button>
            </td>

            <td>
                <button onClick={() => navigate('/doctor', {
                    state: { user }
                })}>
                    Change to Doctor
                </button>
            </td>
        </tr>
    ))}
</tbody>
            </table>
        
        </>
      
    );
};

export default ViewUser;