import { Routes, Route, Navigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import PrivateRoute from './PrivateRoute';
import LoginPage from '../presentation/pages/LoginPage';
import LoanRequestPage from '../presentation/pages/LoanRequestPage';
import LoanListPage from '../presentation/pages/LoanListPage';
import AdminLoanPage from '../presentation/pages/AdminLoanPage';

function HomeRedirect() {
  const { user, loading } = useAuth();
  if (loading) return null;
  if (!user) return <Navigate to="/login" replace />;
  return user.role === 'ADMIN'
    ? <Navigate to="/admin/loans" replace />
    : <Navigate to="/loans" replace />;
}

export default function AppRoutes() {
  return (
    <Routes>
      <Route path="/login" element={<LoginPage />} />

      <Route
        path="/loans"
        element={
          <PrivateRoute allowedRoles={['USER']}>
            <LoanListPage />
          </PrivateRoute>
        }
      />

      <Route
        path="/loans/request"
        element={
          <PrivateRoute allowedRoles={['USER']}>
            <LoanRequestPage />
          </PrivateRoute>
        }
      />

      <Route
        path="/admin/loans"
        element={
          <PrivateRoute allowedRoles={['ADMIN']}>
            <AdminLoanPage />
          </PrivateRoute>
        }
      />

      <Route path="/" element={<HomeRedirect />} />
      <Route path="*" element={<HomeRedirect />} />
    </Routes>
  );
}
