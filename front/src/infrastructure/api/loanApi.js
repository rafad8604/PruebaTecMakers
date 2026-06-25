const BASE_URL = 'http://localhost:8080/api';

function authHeaders(token) {
  return {
    'Content-Type': 'application/json',
    Authorization: `Bearer ${token}`,
  };
}

async function handleResponse(res) {
  if (!res.ok) {
    const body = await res.json().catch(() => ({}));
    throw new Error(body.message || `Error ${res.status}`);
  }
  return res.json();
}

export async function requestLoanApi(token, amount, termMonths) {
  const res = await fetch(`${BASE_URL}/loans`, {
    method: 'POST',
    headers: authHeaders(token),
    body: JSON.stringify({ amount, termMonths }),
  });
  return handleResponse(res);
}

export async function getMyLoansApi(token) {
  const res = await fetch(`${BASE_URL}/loans/my`, { headers: authHeaders(token) });
  return handleResponse(res);
}

export async function getAllLoansApi(token) {
  const res = await fetch(`${BASE_URL}/loans`, { headers: authHeaders(token) });
  return handleResponse(res);
}

export async function approveLoanApi(token, loanId) {
  const res = await fetch(`${BASE_URL}/loans/${loanId}/approve`, {
    method: 'PATCH',
    headers: authHeaders(token),
  });
  return handleResponse(res);
}

export async function rejectLoanApi(token, loanId, rejectionReason) {
  const res = await fetch(`${BASE_URL}/loans/${loanId}/reject`, {
    method: 'PATCH',
    headers: authHeaders(token),
    body: JSON.stringify({ rejectionReason }),
  });
  return handleResponse(res);
}
