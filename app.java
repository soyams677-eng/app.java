import React, { useState } from "react";

export default function AuthPage() {
  const [isLogin, setIsLogin] = useState(true);
  const [registeredUser, setRegisteredUser] = useState(null);

  const [registerData, setRegisterData] = useState({
    name: "",
    email: "",
    password: "",
    confirmPassword: "",
    address:"",
  });

  const [loginData, setLoginData] = useState({
    email: "",
    password: "",
  });

  const [registerErrors, setRegisterErrors] = useState({});
  const [loginErrors, setLoginErrors] = useState({});
  const [successMessage, setSuccessMessage] = useState("");
  const [loggedInUser, setLoggedInUser] = useState(null);

  const handleRegisterChange = (e) => {
    const { name, value } = e.target;
    setRegisterData((prev) => ({ ...prev, [name]: value }));
  };

  const handleLoginChange = (e) => {
    const { name, value } = e.target;
    setLoginData((prev) => ({ ...prev, [name]: value }));
  };

  const validateRegister = () => {
    const errors = {};

    if (!registerData.name.trim()) {
      errors.name = "Name is required";
    }
if (!registerData.address.trim()) {
      errors.address = "address is required";

    if (!registerData.email.trim()) {
      errors.email = "Email is required";
    } else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(registerData.email)) {
      errors.email = "Enter a valid email address";
    }

    if (!registerData.password) {
      errors.password = "Password is required";
    } else if (registerData.password.length < 6) {
      errors.password = "Password must be at least 6 characters";
    }

    if (!registerData.confirmPassword) {
      errors.confirmPassword = "Please confirm your password";
    } else if (registerData.password !== registerData.confirmPassword) {
      errors.confirmPassword = "Passwords do not match";
    }

    return errors;
  };

  const validateLogin = () => {
    const errors = {};

    if (!loginData.email.trim()) {
      errors.email = "Email is required";
    }
 if (!loginData.address.trim()) {
      errors.address = "address is required";
    }
    if (!loginData.password) {
      errors.password = "Password is required";
    }

    if (registeredUser) {
      if (loginData.email && loginData.email !== registeredUser.email) {
        errors.email = "Email not found";
      }
      if (loginData.password && loginData.password !== registeredUser.password) {
        errors.password = "Incorrect password";
      }
    } else {
      errors.general = "No user registered yet. Please register first.";
    }

    return errors;
  };

  const handleRegisterSubmit = (e) => {
    e.preventDefault();
    const errors = validateRegister();
    setRegisterErrors(errors);
    setSuccessMessage("");

    if (Object.keys(errors).length === 0) {
      const user = {
        name: registerData.name,
        email: registerData.email,
        password: registerData.password,
      };

      setRegisteredUser(user);
      setSuccessMessage("Registration successful. You can now log in.");
      setRegisterData({ name: "", email: "", password: "", confirmPassword: "" });
      setIsLogin(true);
    }
  };

  const handleLoginSubmit = (e) => {
    e.preventDefault();
    const errors = validateLogin();
    setLoginErrors(errors);
    setSuccessMessage("");

    if (Object.keys(errors).length === 0) {
      setLoggedInUser(registeredUser);
      setLoginData({ email: "", password: "" });
      setSuccessMessage("Login successful.");
    }
  };

  const handleLogout = () => {
    setLoggedInUser(null);
    setSuccessMessage("Logged out successfully.");
  };

  return (
    <div className="min-h-screen bg-slate-100 flex items-center justify-center p-6">
      <div className="w-full max-w-md bg-white rounded-3xl shadow-xl p-8">
        <h1 className="text-3xl font-bold text-center text-slate-800 mb-2">
          React User Auth
        </h1>
        <p className="text-center text-slate-500 mb-6">
          Registration, Login, Events, Conditional Rendering, and Validation
        </p>

        {successMessage && (
          <div className="mb-4 rounded-xl bg-green-100 text-green-700 px-4 py-3 text-sm">
            {successMessage}
          </div>
        )}

        {loggedInUser ? (
          <div className="text-center">
            <h2 className="text-2xl font-semibold text-slate-800 mb-3">
              Welcome, {loggedInUser.name}
            </h2>
            <p className="text-slate-600 mb-6">
              You are logged in with <span className="font-medium">{loggedInUser.email}</span>
            </p>
            <button
              onClick={handleLogout}
              className="w-full bg-red-500 hover:bg-red-600 text-white font-medium py-3 rounded-xl transition"
            >
              Logout
            </button>
          </div>
        ) : (
          <>
            <div className="flex bg-slate-100 rounded-xl p-1 mb-6">
              <button
                onClick={() => {
                  setIsLogin(true);
                  setRegisterErrors({});
                  setLoginErrors({});
                  setSuccessMessage("");
                }}
                className={`w-1/2 py-2 rounded-lg font-medium transition ${
                  isLogin ? "bg-blue-600 text-white" : "text-slate-700"
                }`}
              >
                Login
              </button>
              <button
                onClick={() => {
                  setIsLogin(false);
                  setRegisterErrors({});
                  setLoginErrors({});
                  setSuccessMessage("");
                }}
                className={`w-1/2 py-2 rounded-lg font-medium transition ${
                  !isLogin ? "bg-blue-600 text-white" : "text-slate-700"
                }`}
              >
                Register
              </button>
            </div>

            {isLogin ? (
              <form onSubmit={handleLoginSubmit} className="space-y-4">
                {loginErrors.general && (
                  <p className="text-sm text-red-600">{loginErrors.general}</p>
                )}

                <div>
                  <label className="block text-sm font-medium text-slate-700 mb-1">
                    Email
                  </label>
                  <input
                    type="email"
                    name="email"
                    value={loginData.email}
                    onChange={handleLoginChange}
                    placeholder="Enter your email"
                    className="w-full border border-slate-300 rounded-xl px-4 py-3 outline-none focus:ring-2 focus:ring-blue-400"
                  />
                  {loginErrors.email && (
                    <p className="text-sm text-red-600 mt-1">{loginErrors.email}</p>
                  )}
                </div>

                <div>
                  <label className="block text-sm font-medium text-slate-700 mb-1">
                    Password
                  </label>
                  <input
                    type="password"
                    name="password"
                    value={loginData.password}
                    onChange={handleLoginChange}
                    placeholder="Enter your password"
                    className="w-full border border-slate-300 rounded-xl px-4 py-3 outline-none focus:ring-2 focus:ring-blue-400"
                  />
                  {loginErrors.password && (
                    <p className="text-sm text-red-600 mt-1">{loginErrors.password}</p>
                  )}
                </div>

                <button
                  type="submit"
                  className="w-full bg-blue-600 hover:bg-blue-700 text-white font-medium py-3 rounded-xl transition"
                >
                  Login
                </button>
              </form>
            ) : (
              <form onSubmit={handleRegisterSubmit} className="space-y-4">
                <div>
                  <label className="block text-sm font-medium text-slate-700 mb-1">
                    Full Name
                  </label>
                  <input
                    type="text"
                    name="name"
                    value={registerData.name}
                    onChange={handleRegisterChange}
                    placeholder="Enter your full name"
                    className="w-full border border-slate-300 rounded-xl px-4 py-3 outline-none focus:ring-2 focus:ring-blue-400"
                  />
                  {registerErrors.name && (
                    <p className="text-sm text-red-600 mt-1">{registerErrors.name}</p>
                  )}
                </div>

                <div>
                  <label className="block text-sm font-medium text-slate-700 mb-1">
                    Email
                  </label>
                  <input
                    type="email"
                    name="email"
                    value={registerData.email}
                    onChange={handleRegisterChange}
                    placeholder="Enter your email"
                    className="w-full border border-slate-300 rounded-xl px-4 py-3 outline-none focus:ring-2 focus:ring-blue-400"
                  />
                  {registerErrors.email && (
                    <p className="text-sm text-red-600 mt-1">{registerErrors.email}</p>
                  )}
                </div>
                  <input
                    type="email"
                    name="email"
                    value={registerData.email}
                    onChange={handleRegisterChange}
                    placeholder="Enter your email"
                    className="w-full border border-slate-300 rounded-xl px-4 py-3 outline-none focus:ring-2 focus:ring-blue-400"
                  />
                  {registerErrors.email && (
                    <p className="text-sm text-red-600 mt-1">{registerErrors.email}</p>
                  )}
                 <input
                    type="address"
                    name="address"
                    value={registerData.address}
                    onChange={handleRegisterChange}
                    placeholder="Enter your address"
                    className="w-full border border-slate-300 rounded-xl px-4 py-3 outline-none focus:ring-2 focus:ring-blue-400"
                  />
                  {registerErrors.address && (
                    <p className="text-sm text-red-600 mt-1">{registerErrors.address}</p>
                  )}
                <div>
                  <label className="block text-sm font-medium text-slate-700 mb-1">
                    Password
                  </label>
                  <input
                    type="password"
                    name="password"
                    value={registerData.password}
                    onChange={handleRegisterChange}
                    placeholder="Create password"
                    className="w-full border border-slate-300 rounded-xl px-4 py-3 outline-none focus:ring-2 focus:ring-blue-400"
                  />
                  {registerErrors.password && (
                    <p className="text-sm text-red-600 mt-1">{registerErrors.password}</p>
                  )}
                </div>

                <div>
                  <label className="block text-sm font-medium text-slate-700 mb-1">
                    Confirm Password
                  </label>
                  <input
                    type="password"
                    name="confirmPassword"
                    value={registerData.confirmPassword}
                    onChange={handleRegisterChange}
                    placeholder="Confirm password"
                    className="w-full border border-slate-300 rounded-xl px-4 py-3 outline-none focus:ring-2 focus:ring-blue-400"
                  />
                  {registerErrors.confirmPassword && (
                    <p className="text-sm text-red-600 mt-1">{registerErrors.confirmPassword}</p>
                  )}
                </div>

                <button
                  type="submit"
                  className="w-full bg-blue-600 hover:bg-blue-700 text-white font-medium py-3 rounded-xl transition"
                >
                  Register
                </button>
              </form>
            )}
          </>
        )}
      </div>
    </div>
  );
}

