import java.util.Scanner;
public class E_logistica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String respuesta = "";
        do{
            Double entregas, suma_grupo = 0.0;
            Double max_entrega = 0.0, min_entrega = 501.0;

            int cant_grupos, num_grupo, registros = 0;
            int total_validos= 0, rechazados = 0;
            int cont_bajo= 0, cont_medio= 0, cont_alto= 0;

            System.out.println(" ==== SISTEMA DE LOGISTICA ==== ");
            System.out.print("¿Cuántos grupos de repartidores desea procesar?: ");
            cant_grupos = sc.nextInt();
                while(cant_grupos <1 || cant_grupos > 10){
                    System.out.println("Solo se pueden procesar hasta 10 grupos");
                    System.out.print("Ingrese nuevamente: ");
                    cant_grupos = sc.nextInt();
                }
            for(int i = 1; i <= cant_grupos; i++){
                System.out.print("Procesando grupo: "+i);
                suma_grupo = 0.0;
                for (int registro = 1; registro <= 5; registro++){
                   System.out.println(" Repartidor "+registro+" - Ingrese el numero de paquetes: ");
                   entregas = sc.nextDouble();
                   while(entregas < 1 || entregas > 500){
                       System.out.println("Error: Entregas fuera de rango. Debe ser entre 1 y 500");
                       System.out.print("Ingrese nuevamente las entregas Nro: "+registro+" ");
                       entregas = sc.nextDouble();
                       rechazados = rechazados + 1;
                    } 
                    if (entregas >= 1 && entregas <= 150){
                    System.out.println("Cumplimiento Bajo");
                    cont_bajo = cont_bajo + 1;
                    }
                    if(entregas >= 151 && entregas <= 350){
                    System.out.println("Cumplimiento Medio");
                    cont_medio = cont_medio + 1;
                    }
                    if(entregas >= 351 && entregas <= 500){
                      System.out.println("Cumplimiento Alto");
                      cont_alto = cont_alto + 1;
                    }
                    if (entregas > max_entrega){
                        max_entrega = entregas;
                    }
                    if (entregas < min_entrega){
                        min_entrega = entregas;
                    }
                    suma_grupo = suma_grupo + entregas;
                    total_validos = total_validos + 1;
                }
                System.out.println("===========================");
                System.out.println("Informe parcial del grupo: "+i);
                System.out.println("Suma de todas las entregas: "+suma_grupo);
                System.out.println("Promedio de entregas: "+(suma_grupo/5));
                }
                System.out.println(" === INFORME GENERAL DE TODOS LOS GRUPOS === ");
                if(total_validos > 0){
                System.out.println("Total de registros válidos: " + total_validos);
                System.out.println("Total de registros rechazados: " + rechazados);
                System.out.println("Promedio general: " + (suma_grupo / total_validos));
                System.out.println("Entrega más alta:" + max_entrega);
                System.out.println("Entrega más baja: " + min_entrega);

                System.out.println("Clasificacion y porcentajes");
                System.out.println("- Bajo: " + (cont_bajo * 100) / total_validos+"%");
                System.out.println("- Medio: " + (cont_medio * 100) / total_validos+"%");
                System.out.println("- Alto: " + (cont_alto * 100) / total_validos+"%");
                }else {
                    System.out.println("No se ingresaron calificaciones válidas.");
                }
                System.out.print("Desea procesar otro grupo? (si/no): ");
                respuesta = sc.next();
            } while (respuesta.equalsIgnoreCase("si"));
    }
}