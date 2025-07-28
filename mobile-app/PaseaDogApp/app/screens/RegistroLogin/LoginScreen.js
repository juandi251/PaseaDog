import { signInWithEmailAndPassword } from 'firebase/auth';
import { useState } from 'react';
import {
    Alert,
    Button,
    KeyboardAvoidingView,
    Platform,
    TextInput,
    View
} from 'react-native';
import { auth } from '../../../firebaseConfig';
import styles from "../../styles/Cssstyles";

export default function LoginScreen({ navigation }) {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');

  const handleLogin = async () => {
    try {
      // Login con Firebase Auth
      const userCredential = await signInWithEmailAndPassword(auth, email, password);

      // Obtener info de usuario desde tu backend
      const response = await fetch(`https://TUBACKEND.onrender.com/api/usuarios/${email}`);
      const data = await response.json();

      if (!data || !data.tipoUsuario) {
        Alert.alert('Error', 'No se pudo obtener el tipo de usuario');
        return;
      }

      if (data.tipoUsuario === 'PASEADOR') {
        navigation.navigate('PaseadorPerfil', { usuario: data });
      } else if (data.tipoUsuario === 'USUARIO') {
        navigation.navigate('UsuarioPerfil', { usuario: data });
      } else {
        Alert.alert('Error', 'Tipo de usuario no reconocido');
      }
    } catch (error) {
      Alert.alert('Error al iniciar sesión', error.message);
    }
  };

  return (
    <KeyboardAvoidingView
      style={styles.container3}
      behavior={Platform.OS === 'ios' ? 'padding' : undefined}
    >
      <TextInput
        style={styles.input3}
        placeholder="Correo electrónico"
        value={email}
        onChangeText={setEmail}
        keyboardType="email-address"
        autoCapitalize="none"
      />

      <TextInput
        style={styles.input3}
        placeholder="Contraseña"
        value={password}
        onChangeText={setPassword}
        secureTextEntry
      />

      <View style={styles.buttonContainer3}>
        <Button title="Iniciar sesión" onPress={handleLogin} />
        <Button title="Cancelar" color="gray" onPress={() => navigation.navigate('Welcome')} />
      </View>
    </KeyboardAvoidingView>
  );
}
