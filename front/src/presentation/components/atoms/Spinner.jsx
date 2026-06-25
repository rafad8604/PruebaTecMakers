const SIZES = { sm: 'h-4 w-4', md: 'h-6 w-6', lg: 'h-8 w-8' };

export default function Spinner({ size = 'md', className = '' }) {
  return (
    <div
      role="status"
      aria-label="Cargando"
      className={`animate-spin rounded-full border-2 border-gray-300 border-t-blue-600 ${SIZES[size] ?? SIZES.md} ${className}`}
    />
  );
}
