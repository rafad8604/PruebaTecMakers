"use client";

import { useEffect, useState } from 'react';
import App from '../src/app/App';

export default function ClientWrapper() {
  const [mounted, setMounted] = useState(false);
  useEffect(() => { setMounted(true); }, []);
  if (!mounted) return null;
  return <App />;
}
