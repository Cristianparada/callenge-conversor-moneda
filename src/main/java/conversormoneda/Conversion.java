package conversormoneda;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Conversion {



    private void imprimirMenu(){
        System.out.println( """
                
                *********************************************
                *      Sea bienvenido/a al Conversor de Moneda =]     *
                *********************************************
        1) Dólar => Peso argentino
        2) Peso argentino => Dólar
        3) Dólar => Real brasileño
        4) Real brasileño => Dólar
        5) Dólar => Peso colombiano
        6) Peso colombiano => Dólar
        7) Salir
                *********************************************
                Indique una opción del listado:
        """);
    }

    private double indicarCantidad(){

        double cantidad;

        System.out.println("Ingrese la cantidad a convertir: ");
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextDouble()){
            cantidad = scanner.nextDouble();
        } else {
            throw new InputMismatchException("El valor que ingreso para la cantidad no es valido, ingrese un número ");
        }

        if (cantidad <= 0) {
            throw new ArithmeticException("La cantidad a convertir no puede ser menor o igual a cero ");
        }

        return cantidad;
    }

    public void iniciarConversion(){
        Scanner scanner = new Scanner(System.in);
        int opcion;

        while (true){
            try{
                imprimirMenu();
                if (scanner.hasNextInt()){
                    opcion =scanner.nextInt();
                } else{
                    scanner.next();
                    throw new InputMismatchException("La opción que ingresó no es valida, ingrese un número");
                }

                switch (opcion){
                    case 1 -> convertirMoneda(new Conversor("USD", "ARS", indicarCantidad()));
                    case 2 -> convertirMoneda(new Conversor("ARS", "USD", indicarCantidad()));
                    case 3 -> convertirMoneda(new Conversor("USD", "BRL", indicarCantidad()));
                    case 4 -> convertirMoneda(new Conversor("BRL", "USD", indicarCantidad()));
                    case 5 -> convertirMoneda(new Conversor("USD", "COP", indicarCantidad()));
                    case 6 -> convertirMoneda(new Conversor("COP", "USD", indicarCantidad()));
                    case 7 -> {
                        System.out.println("Ha salido del conversor");
                        scanner.close();
                    return;
                    }
                    default -> System.out.println("Debe seleccionar una opcion valida");
                }
            } catch (ArithmeticException | InputMismatchException e){
                System.out.println(e.getMessage());
            } catch (Exception e){
                System.out.println("Ha ocurrido un error inesperado "+e.getMessage());
            }
        }

    }

    private void convertirMoneda(Conversor conversor){

        Gson gson = new Gson();
        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(conversor.getUrl()))
                .build();

        try {
            HttpResponse<String> response = cliente.send(request,HttpResponse.BodyHandlers.ofString());

            RespuestaConversionAPI datosJson = gson.fromJson(response.body(),RespuestaConversionAPI.class);
            if ("success".equalsIgnoreCase(datosJson.getResult())){
                System.out.println(" El resultado de convertir "+conversor.getCantidadAConvertir()
                        +" "+conversor.getSiglaMonedaBase()+" a "
                        +conversor.getSiglaMonedaConvertida()+" es de "
                        +datosJson.getConversion_result()+" "+conversor.getSiglaMonedaConvertida());
            } else {
                System.out.println("Error en la conversion");
            }


        } catch (IOException | InterruptedException e) {
            System.out.println("Error al realizar la peticion "+e.getMessage());
        }


    }



}
