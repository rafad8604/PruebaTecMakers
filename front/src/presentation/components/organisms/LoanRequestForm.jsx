import { useForm } from 'react-hook-form';
import Button from '../atoms/Button';
import FormField from '../molecules/FormField';
import AlertBanner from '../molecules/AlertBanner';

export default function LoanRequestForm({ onSubmit: handleRequest, onCancel }) {
  const {
    register,
    handleSubmit,
    setError,
    formState: { errors, isSubmitting },
  } = useForm({ mode: 'onTouched' });

  async function onSubmit({ amount, termMonths }) {
    try {
      await handleRequest(Number(amount), Number(termMonths));
    } catch (err) {
      setError('root', { message: err.message || 'Error al solicitar el préstamo.' });
    }
  }

  return (
    <form onSubmit={handleSubmit(onSubmit)} noValidate className="flex flex-col gap-4">
      <FormField
        label="Monto solicitado ($)"
        id="amount"
        type="number"
        placeholder="ej. 5000"
        error={errors.amount?.message}
        {...register('amount', {
          required: 'El monto es obligatorio',
          min: { value: 1, message: 'El monto debe ser mayor a 0' },
          max: { value: 10_000_000, message: 'El monto máximo es $10,000,000' },
          validate: v => !isNaN(Number(v)) || 'Ingrese un valor numérico válido',
        })}
      />

      <FormField
        label="Plazo (en meses)"
        id="termMonths"
        type="number"
        placeholder="ej. 12"
        error={errors.termMonths?.message}
        {...register('termMonths', {
          required: 'El plazo es obligatorio',
          min: { value: 1, message: 'El plazo mínimo es 1 mes' },
          max: { value: 360, message: 'El plazo máximo es 360 meses' },
          validate: v => Number.isInteger(Number(v)) || 'El plazo debe ser un número entero',
        })}
      />

      <AlertBanner>{errors.root?.message}</AlertBanner>

      <div className="flex gap-3 pt-2">
        <Button type="submit" disabled={isSubmitting}>
          {isSubmitting ? 'Enviando...' : 'Solicitar préstamo'}
        </Button>
        <Button variant="secondary" type="button" onClick={onCancel}>
          Cancelar
        </Button>
      </div>
    </form>
  );
}
