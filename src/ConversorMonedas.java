public class ConversorMonedas {
    private ApiClient apiClient;
    
    public ConversorMonedas() {
        this.apiClient = new ApiClient();
    }
    
    public Conversion convertir(String monedaOrigen, String monedaDestino, double cantidad) {
        try {
            double tasaCambio = apiClient.obtenerTasaCambio(monedaOrigen, monedaDestino);
            double resultado = cantidad * tasaCambio;
            
            return new Conversion(monedaOrigen, monedaDestino, cantidad, resultado, tasaCambio);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
}
