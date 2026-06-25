import { useNavigate } from 'react-router-dom';
import { useAuth } from '../../context/AuthContext';
import { login as loginService } from '../../application/services/AuthService';
import AuthLayout from '../components/templates/AuthLayout';
import LoginForm from '../components/organisms/LoginForm';

export default function LoginPage() {
  const { login } = useAuth();
  const navigate = useNavigate();

  async function handleLogin(email, password) {
    const token = await loginService(email, password);
    login(token);
    navigate('/');
  }

  return (
    <AuthLayout title="Préstamos Bancarios" subtitle="Inicia sesión para continuar">
      <LoginForm onSubmit={handleLogin} />
    </AuthLayout>
  );
}
