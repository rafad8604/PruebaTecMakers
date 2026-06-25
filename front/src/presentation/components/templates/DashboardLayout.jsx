export default function DashboardLayout({ maxWidth = 'max-w-5xl', className = 'px-4 py-8', children }) {
  return (
    <div className={`${maxWidth} mx-auto ${className}`}>
      {children}
    </div>
  );
}
