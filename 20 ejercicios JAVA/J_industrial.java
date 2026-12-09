import java.util.Scanner;
public class J_industrial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double unidades = 0.0;
        Double promedio, total_unidades = 0.0;
        int cant_grupos, suma_grupo, num_grupo, operario, rechazados, total_validos = 0;
        Double max_unidades, min_unidades, mejor_promedio, mejor_grupo, mayor_produccion = 0.0;
        int cont_baja, cont_normal, cont_alta, cont_muyalta = 0;
        String respuesta = "";
        do {
            total_unidades = 0.0;
            total_validos = 0;
            rechazados = 0;

            cont_baja = 0;
            cont_normal = 0;
            cont_alta = 0;
            cont_muyalta = 0;

            max_unidades = 0.0;
            min_unidades = 2001.0;
            mejor_promedio = 0.0;
            mejor_grupo = 0.0;

            System.out.println(" === Control de producción industrial === ");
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
                for(operario = 1; operario <= 8; operario++) {
                    System.out.print("Operario " + operario + " ingrese las unidades fabricadas de 10 a 2000: ");
                    unidades = sc.nextDouble();
                    while (unidades < 10 || unidades > 2000) {
                        System.out.println("Las unidades deben comprenderse entre 10 a 2000 unidades fabricadas.");
                        System.out.print("Ingrese de nuevo las unidades del operario Nro " + operario+": ");
                        unidades = sc.nextDouble();
                        rechazados = rechazados + 1;
                    }
                    if (unidades >= 10 && unidades <= 500) {
                        System.out.println("CATEGORIA: Produccion baja");
                        cont_baja = cont_baja + 1;
                    } else if (unidades >= 501 && unidades <= 1000) {
                        System.out.println("CATEGORIA: Produccion normal");
                        cont_normal = cont_normal + 1;
                    } else if (unidades >= 1001 && unidades <= 1500) {
                        System.out.println("CATEGORIA: Produccion alta");
                        cont_alta = cont_alta + 1;
                    } 
                    if (unidades >= 1501 && unidades <= 2000) {
                        System.out.println("¡Operario de produccion muy alta en el grupo Nro: "+i+"!");
                        cont_muyalta = cont_muyalta + 1;
                    }
                    if(unidades>max_unidades){
                        max_unidades = unidades;
                    }
                    if(unidades<min_unidades){
                        min_unidades = unidades;
                    }
                    suma_grupo = (int) (suma_grupo + unidades);
                    total_unidades = total_unidades + unidades;
                    total_validos = total_validos + 1;

                }
                promedio = (double) (suma_grupo / 8);
                if(promedio>mayor_produccion){
                    mayor_produccion = promedio;
                    mejor_grupo = (double) i;
                }
                System.out.println("   INFORME PARCIAL DEL GRUPO   ");
                System.out.println("Suma de unidades del grupo: " + suma_grupo);
                System.out.println("Promedio de unidades del grupo: " + promedio);

            }
            if (total_validos > 0){
            System.out.println("================================================================");
            System.out.println("       INFORME GENERAL     ");
            System.out.println("Total de registros validos: " + total_validos);
            System.out.println("Registros rechazados o errores: " + rechazados);
            System.out.println("Unidades totales administradas: " + total_unidades);
            System.out.println("Promedio general: " + (total_unidades / total_validos));
            System.out.println("Produccion maxima: " + max_unidades+" unidades");
            System.out.println("Produccion minima: " + min_unidades+" unidades");
            System.out.println("Grupo con mayor produccion: Grupo " + mejor_grupo + " con un promedio de: " + mayor_produccion+" unidades");
            System.out.println("");
            System.out.println("     Clasificacion y porcentajes    ");
            System.out.println("Unidades Bajas: " + cont_baja + " (" + (cont_baja * 100.0 / total_validos) + "%)");
            System.out.println("Unidades Normales: " + cont_normal + " (" + (cont_normal * 100.0 / total_validos) + "%)");
            System.out.println("Unidades Altas: " + cont_alta + " (" + (cont_alta    * 100.0 / total_validos) + "%)");
            System.out.println("Operario Preferencial Élite: " + cont_muyalta+" (" + (cont_muyalta    * 100.0 / total_validos) + "%)");
        }else{
            System.out.println("No se procesaron vendedores válidos.");
        }
            System.out.print("Desea evaluar otro conjunto de grupos? (si/no): ");
            respuesta = sc.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
}
