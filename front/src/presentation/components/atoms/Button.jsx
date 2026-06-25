export default function Button({
  children,
  type = 'button',
  onClick,
  disabled = false,
  variant = 'primary',
  className = '',
}) {
  const base =
    'px-4 py-2 rounded-md font-medium text-sm transition-colors ' +
    'disabled:opacity-50 disabled:cursor-not-allowed ' +
    'focus:outline-none focus:ring-2 focus:ring-offset-1';

  const variants = {
    primary:   'bg-blue-600  text-white hover:bg-blue-700  focus:ring-blue-500',
    success:   'bg-green-600 text-white hover:bg-green-700 focus:ring-green-500',
    danger:    'bg-red-600   text-white hover:bg-red-700   focus:ring-red-500',
    secondary: 'bg-white text-gray-700 hover:bg-gray-50 border border-gray-300 focus:ring-gray-400',
  };

  return (
    <button
      type={type}
      onClick={onClick}
      disabled={disabled}
      className={`${base} ${variants[variant] ?? variants.primary} ${className}`}
    >
      {children}
    </button>
  );
}
