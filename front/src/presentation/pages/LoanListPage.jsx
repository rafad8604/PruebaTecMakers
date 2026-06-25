import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../../context/AuthContext';
import { getMyLoans } from '../../application/services/LoanService';
import DashboardLayout from '../components/templates/DashboardLayout';
import PageHeader from '../components/organisms/PageHeader';
import LoanTable from '../components/organisms/LoanTable';
import Button from '../components/atoms/Button';
import Spinner from '../components/atoms/Spinner';
import AlertBanner from '../components/molecules/AlertBanner';

export default function LoanListPage() {
  const { user, token, logout } = useAuth();
  const navigate = useNavigate();
  const [loans, setLoans] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    if (!token) return;
    getMyLoans(token)
      .then(setLoans)
      .catch(err => setError(err.message || 'Error al cargar préstamos'))
      .finally(() => setLoading(false));
  }, [token]);

  return (
    <DashboardLayout>
      <PageHeader title="Mis Préstamos" subtitle={user?.email}>
        <Button onClick={() => navigate('/loans/request')}>+ Solicitar préstamo</Button>
        <Button variant="secondary" onClick={logout}>Cerrar sesión</Button>
      </PageHeader>

      {loading && <div className="flex justify-center py-12"><Spinner size="lg" /></div>}
      <AlertBanner>{error}</AlertBanner>
      {!loading && !error && <LoanTable loans={loans} />}
    </DashboardLayout>
  );
}
