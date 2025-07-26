const BASE_URL = 'https://paseadog-api.onrender.com/api';
import { apiConfig } from '../../../constants/apiConstants';

export const registrarUsuarioBackend = async (usuario) => {
  const response = await fetch(`${apiConfig.baseUrl}/usuarios/registro`, {
    method: 'POST',
    headers: {
       'Authorization': apiConfig.authHeader,
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(usuario),
  });
console.log("Datos respuesta:", response);
  return response.json();
};