import { Image, Text, TouchableOpacity, View } from 'react-native';
import styles from "../styles/Cssstyles";
export default function UsuarioTipoSelector({ selected, onSelect }) {
  return (
    <View style={styles.container}>
      <TouchableOpacity
        style={[
          styles.option,
          selected === 'PASEADOR' ? styles.selected : null,
        ]}
        onPress={() => onSelect('PASEADOR')}
      >
        <Image source={require('../../assets/imagenes/usuarioPaseador.png')} style={styles.image} />
        <Text>Paseador</Text>
      </TouchableOpacity>

      <TouchableOpacity
        style={[
          styles.option,
          selected === 'USUARIO' ? styles.selected : null,
        ]}
        onPress={() => onSelect('USUARIO')}
      >
        <Image source={require('../../assets/imagenes/usuarioMascota.png')} style={styles.image} />
        <Text>Usuario</Text>
      </TouchableOpacity>
    </View>
  );
}
