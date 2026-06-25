const STYLES = {
  error:   'bg-red-50   border-red-200   text-red-700',
  success: 'bg-green-50 border-green-200 text-green-700',
  info:    'bg-blue-50  border-blue-200  text-blue-700',
};

export default function AlertBanner({ children, variant = 'error', className = '' }) {
  if (!children) return null;
  return (
    <div className={`border rounded-lg p-4 text-sm ${STYLES[variant] ?? STYLES.error} ${className}`}>
      {children}
    </div>
  );
}
