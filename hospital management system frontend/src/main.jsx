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
      }
    ],
  },
]);

createRoot(document.getElementById('root')).render(
  <StrictMode>
    
   <RouterProvider router={router} />,
  </StrictMode>,
)
