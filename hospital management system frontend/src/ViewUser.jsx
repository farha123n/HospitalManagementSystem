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
    const updateUser=async()=>{

    }
   
    useEffect(()=>{
     fetchAllUsers()
    },[])
    return (
        <div className='p-4'>
        <p className='text-gray-600 font-light text-sm '>User/patient</p>
          <div className='font-bold text-3xl p-0.5'>
            Patient
        </div>
        <p className='text-gray-600 font-light text-sm '>
            edit,view or delete user or promote to doctor
        </p>
        <ul className='m-2'>
          total patient  {users.length}
        </ul>
        <table className='m-auto bg-blue-100 p-3'>
                  <thead>
            <tr>
                <th className='w-4xl text-center p-2' >Patient ID</th>
                <th className='w-4xl text-center p-2'>Patient Name</th>
                <th className='w-4xl text-center p-2'>Email</th>
                
                <th className='w-4xl text-center p-2'>Action</th>
                <th className='w-4xl text-center p-2'>Change to Doctor</th>
            </tr>
        </thead>
        <tbody className='bg-blue-50'>
    {users.map(user => (
        <tr className='text-center' key={user.id}>
            <td className='text-center'>{user.id}</td>
            <td className='text-center'>{user.username}</td>
            <td className='text-center'>{user.email}</td>

            <td>
                <button onClick={() => handleEdit(user.id)}>
                   <Link to={`/edit/${user.id}`}>Edit</Link> 
                </button>
                  <p></p>
                <button onClick={() => handleDelete(user.id)}>
                    Delete
                </button>
                   <p></p>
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
        
        </div>
      
    );
};

export default ViewUser;