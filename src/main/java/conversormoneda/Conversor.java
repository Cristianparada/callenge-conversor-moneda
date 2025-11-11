package conversormoneda;

public class Conversor {
    private String siglaMonedaBase;
    private String siglaMonedaConvertida;
    private double cantidadAConvertir;
    private String Url;

    private final String  URL_BASE = "https://v6.exchangerate-api.com/v6/b2335df98097f93cda7cc5f4/pair/";

    public Conversor(String siglaMonedaBase, String siglaMonedaConvertida, double cantidadAConvertir) {
        this.siglaMonedaBase = siglaMonedaBase;
        this.siglaMonedaConvertida = siglaMonedaConvertida;
        this.cantidadAConvertir = cantidadAConvertir;
        this.Url = URL_BASE+siglaMonedaBase+"/"+siglaMonedaConvertida+"/"+cantidadAConvertir;
    }

    public String getSiglaMonedaBase() {
        return siglaMonedaBase;
    }


    public String getSiglaMonedaConvertida() {
        return siglaMonedaConvertida;
    }


    public double getCantidadAConvertir() {
        return cantidadAConvertir;
    }


    public String getUrl() {
        return Url;
    }


    @Override
    public String toString() {
        return "Conversor{" +
                "siglaMonedaBase='" + siglaMonedaBase + '\'' +
                ", siglaMonedaConvertida='" + siglaMonedaConvertida + '\'' +
                ", cantidadAConvertir=" + cantidadAConvertir +
                ", URL_BASE='" + URL_BASE + '\'' +
                ", Url='" + Url + '\'' +
                '}';
    }
}
