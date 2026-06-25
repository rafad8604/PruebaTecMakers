import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../../context/AuthContext';
import { requestLoan } from '../../application/services/LoanService';
import DashboardLayout from '../components/templates/DashboardLayout';
import LoanRequestForm from '../components/organisms/LoanRequestForm';

export default function LoanRequestPage() {
  const { token } = useAuth();
  const navigate = useNavigate();
  const [success, setSuccess] = useState(false);

  async function handleRequest(amount, termMonths) {
    await requestLoan(token, amount, termMonths);
    setSuccess(true);
    setTimeout(() => navigate('/loans'), 1500);
  }

  if (success) {
    return (
      <div className="max-w-md mx-auto mt-16 p-8 bg-white rounded-xl shadow text-center">
        <div className="text-green-500 text-5xl mb-3">✓</div>
        <p className="text-green-700 font-semibold text-lg">¡Préstamo solicitado con éxito!</p>
        <p className="text-gray-500 text-sm mt-1">Redirigiendo a tus préstamos...</p>
      </div>
    );
  }

  return (
    <DashboardLayout maxWidth="max-w-md" className="mt-10 px-4">
      <div className="bg-white rounded-xl shadow p-6">
        <h2 className="text-xl font-bold text-gray-900 mb-1">Solicitar Préstamo</h2>
        <p className="text-sm text-gray-500 mb-6">Completa el formulario para crear tu solicitud.</p>
        <LoanRequestForm onSubmit={handleRequest} onCancel={() => navigate('/loans')} />
      </div>
    </DashboardLayout>
  );
}
