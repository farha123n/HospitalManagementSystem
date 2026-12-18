import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'


import App from './App.jsx'
import { createBrowserRouter } from "react-router";
import { RouterProvider } from "react-router/dom";
import Home from './Home.jsx';
import Login from './Login.jsx';
import Layout from './Layout.jsx';
import Register from './Register.jsx';
import ViewUser from './ViewUser.jsx';
import MyProfile from './MyProfile.jsx';
import Doctor from './Doctor.jsx';
import ViewDoctor from './ViewDoctor.jsx';
import Appointment from './Appointment.jsx';
import CrudDoctor from './CrudDoctor.jsx';
import EditUser from './EditUser.jsx';
import ViewAppoinment from './ViewAppoinment.jsx';
import MedicalRecord from './MedicalRecord.jsx';
const router = createBrowserRouter([
   {
    path: "/",
    element: <Layout />,
    children: [
      {
        index: true,
        element: <Home />,
      },
      {
        path: "login",
        element: <Login />,
      },
      {
        path:'/register',
        element:<Register></Register>
      },
      {
        path:"/user",
        element:<ViewUser></ViewUser>
      },
      {
        path:"/user/profile/",
        element:<MyProfile></MyProfile>
      },{
        path:"/doctor",
        element:<Doctor></Doctor>
      },
      {
        path:"/doctors",
        element:<ViewDoctor></ViewDoctor>
      },
      {
        path:"/appointments",
        element:<Appointment></Appointment>
      },
      {
        path:"/crudDoctor",
        element:<CrudDoctor></CrudDoctor>
      },
      {
        path:`/edit/:id`,
        element:<EditUser></EditUser>
      },
      {
        path:'/appointment',
        element:<ViewAppoinment></ViewAppoinment>
      
      },
      {
        path:"/medicalRecord",
        element:<MedicalRecord></MedicalRecord>
      }
    ],
  },
]);

createRoot(document.getElementById('root')).render(
  <StrictMode>
    
   <RouterProvider router={router} />,
  </StrictMode>,
)
