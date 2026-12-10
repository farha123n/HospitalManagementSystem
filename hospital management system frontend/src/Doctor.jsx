import React, { useEffect } from 'react';
import axios from 'axios';
import { useLocation } from 'react-router';
import Cookies from 'universal-cookie';

const Doctor = () => {

    const location = useLocation();
    const user = location.state?.user;

    const cookies = new Cookies();
    const token = cookies.get("token");

    console.log("Selected user:", user);
const handleSubmit = async (e) => {
  e.preventDefault();
   console.log("NEW Doctor.jsx running");
  const formData = new FormData(e.currentTarget);
  const phone = formData.get("phone") ?? "";
  const speciality = formData.get("speciality") ?? "";
  const education = formData.get("education") ?? "";

  console.log({ phone, speciality, education });

  if (!user) {
    console.error("No user selected – open this page from the user list");
    return;
  }

  try {
    const response = await axios.post(
      `http://localhost:8081/d/admin/d/${user.id}`,
      { phone, speciality, education },
      { headers: { Authorization: `Bearer ${token}` } }
    );
    console.log(response.data);
  } catch (error) {
    console.error(error.response?.status, error.response?.data);
  }
};

   

  

    return (
        <div>
            <h2>Doctor Information</h2>
            
             
            
               <form  onSubmit={handleSubmit} className="space-y-4 w-1/3 m-auto "
                    >     <label htmlFor="">Doctor phone number </label>
                        <input
                            name="phone"
                            type="number"
                            placeholder="Phone"
                            required
                            className="w-full px-4 py-2 text-black placeholder-white bg-blue-500 border border-[#888888] rounded-lg focus:outline-none focus:border-[#ffcc00]"
                        />
                          
                        <p className='text-black'>Speciality</p>
                        <input
                            name="speciality"
                            type="text"
                            placeholder="Speciality"
                            className="w-full px-4 py-2 text-black placeholder-white bg-blue-500 border border-[#888888] rounded-lg focus:outline-none focus:border-[#ffcc00]"
                        />
                        <label htmlFor="">Education</label>
                        <input
                            name="education"
                            type="text"
                            placeholder="education"
                            required
                            className="w-full px-4 py-2 text-black placeholder-white bg-blue-500 border border-[#888888] rounded-lg focus:outline-none focus:border-[#ffcc00]"
                        />
                     
                         <button
                            type="submit"
                            className="w-full bg-blue-500 text-black py-2 rounded-lg font-semibold hover:bg-yellow-400 transition"
                        >Add doctor</button>
                    </form>
            
        </div>
    );
};

export default Doctor;