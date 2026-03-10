import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConversorMonedas conversor = new ConversorMonedas();
        
        System.out.println("=== CONVERSOR DE MONEDAS ===\n");
        
        while (true) {
            System.out.println("\n1. USD a ARS (Peso Argentino)");
            System.out.println("2. ARS a USD");
            System.out.println("3. USD a BRL (Real Brasileño)");
            System.out.println("4. BRL a USD");
            System.out.println("5. USD a COP (Peso Colombiano)");
            System.out.println("6. COP a USD");
            System.out.println("7. Conversión personalizada");
            System.out.println("8. Salir");
            System.out.print("\nSeleccione una opción: ");
            
            int opcion = scanner.nextInt();
            
            if (opcion == 8) {
                System.out.println("¡Gracias por usar el conversor!");
                break;
            }
            
            System.out.print("Ingrese la cantidad: ");
            double cantidad = scanner.nextDouble();
            
            String monedaOrigen = "";
            String monedaDestino = "";
            
            switch (opcion) {
                case 1: monedaOrigen = "USD"; monedaDestino = "ARS"; break;
                case 2: monedaOrigen = "ARS"; monedaDestino = "USD"; break;
                case 3: monedaOrigen = "USD"; monedaDestino = "BRL"; break;
                case 4: monedaOrigen = "BRL"; monedaDestino = "USD"; break;
                case 5: monedaOrigen = "USD"; monedaDestino = "COP"; break;
                case 6: monedaOrigen = "COP"; monedaDestino = "USD"; break;
                case 7:
                    System.out.print("Moneda origen (ej: USD): ");
                    monedaOrigen = scanner.next().toUpperCase();
                    System.out.print("Moneda destino (ej: EUR): ");
                    monedaDestino = scanner.next().toUpperCase();
                    break;
                default:
                    System.out.println("Opción inválida");
                    continue;
            }
            
            Conversion resultado = conversor.convertir(monedaOrigen, monedaDestino, cantidad);
            
            if (resultado != null) {
                System.out.println("\n" + resultado);
            } else {
                System.out.println("Error al realizar la conversión");
            }
        }
        
        scanner.close();
    }
}
