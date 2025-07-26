// screens/WelcomeScreen.js
import { Button, View } from 'react-native';
import styles from "../styles/Cssstyles";

export default function WelcomeScreen({ navigation }) {
  return (
    <View style={styles.container4}>
      <Button title="Registrarse" onPress={() => navigation.navigate('Register')} />
      <Button title="Iniciar Sesión" onPress={() => navigation.navigate('Login')} />
    </View>
  );
}

