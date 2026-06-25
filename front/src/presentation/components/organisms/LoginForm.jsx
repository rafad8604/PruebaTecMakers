import { useForm } from 'react-hook-form';
import Button from '../atoms/Button';
import FormField from '../molecules/FormField';
import AlertBanner from '../molecules/AlertBanner';

export default function LoginForm({ onSubmit: handleLogin }) {
  const {
    register,
    handleSubmit,
    setError,
    formState: { errors, isSubmitting },
  } = useForm({ mode: 'onTouched' });

  async function onSubmit({ email, password }) {
    try {
      await handleLogin(email, password);
    } catch (err) {
      setError('root', { message: err.message || 'Credenciales incorrectas. Intente de nuevo.' });
    }
  }

  return (
    <form onSubmit={handleSubmit(onSubmit)} noValidate className="flex flex-col gap-4">
      <FormField
        label="Correo electrónico"
        id="email"
        type="email"
        placeholder="usuario@banco.com"
        autoFocus
        error={errors.email?.message}
        {...register('email', {
          required: 'El correo es obligatorio',
          pattern: {
            value: /^[^\s@]+@[^\s@]+\.[^\s@]+$/,
            message: 'Ingrese un correo electrónico válido',
          },
        })}
      />

      <FormField
        label="Contraseña"
        id="password"
        type="password"
        placeholder="••••••••"
        error={errors.password?.message}
        {...register('password', {
          required: 'La contraseña es obligatoria',
        })}
      />

      <AlertBanner>{errors.root?.message}</AlertBanner>

      <Button type="submit" disabled={isSubmitting} className="w-full mt-1">
        {isSubmitting ? 'Ingresando...' : 'Ingresar'}
      </Button>
    </form>
  );
}
