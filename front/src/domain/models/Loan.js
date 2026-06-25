export class Loan {
  constructor({ id, amount, termMonths, status, rejectionReason, requestedAt, reviewedAt, userId, userEmail }) {
    this.id = id;
    this.amount = amount;
    this.termMonths = termMonths;
    this.status = status;
    this.rejectionReason = rejectionReason ?? null;
    this.requestedAt = requestedAt ?? null;
    this.reviewedAt = reviewedAt ?? null;
    this.userId = userId;
    this.userEmail = userEmail ?? null;
  }

  static fromApi(data) {
    return new Loan(data);
  }

  isPending() {
    return this.status === 'PENDIENTE';
  }
}
