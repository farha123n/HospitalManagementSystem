import React from 'react';
import { Link, Links } from 'react-router';

const Navbar = () => {
    return (
        <div className='flex justify-between'>
            <div className='text-gray-400 font-bold text-4xl p-2'>City Hospital</div>
            <div className='py-4'>
                <ul className='flex justify-between'>
                    <li className='text-gray-400 font-semibold text-xl px-1'><Link>Dashboard</Link></li>
                    <li className='text-gray-400 font-semibold text-xl px-1'><Link to="/doctors">Doctors</Link></li>
                    <li className='text-gray-400 font-semibold text-xl px-1'><Link to="/patients">Patients</Link></li>
                    <li className='text-gray-400 font-semibold text-xl px-1'><Link to="/appointment">Appointments</Link></li>
                    <li className='text-gray-400 font-semibold text-xl px-1'><Link to='/medicalRecord'>Medical Records</Link></li>
                     <li className='text-gray-400 font-semibold text-xl px-1'><Link to='/crudDoctor'>Crud Doctor</Link></li>
                </ul>
            </div>
            <div className='p-4'> 
                <ul>
                    <li className='text-gray-500 font-bold py-1 px-1'><Link to="/register">Sign Up</Link></li>
                    <li className='text-gray-500 font-bold py-1 px-1'><Link to="/login">Login</Link></li>
                </ul>
            </div>
        </div>
    );
};

export default Navbar;