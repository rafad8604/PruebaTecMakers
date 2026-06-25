import { useEffect } from 'react';
import { useForm } from 'react-hook-form';
import Button from '../atoms/Button';
import FormField from '../molecules/FormField';

export default function RejectModal({ loan, onConfirm, onCancel }) {
  const {
    register,
    handleSubmit,
    setFocus,
    formState: { errors, isSubmitting },
  } = useForm({ mode: 'onTouched' });

  useEffect(() => { setFocus('reason'); }, [setFocus]);

  function onSubmit({ reason }) {
    onConfirm(reason.trim());
  }

  return (
    <div
      className="fixed inset-0 bg-black/50 flex items-center justify-center z-50 px-4"
      role="dialog"
      aria-modal="true"
      aria-labelledby="reject-modal-title"
    >
      <div className="bg-white rounded-xl shadow-xl w-full max-w-sm p-6">
        <h3 id="reject-modal-title" className="text-lg font-semibold text-gray-900 mb-1">
          Rechazar préstamo
        </h3>
        <p className="text-sm text-gray-500 mb-4">
          Préstamo #{loan.id} · ${Number(loan.amount).toLocaleString('es-CO')}
        </p>

        <form onSubmit={handleSubmit(onSubmit)} noValidate className="flex flex-col gap-4">
          <FormField
            label="Motivo de rechazo"
            id="reason"
            type="text"
            placeholder="Ingrese el motivo..."
            error={errors.reason?.message}
            {...register('reason', {
              required: 'El motivo de rechazo es obligatorio',
              minLength: { value: 5, message: 'El motivo debe tener al menos 5 caracteres' },
              maxLength: { value: 500, message: 'El motivo no puede superar 500 caracteres' },
            })}
          />

          <div className="flex gap-3 justify-end">
            <Button variant="secondary" type="button" onClick={onCancel}>
              Cancelar
            </Button>
            <Button variant="danger" type="submit" disabled={isSubmitting}>
              Rechazar
            </Button>
          </div>
        </form>
      </div>
    </div>
  );
}
