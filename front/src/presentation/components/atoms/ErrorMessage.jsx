export default function ErrorMessage({ children }) {
  if (!children) return null;
  return <span className="text-xs text-red-500">{children}</span>;
}
