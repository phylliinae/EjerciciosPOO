import java.util.Scanner;

public class MaquinaExpendedora {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Precios de los productos
        double precioAgua = 1000;
        double precioJugo = 1200;
        double precioBebida = 1300;
        double precioSnack = 2000;
        double precioChocolate = 3000;

        // Stock de los productos
        int stockAgua = 5;
        int stockJugo = 4;
        int stockBebida = 3;
        int stockSnack = 2;
        int stockChocolate = 1;

        // Contadores
        int productosVendidos = 0;
        int rechazadasStock = 0;
        int rechazadasDinero = 0;

        // Cantidad vendida de cada producto
        int vendidosAgua = 0;
        int vendidosJugo = 0;
        int vendidosBebida = 0;
        int vendidosSnack = 0;
        int vendidosChocolate = 0;

        // Dinero recaudado
        double dineroRecaudado = 0;

        int opcion = -1; // Valor inicial para poder entrar al while

        while (opcion != 0) {

            System.out.println("\n--- MAQUINA EXPENDEDORA ---");
            System.out.println("1. Agua");
            System.out.println("2. Jugo");
            System.out.println("3. Bebida");
            System.out.println("4. Snack");
            System.out.println("5. Chocolate");
            System.out.println("0. Finalizar");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();

            if (opcion == 0) {
                break;
            }

            double precio = 0;
            boolean hayStock = true;

            switch (opcion) {

                case 1:
                    precio = precioAgua;

                    if (stockAgua > 0) {
                        stockAgua--;
                    } else {
                        hayStock = false;
                    }
                    break;

                case 2:
                    precio = precioJugo;

                    if (stockJugo > 0) {
                        stockJugo--;
                    } else {
                        hayStock = false;
                    }
                    break;

                case 3:
                    precio = precioBebida;

                    if (stockBebida > 0) {
                        stockBebida--;
                    } else {
                        hayStock = false;
                    }
                    break;

                case 4:
                    precio = precioSnack;

                    if (stockSnack > 0) {
                        stockSnack--;
                    } else {
                        hayStock = false;
                    }
                    break;

                case 5:
                    precio = precioChocolate;

                    if (stockChocolate > 0) {
                        stockChocolate--;
                    } else {
                        hayStock = false;
                    }
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    continue;
            }

            // Se verifica el stock antes de solicitar el dinero
            if (!hayStock) {
                System.out.println("Producto sin stock.");
                rechazadasStock++;
                continue;
            }

            System.out.print("Ingrese el dinero: ");
            double dinero = sc.nextDouble();

            if (dinero < precio) {

                System.out.println("Dinero insuficiente.");
                rechazadasDinero++;

                // Se devuelve el producto al stock
                switch (opcion) {
                    case 1:
                        stockAgua++;
                        break;
                    case 2:
                        stockJugo++;
                        break;
                    case 3:
                        stockBebida++;
                        break;
                    case 4:
                        stockSnack++;
                        break;
                    case 5:
                        stockChocolate++;
                        break;
                }

            } else {

                double vuelto = dinero - precio;

                System.out.println("Compra realizada.");
                System.out.println("Su vuelto es: $" + vuelto);

                dineroRecaudado += precio;
                productosVendidos++;

                switch (opcion) {
                    case 1:
                        vendidosAgua++;
                        break;
                    case 2:
                        vendidosJugo++;
                        break;
                    case 3:
                        vendidosBebida++;
                        break;
                    case 4:
                        vendidosSnack++;
                        break;
                    case 5:
                        vendidosChocolate++;
                        break;
                }
            }
        }

        // Determinar el producto más vendido
        String productoMasVendido = "Ninguno";
        int mayorCantidad = 0;

        if (vendidosAgua > mayorCantidad) {
            mayorCantidad = vendidosAgua;
            productoMasVendido = "Agua";
        }

        if (vendidosJugo > mayorCantidad) {
            mayorCantidad = vendidosJugo;
            productoMasVendido = "Jugo";
        }

        if (vendidosBebida > mayorCantidad) {
            mayorCantidad = vendidosBebida;
            productoMasVendido = "Bebida";
        }

        if (vendidosSnack > mayorCantidad) {
            mayorCantidad = vendidosSnack;
            productoMasVendido = "Snack";
        }

        if (vendidosChocolate > mayorCantidad) {
            mayorCantidad = vendidosChocolate;
            productoMasVendido = "Chocolate";
        }

        // Resumen final
        System.out.println("\n--- RESUMEN ---");
        System.out.println("Productos vendidos: " + productosVendidos);
        System.out.println("Compras rechazadas por falta de stock: " + rechazadasStock);
        System.out.println("Compras rechazadas por dinero insuficiente: " + rechazadasDinero);
        System.out.println("Producto mas vendido: " + productoMasVendido);
        System.out.println("Dinero recaudado: $" + dineroRecaudado);

        sc.close();
    }
}