import { loginRequest } from '../../infrastructure/api/authApi';

export async function login(email, password) {
  const data = await loginRequest({ email, password });
  return data.token;
}
