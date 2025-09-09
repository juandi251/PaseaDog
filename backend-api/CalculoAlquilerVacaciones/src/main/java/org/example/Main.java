// No incluyas "package" si no estás usando uno específico.

public class Main {

    public static void main(String[] args) {
        // 1. Creamos un objeto de nuestra clase calculadora para poder usar sus métodos.
        CalculadoraAlquiler calculadora = new CalculadoraAlquiler();

        // 2. Definimos los valores base para el ejemplo.
        // ¡Puedes cambiarlos para hacer tus propias pruebas!
        double valorDiarioPorPersona = 75000; // Costo base del alquiler por día y por persona
        int cantidadPersonas = 4;
        int diasDeEstadia = 5;
        double valorPasajeAereoCosta = 250000; // Pasaje por persona a la costa
        double valorPasajeAereoSanAndres = 420000; // Pasaje por persona a San Andrés
        final double TASA_AEROPORTUARIA_SAN_ANDRES = 50000; // Es una constante

        System.out.println("--- CÁLCULO DE COSTOS DE ALQUILER VACACIONAL ---");
        System.out.println("Valores base: " + cantidadPersonas + " personas, " + diasDeEstadia + " días, $" + valorDiarioPorPersona + " por día/persona.\n");

        // 3. Llamamos a cada método sobrecargado.
        // Java sabrá cuál usar basándose en los argumentos que enviamos.

        // CASO 1: Área Metropolitana (solo necesita valor, personas y días)
        double costoMetropolitano = calculadora.calcularCostoAlquiler(valorDiarioPorPersona, cantidadPersonas, diasDeEstadia);
        System.out.println("Costo total para el Área Metropolitana: $" + String.format("%,.0f", costoMetropolitano));
        System.out.println("--------------------------------------------------");

        // CASO 2: Oriente (le pasamos un 'true' para indicar que es el oriente)
        double costoOriente = calculadora.calcularCostoAlquiler(valorDiarioPorPersona, cantidadPersonas, diasDeEstadia, true);
        System.out.println("Costo total para el Oriente (con 10% recargo): $" + String.format("%,.0f", costoOriente));
        System.out.println("--------------------------------------------------");

        // CASO 3: Costa Atlántica (le pasamos el valor del pasaje aéreo)
        double costoCosta = calculadora.calcularCostoAlquiler(valorDiarioPorPersona, cantidadPersonas, diasDeEstadia, valorPasajeAereoCosta);
        System.out.println("Costo total para la Costa Atlántica (incluye pasajes): $" + String.format("%,.0f", costoCosta));
        System.out.println("--------------------------------------------------");

        // CASO 4: San Andrés (le pasamos pasaje y la tasa aeroportuaria)
        double costoSanAndres = calculadora.calcularCostoAlquiler(valorDiarioPorPersona, cantidadPersonas, diasDeEstadia, valorPasajeAereoSanAndres, TASA_AEROPORTUARIA_SAN_ANDRES);
        System.out.println("Costo total para San Andrés (incluye pasajes y tasa): $" + String.format("%,.0f", costoSanAndres));
        System.out.println("--------------------------------------------------");
    }
}