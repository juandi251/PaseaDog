// App.js
import { NavigationContainer } from '@react-navigation/native';
import { createNativeStackNavigator } from '@react-navigation/native-stack';

import PaseadorPerfil from './app/screens/Perfil/PaseadorPerfil';
import UsuarioPerfil from './app/screens/Perfil/UsuarioPerfil';
import LoginScreen from './app/screens/RegistroLogin/LoginScreen';
import RegisterScreen from './app/screens/RegistroLogin/RegisterScreen';
import WelcomeScreen from './app/screens/WelcomeScreen';

const Stack = createNativeStackNavigator();

export default function App() {
  return (
    <NavigationContainer>
      <Stack.Navigator initialRouteName="Welcome">
        <Stack.Screen name="Welcome" component={WelcomeScreen} />
        <Stack.Screen name="Register" component={RegisterScreen} />
        <Stack.Screen name="Login" component={LoginScreen} />
        <Stack.Screen name="PaseadorPerfil" component={PaseadorPerfil} />
        <Stack.Screen name="UsuarioPerfil" component={UsuarioPerfil} />
      </Stack.Navigator>
    </NavigationContainer>
  );
}