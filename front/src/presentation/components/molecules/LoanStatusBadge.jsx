import Badge from '../atoms/Badge';

const STATUS_VARIANT = {
  PENDIENTE: 'warning',
  APROBADO:  'success',
  RECHAZADO: 'danger',
};

export default function LoanStatusBadge({ status }) {
  return <Badge variant={STATUS_VARIANT[status] ?? 'neutral'}>{status}</Badge>;
}
