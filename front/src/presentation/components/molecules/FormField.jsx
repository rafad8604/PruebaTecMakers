import { forwardRef } from 'react';
import Label from '../atoms/Label';
import Input from '../atoms/Input';
import ErrorMessage from '../atoms/ErrorMessage';

const FormField = forwardRef(function FormField(
  { label, id, error, required = false, className = '', ...inputProps },
  ref,
) {
  return (
    <div className={`flex flex-col gap-1 ${className}`}>
      {label && <Label htmlFor={id} required={required}>{label}</Label>}
      <Input id={id} ref={ref} error={!!error} {...inputProps} />
      <ErrorMessage>{error}</ErrorMessage>
    </div>
  );
});

export default FormField;
