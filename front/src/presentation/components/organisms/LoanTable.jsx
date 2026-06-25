import LoanStatusBadge from '../molecules/LoanStatusBadge';

export default function LoanTable({ loans, actions }) {
  if (!loans || loans.length === 0) {
    return (
      <div className="text-center py-12 text-gray-400 text-sm">
        No hay préstamos para mostrar.
      </div>
    );
  }

  return (
    <div className="overflow-x-auto rounded-lg border border-gray-200">
      <table className="w-full text-sm text-left">
        <thead className="bg-gray-50 text-gray-500 uppercase text-xs tracking-wider">
          <tr>
            <th className="px-4 py-3">ID</th>
            <th className="px-4 py-3">Monto</th>
            <th className="px-4 py-3">Plazo</th>
            <th className="px-4 py-3">Estado</th>
            <th className="px-4 py-3">Solicitado</th>
            <th className="px-4 py-3">Revisado</th>
            {actions && <th className="px-4 py-3">Acciones</th>}
          </tr>
        </thead>
        <tbody className="divide-y divide-gray-100">
          {loans.map(loan => (
            <tr key={loan.id} className="bg-white hover:bg-gray-50 transition-colors">
              <td className="px-4 py-3 font-mono text-gray-400 text-xs">#{loan.id}</td>
              <td className="px-4 py-3 font-semibold text-gray-900">
                ${Number(loan.amount).toLocaleString('es-CO')}
              </td>
              <td className="px-4 py-3 text-gray-600">{loan.termMonths} meses</td>
              <td className="px-4 py-3">
                <LoanStatusBadge status={loan.status} />
              </td>
              <td className="px-4 py-3 text-gray-500">
                {loan.requestedAt ? new Date(loan.requestedAt).toLocaleDateString('es-CO') : '—'}
              </td>
              <td className="px-4 py-3 text-gray-500">
                {loan.reviewedAt ? new Date(loan.reviewedAt).toLocaleDateString('es-CO') : '—'}
              </td>
              {actions && <td className="px-4 py-3">{actions(loan)}</td>}
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
