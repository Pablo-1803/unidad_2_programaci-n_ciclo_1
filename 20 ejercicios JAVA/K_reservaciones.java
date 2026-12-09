import java.util.Scanner;
public class K_reservaciones {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int total_personas = 0;
        double promedio_noches = 0, porcentaje_cortos = 0, porcentaje_largos = 0.0;
        String respuesta = "";
        do {
            int total_noches_general = 0;
            int total_registros_validos = 0;
            int max_noches = 0;
            int min_noches = 31;
            int cant_grupos = 0;
            int suma_noches_grupo = 0;
            int persona = 0;
            int noches = 0;
            int huespedes_cortos = 0;
            int huespedes_largos = 0;

            System.out.println("==== Bienvenido al programa de reservas ====");
            System.out.println("==  Cuantos grupos desea registrar?  ==");
            cant_grupos = scanner.nextInt();
            for (int num_grupo = 1; num_grupo <= cant_grupos; num_grupo++) {
                System.out.println("=== Procesando grupo " + num_grupo + " ===");
                suma_noches_grupo = 0;
                for (persona = 1; persona <= 5; persona++) {
                    System.out.println("Persona " + persona + " Cuantas noches desea quedarse?");
                    noches = scanner.nextInt();
                    while (noches < 1 || noches > 30) {
                        System.out.println("Error, el valor debe ser entre 1 y 30");
                        System.out.println("Ingrese nuevamente...");
                        noches = scanner.nextInt();
                    }
                    suma_noches_grupo = suma_noches_grupo + noches;
                    total_noches_general = total_noches_general + noches;
                    if (noches <= 5) {
                        huespedes_cortos = huespedes_cortos + 1;
                        System.out.println("Clasificacion: Huesped de estadia corta");    
                    } else {
                        huespedes_largos = huespedes_largos + 1;
                        System.out.println("Clasificacion: Huesped de estadia larga");
                        if (noches == 30) {
                            System.out.println("Este huesped alcanzo la estadia maxima");
                        }
                    }
                    if (noches > max_noches){
                        max_noches = noches;
                    }
                    if (noches < min_noches) {
                        min_noches = noches;
                    }
                }
                System.out.println("El total de noches de este grupo fue: " + suma_noches_grupo); 
                total_personas = cant_grupos * 5;
                promedio_noches = total_noches_general/total_personas;
                porcentaje_cortos = (huespedes_cortos * 100)/total_personas;
                porcentaje_largos = (huespedes_largos * 100)/total_personas;
            }
            System.out.println("======  INFORME DE LOS DATOS  ======");
            System.out.println("El total general de noches reservadas fue: " + total_noches_general);
            System.out.println("La reserva maxima fue de: " + max_noches + " noches");
            System.out.println("La reserva minima fue de: " + min_noches + " noches");
            System.out.println("El total de personas es: " + total_personas);
            System.out.println("El promedio de noches por persona es: " + promedio_noches);
            System.out.println("Porcentaje de estadias cortas: " + porcentaje_cortos + "%");
            System.out.println("Porcentaje de estadias largas: " + porcentaje_largos + "%");
            


        System.out.println("¿Desea procesar un nuevo informe? (si/no)");
        respuesta = scanner.next();
        } while (respuesta.equals("si"));      

    }
}