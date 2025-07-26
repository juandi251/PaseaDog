import { createUserWithEmailAndPassword } from 'firebase/auth';
import { useState } from 'react';
import { Alert, Button, ScrollView, TextInput, View } from 'react-native';

import { auth } from '../../../firebaseConfig';
import { registrarUsuarioBackend } from '../../../services/paseadogAPI/Usuario/apiUsuario';
import UsuarioTipoSelector from '../../components/UsuarioTipoSelector';
import styles from "../../styles/Cssstyles";

export default function RegisterScreen({ navigation }) {
  const [tipoUsuario, setTipoUsuario] = useState(null);

  const [form, setForm] = useState({
    tipoIdentificacion: '',
    numeroIdentificacion: '',
    nombre: '',
    telefono: '',
    estado: 'true',
    nickname: '',
    email: '',
    password: '',
  });

  const handleChange = (field, value) => {
    setForm({ ...form, [field]: value });
  };

  const handleRegister = async () => {
    if (!tipoUsuario) {
      Alert.alert('Error', 'Debes seleccionar el tipo de usuario');
      return;
    }

    try {
      // Firebase Auth
      const userCredential = await createUserWithEmailAndPassword(auth, form.email, form.password);
      const user = userCredential.user;

      // Llama a tu API
      const usuarioData = {
        ...form,
        tipoUsuario: tipoUsuario,
      };
      console.log("Datos a enviar:", usuarioData);
      const response = await registrarUsuarioBackend(usuarioData);
      console.log("Datos respuesta:", response);
      Alert.alert('Registro exitoso', 'Usuario creado correctamente');
      navigation.navigate('Welcome');
    } catch (error) {
      Alert.alert('Error en registro', error.message);
    }
  };

  return (
    <ScrollView contentContainerStyle={styles.container2}>
      <UsuarioTipoSelector selected={tipoUsuario} onSelect={setTipoUsuario} />

      <TextInput
        style={styles.input}
        placeholder="Tipo Identificación"
        value={form.tipoIdentificacion}
        onChangeText={(text) => handleChange('tipoIdentificacion', text)}
      />

      <TextInput
        style={styles.input}
        placeholder="Número Identificación"
        keyboardType="numeric"
        value={form.numeroIdentificacion}
        onChangeText={(text) => handleChange('numeroIdentificacion', text)}
      />

      <TextInput
        style={styles.input}
        placeholder="Nombre completo"
        value={form.nombre}
        onChangeText={(text) => handleChange('nombre', text)}
      />

      <TextInput
        style={styles.input}
        placeholder="Teléfono"
        keyboardType="phone-pad"
        value={form.telefono}
        onChangeText={(text) => handleChange('telefono', text)}
      />

      <TextInput
        style={styles.input}
        placeholder="Nickname"
        value={form.nickname}
        onChangeText={(text) => handleChange('nickname', text)}
      />

      <TextInput
        style={styles.input}
        placeholder="Correo electrónico"
        keyboardType="email-address"
        value={form.email}
        onChangeText={(text) => handleChange('email', text)}
        autoCapitalize="none"
      />

      <TextInput
        style={styles.input}
        placeholder="Contraseña"
        secureTextEntry
        value={form.password}
        onChangeText={(text) => handleChange('password', text)}
      />

      <View style={styles.buttonContainer}>
        <Button title="Guardar" onPress={handleRegister} />
        <Button title="Cancelar" color="gray" onPress={() => navigation.navigate('Welcome')} />
      </View>
    </ScrollView>
  );
}