const BASE_URL = 'https://paseadog-api.onrender.com/api';
import { apiConfig } from '../../../constants/apiConstants';

export const registrarUsuarioBackend = async (usuario) => {
  try {
    const response = await fetch(`${apiConfig.baseUrl}/usuarios/registro`, {
      method: 'POST',
      headers: {
        'Authorization': apiConfig.authHeader,
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(usuario),
    });

    // ✅ Verificamos si el código de respuesta es 200-299
    if (!response.ok) {
      const errorText = await response.text(); // Para leer mensajes de error
      console.error("Error en respuesta:", errorText);
      throw new Error(`Error del servidor: ${response.status}`);
    }

    // ✅ Parseamos el JSON y lo retornamos
    const data = await response.json();
    console.log("Datos respuesta:", data);
    return data;
  } catch (error) {
    console.error("Error en registrarUsuarioBackend:", error.message);
    throw error;
  }
};
