import {
  requestLoanApi,
  getMyLoansApi,
  getAllLoansApi,
  approveLoanApi,
  rejectLoanApi,
} from '../../infrastructure/api/loanApi';
import { Loan } from '../../domain/models/Loan';

export async function requestLoan(token, amount, termMonths) {
  const data = await requestLoanApi(token, amount, termMonths);
  return Loan.fromApi(data);
}

export async function getMyLoans(token) {
  const data = await getMyLoansApi(token);
  return Array.isArray(data) ? data.map(Loan.fromApi) : [];
}

export async function getAllLoans(token) {
  const data = await getAllLoansApi(token);
  return Array.isArray(data) ? data.map(Loan.fromApi) : [];
}

export async function approveLoan(token, loanId) {
  return approveLoanApi(token, loanId);
}

export async function rejectLoan(token, loanId, rejectionReason) {
  return rejectLoanApi(token, loanId, rejectionReason);
}
