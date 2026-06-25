import { useState, useEffect, useCallback } from 'react';
import { useAuth } from '../../context/AuthContext';
import { getAllLoans, approveLoan, rejectLoan } from '../../application/services/LoanService';
import DashboardLayout from '../components/templates/DashboardLayout';
import PageHeader from '../components/organisms/PageHeader';
import LoanTable from '../components/organisms/LoanTable';
import RejectModal from '../components/organisms/RejectModal';
import Button from '../components/atoms/Button';
import Spinner from '../components/atoms/Spinner';
import AlertBanner from '../components/molecules/AlertBanner';

export default function AdminLoanPage() {
  const { user, token, logout } = useAuth();
  const [loans, setLoans] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [rejectingLoan, setRejectingLoan] = useState(null);

  const loadLoans = useCallback(async () => {
    setLoading(true);
    setError('');
    try {
      const data = await getAllLoans(token);
      setLoans(data);
    } catch (err) {
      setError(err.message || 'Error al cargar préstamos');
    } finally {
      setLoading(false);
    }
  }, [token]);

  useEffect(() => { loadLoans(); }, [loadLoans]);

  async function handleApprove(loan) {
    if (!window.confirm(`¿Aprobar el préstamo #${loan.id} por $${Number(loan.amount).toLocaleString('es-CO')}?`)) return;
    try {
      await approveLoan(token, loan.id);
      await loadLoans();
    } catch (err) {
      alert(err.message || 'Error al aprobar el préstamo');
    }
  }

  async function handleRejectConfirm(reason) {
    try {
      await rejectLoan(token, rejectingLoan.id, reason);
      setRejectingLoan(null);
      await loadLoans();
    } catch (err) {
      alert(err.message || 'Error al rechazar el préstamo');
    }
  }

  function renderActions(loan) {
    if (loan.status !== 'PENDIENTE') return null;
    return (
      <div className="flex gap-2">
        <Button variant="success" onClick={() => handleApprove(loan)}>Aprobar</Button>
        <Button variant="danger" onClick={() => setRejectingLoan(loan)}>Rechazar</Button>
      </div>
    );
  }

  const adminSubtitle = (
    <>{user?.email} · <span className="text-blue-600 font-medium">ADMIN</span></>
  );

  return (
    <DashboardLayout maxWidth="max-w-6xl">
      <PageHeader title="Panel de Administración" subtitle={adminSubtitle}>
        <Button variant="secondary" onClick={logout}>Cerrar sesión</Button>
      </PageHeader>

      {loading && <div className="flex justify-center py-12"><Spinner size="lg" /></div>}
      <AlertBanner>{error}</AlertBanner>
      {!loading && !error && <LoanTable loans={loans} actions={renderActions} />}

      {rejectingLoan && (
        <RejectModal
          loan={rejectingLoan}
          onConfirm={handleRejectConfirm}
          onCancel={() => setRejectingLoan(null)}
        />
      )}
    </DashboardLayout>
  );
}
