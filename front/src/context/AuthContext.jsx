import { createContext, useContext, useState, useEffect } from 'react';

const AuthContext = createContext(null);

function decodeToken(token) {
  try {
    return JSON.parse(atob(token.split('.')[1]));
  } catch {
    return null;
  }
}

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null);
  const [token, setToken] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const stored = localStorage.getItem('jwt');
    if (stored) {
      const decoded = decodeToken(stored);
      if (decoded && decoded.exp * 1000 > Date.now()) {
        setToken(stored);
        setUser({ email: decoded.sub, role: decoded.role });
      } else {
        localStorage.removeItem('jwt');
      }
    }
    setLoading(false);
  }, []);

  function login(newToken) {
    localStorage.setItem('jwt', newToken);
    setToken(newToken);
    const decoded = decodeToken(newToken);
    setUser({ email: decoded.sub, role: decoded.role });
  }

  function logout() {
    localStorage.removeItem('jwt');
    setToken(null);
    setUser(null);
  }

  return (
    <AuthContext.Provider value={{ user, token, login, logout, loading }}>
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  return useContext(AuthContext);
}
