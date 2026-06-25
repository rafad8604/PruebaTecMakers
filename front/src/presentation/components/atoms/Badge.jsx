const VARIANTS = {
  warning: 'bg-yellow-100 text-yellow-800 border-yellow-200',
  success: 'bg-green-100  text-green-800  border-green-200',
  danger:  'bg-red-100    text-red-800    border-red-200',
  neutral: 'bg-gray-100   text-gray-700   border-gray-200',
};

export default function Badge({ children, variant = 'neutral' }) {
  return (
    <span className={`inline-block px-2 py-0.5 rounded-full text-xs font-semibold border ${VARIANTS[variant] ?? VARIANTS.neutral}`}>
      {children}
    </span>
  );
}
