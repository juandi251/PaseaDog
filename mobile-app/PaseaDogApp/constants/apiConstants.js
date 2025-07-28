
import { API_PASSWORD, API_URL, API_USER } from '@env';

const authHeader = 'Basic ' + btoa(`${API_USER}:${API_PASSWORD}`);

export const apiConfig = {
  baseUrl: API_URL,
  authHeader: authHeader
};