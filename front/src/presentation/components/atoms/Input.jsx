import { forwardRef } from 'react';

const Input = forwardRef(function Input({ error = false, className = '', ...props }, ref) {
  return (
    <input
      ref={ref}
      className={`w-full border rounded-md px-3 py-2 text-sm
        focus:outline-none focus:ring-2 focus:ring-blue-500
        ${error ? 'border-red-400 bg-red-50' : 'border-gray-300 bg-white'}
        ${className}`}
      {...props}
    />
  );
});

export default Input;
