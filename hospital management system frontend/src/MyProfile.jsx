import axios from 'axios';
import React, { useEffect, useState } from 'react';
import Cookies from 'universal-cookie';

const MyProfile = () => {
     const cookies=new Cookies();
    const [user,setUser]=useState(null);
    const token=cookies.get("token")
    console.log("first",token)
    const fetchAllUsers=async()=>{
        try {
            const response=await axios.get('http://localhost:8081/user/profile',{
                headers:{
                    'Authorization':`Bearer ${token}`
                }
            })
            console.log("first",token)
            console.log(response.data)
            
                setUser(response.data);
            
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
            <h2>My Profile</h2>

            {user ? (
                <>
                    <p>ID: {user.id}</p>
                    <p>Username: {user.username}</p>
                    <p>Email: {user.email}</p>
                    <p>Roles: {user.roles?.join(", ")}</p>
                </>
            ) : (
                <p>Loading profile...</p>
            )}
        </div>
        
        </>
      
    );
};

export default MyProfile;