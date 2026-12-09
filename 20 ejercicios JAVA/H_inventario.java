import java.util.Scanner;
public class H_inventario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double stock, promedio, total_stock = 0.0;
        int cant_grupos, suma_grupo, num_grupo, producto, rechazados, total_validos = 0;
        Double max_stock, min_stock, mejor_promedio, mejor_grupo = 0.0;
        int cont_baja, cont_media, cont_alta = 0;
        String respuesta = "";
        do {
            total_stock = 0.0;
            total_validos = 0;
            rechazados = 0;

            cont_baja = 0;
            cont_media = 0;
            cont_alta = 0;

            max_stock = 0.0;
            min_stock = 1001.0;
            mejor_promedio = 0.0;
            mejor_grupo = 0.0;

            System.out.println(" === Control de inventario === ");
            System.out.print("Ingrese la cantidad de grupos que desea evaluar:  ");
            cant_grupos = sc.nextInt();
            while (cant_grupos < 1 || cant_grupos > 10) {
                System.out.println("Solo se puede hasta 10 grupos");
                System.out.print("Ingrese nuevamente...");
                cant_grupos = sc.nextInt();
            }
            for (int i = 1; i <= cant_grupos; i++) {
                System.out.println("Procesando grupo " + i);
                suma_grupo = 0;
                promedio = 0.0;
                for(producto = 1; producto <= 8; producto++) {
                    System.out.print("Producto " + producto + " ingrese el stock:  ");
                    stock = sc.nextDouble();
                    while (stock < 1 || stock > 1000) {
                        System.out.println("El stock debe estar entre 1 y 1000");
                        System.out.print("Ingrese nuevamente el stock del producto " + producto + ": ");
                        stock = sc.nextDouble();
                        rechazados = rechazados + 1;
                    }
                    if (stock >= 1 && stock <= 200) {
                        System.out.println("CATEGORIA: STOCK BAJO");
                        cont_baja = cont_baja + 1;
                    } else if (stock >= 201 && stock <= 600) {
                        System.out.println("CATEGORIA: STOCK MEDIO");
                        cont_media = cont_media + 1;
                    } else if (stock >= 601 && stock <= 1000) {
                        System.out.println("CATEGORIA: STOCK ALTO");
                        cont_alta = cont_alta + 1;
                    } 
                    if(stock>max_stock){
                        max_stock = stock;
                    }
                    if(stock<min_stock){
                        min_stock = stock;
                    }
                    suma_grupo = (int) (suma_grupo + stock);
                    total_stock = total_stock + stock;
                    total_validos = total_validos + 1;

                }
                promedio = (double) (suma_grupo / 8);
                if(promedio>mejor_promedio){
                    mejor_promedio = promedio;
                    mejor_grupo = (double) i;
                }
                System.out.println("   INFORME PARCIAL DEL GRUPO   ");
                System.out.println("Suma de stock del grupo: " + suma_grupo);
                System.out.println("Promedio del grupo: " + promedio);

            }
            if (total_validos > 0){System.out.println("       INFORME GENERAL     ");
            System.out.println("Cantidad de stock evaluado: " + total_validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Suma de todas las ventas: " + total_stock);
            System.out.println(" Promedio general: "+ (total_stock / total_validos));
            System.out.println("Stock más alto: " + max_stock);
            System.out.println("Stock más bajo: " + min_stock);
            System.out.println("Grupo con mejor promedio: " + mejor_grupo + " con un promedio de: " + mejor_promedio);
            System.out.println("     Clasificacion y porcentajes    ");
            System.out.println("Stock Bajo: " + cont_baja + " (" + (cont_baja * 100.0 / total_validos) + "%)");
            System.out.println("Stock Medio: " + cont_media + " (" + (cont_media * 100.0 / total_validos) + "%)");
            System.out.println("Stock Alto: " + cont_alta + " (" + (cont_alta * 100.0 / total_validos) + "%)");
        }else{
            System.out.println("No se procesaron vendedores válidos.");
        }
            System.out.print("Desea evaluar otro conjunto de grupos? (si/no): ");
            respuesta = sc.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
}
