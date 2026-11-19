
import axios from "axios";
import { useState } from "react";
import { Link, useNavigate } from "react-router";
import Cookies from "universal-cookie";

function Login() {
  const [formData, setFormData] = useState({
    username: "",
    password: "",
  });
   const cookies=new Cookies();
   const navigate=useNavigate();

  const handleChange = (e) => {
    const { name, value } = e.target;

    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleSubmit = async(e) => {
    e.preventDefault();

    console.log(formData);
  try {
      const response = await axios.post(
        "http://localhost:8081/auth/login",
        formData
      );

      console.log("Login successful:", response.data);
      const token=response.data.jwt;
      cookies.set("token",token);
      console.log(token," token")
      alert("Login successful");
      navigate("/user/profile");
    } catch (error) {
      console.error("Login failed:", error.response?.status);
      console.error("Server response:", error.response?.data);
    }
    // Later:
    // Send login request to your Spring Boot backend
  };

  return (
    <div className="min-h-screen bg-gray-100 flex items-center justify-center px-4">

      <div className="w-full max-w-md bg-white rounded-2xl shadow-lg p-8">

        {/* Header */}
        <div className="text-center mb-8">

          <div className="flex justify-center mb-4">
            <div className="w-14 h-14 bg-blue-600 rounded-full flex items-center justify-center">
              <span className="text-2xl text-white">+</span>
            </div>
          </div>

          <h1 className="text-2xl font-bold text-gray-800">
            Welcome Back
          </h1>

          <p className="text-gray-500 mt-2">
            Sign in to your hospital account
          </p>

        </div>

        {/* Form */}
        <form onSubmit={handleSubmit} className="space-y-5">

          {/* Email */}
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-2">
              User Name
            </label>

            <input
              type="text"
              name="username"
              value={formData.username
              
              }
              onChange={handleChange}
              placeholder="Enter your userName"
              required
              className="w-full border border-gray-300 rounded-lg px-4 py-3
                         focus:outline-none focus:ring-2 focus:ring-blue-500"
            />
          </div>

          {/* Password */}
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-2">
              Password
            </label>

            <input
              type="password"
              name="password"
              value={formData.password}
              onChange={handleChange}
              placeholder="Enter your password"
              required
              className="w-full border border-gray-300 rounded-lg px-4 py-3
                         focus:outline-none focus:ring-2 focus:ring-blue-500"
            />
          </div>

          {/* Remember + Forgot */}
          <div className="flex items-center justify-between">

            <label className="flex items-center gap-2 text-sm text-gray-600">
              <input
                type="checkbox"
                className="w-4 h-4"
              />
              Remember me
            </label>

            <Link
              to="/forgot-password"
              className="text-sm text-blue-600 hover:text-blue-700"
            >
              Forgot password?
            </Link>

          </div>

          {/* Login button */}
          <button
            type="submit"
            className="w-full bg-blue-600 text-white py-3 rounded-lg
                       font-medium hover:bg-blue-700 transition"
          >
            Sign In
          </button>

        </form>

        {/* Register */}
        <p className="text-center text-sm text-gray-600 mt-6">
          Don't have an account?{" "}
          <Link
            to="/register"
            className="text-blue-600 font-medium hover:text-blue-700"
          >
            Create account
          </Link>
        </p>

      </div>
    </div>
  );
}

export default Login;

