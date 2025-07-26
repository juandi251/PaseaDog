import { StyleSheet } from "react-native";

export default StyleSheet.create({

     container: { flexDirection: 'row', justifyContent: 'center', marginBottom: 20 },
  option: {
    alignItems: 'center',
    marginHorizontal: 15,
    padding: 10,
    borderWidth: 2,
    borderColor: '#ccc',
    borderRadius: 10,
  },
  selected: {
    borderColor: '#007bff',
    backgroundColor: '#e6f0ff',
  },
  image: { width: 70, height: 70, marginBottom: 5 },

  container2: {
    padding: 20,
    gap: 10,
    backgroundColor: '#fff',
    flexGrow: 1,
  },
  input: {
    borderWidth: 1,
    borderColor: '#999',
    padding: 10,
    borderRadius: 8,
  },
  buttonContainer: {
    marginTop: 20,
    gap: 10,
  },

  container3: {
    padding: 20,
    gap: 10,
    flex: 1,
    justifyContent: 'center',
  },
  input3: {
    borderWidth: 1,
    borderColor: '#999',
    padding: 10,
    borderRadius: 8,
  },
  buttonContainer3: {
    marginTop: 20,
    gap: 10,
  },
   container4: { flex: 1, justifyContent: 'center', gap: 20, padding: 20 },
});