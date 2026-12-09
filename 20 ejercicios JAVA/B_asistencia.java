import java.util.Scanner;
public class B_asistencia {
    public static void main(String[] args) {
        String respuesta;
        do{
        Scanner scanner = new Scanner(System.in);
        Double horas = 0.0;
        Double suma_grupo = 0.0;
        Double max_horas = 0.0; Double min_horas = 0.0;

        int cant_grupos, trabajador, num_grupo = 0;
        int total_validos, rechazados = 0;
        int cont_bajo, cont_normal, cont_alto = 0;
        Double total_general = 0.0;
        total_validos = 0;
        rechazados = 0;
        
        cont_bajo = 0;
        cont_normal = 0;
        cont_alto = 0;
        
        max_horas = 0.0;
        min_horas = 250.0;
        System.out.println("==== Bienvenido al Sistema de Control de Asistencia ====");
        System.out.println("== Cuantos grupos desea procesar? ==");
        cant_grupos = scanner.nextInt();
        while (cant_grupos < 1 || cant_grupos > 10) {
            System.out.println("Solo se puede ingresar entre 1 y 10 grupos");
            System.out.println("Ingrese nuevamente...");
            cant_grupos = scanner.nextInt();
        }
        for (int i = 1; i <= cant_grupos; i++) {
            System.out.println("=== Procesando grupo " + i + " ===");
            suma_grupo = 0.0;
            for (trabajador = 1; trabajador <= 5; trabajador++) {
                System.out.println("Trabajador " + trabajador + " - Ingrese las horas trabajadas (1 a 240 horas):");
                horas = scanner.nextDouble();
                while (horas < 1 || horas > 240) {
                    System.out.println("Error, las horas trabajadas deben estar entre 1 y 240");
                    System.out.println("Ingrese nuevamente...");
                    horas = scanner.nextDouble();
                    rechazados = rechazados + 1;
                }
                if (horas <= 60) {
                    System.out.println("Clasificacion: Baja asistencia");
                    cont_bajo = cont_bajo + 1;
                } else if (horas <= 120) {
                    System.out.println("Clasificacion: Asistencia normal");
                    cont_normal = cont_normal + 1;
                } else {
                    System.out.println("Clasificacion: Alta asistencia");
                    cont_alto = cont_alto + 1;
                }
                if (horas > max_horas) {
                    max_horas = horas;
                }
                if (horas < min_horas) {
                    min_horas = horas;
                }
                suma_grupo = suma_grupo + horas;
                total_general = total_general + horas;
                total_validos = total_validos + 1;
            }
            System.out.println("El total de horas del grupo " + i + " fue: " + suma_grupo);
            System.out.println("El promedio de horas del grupo " + i + " fue: " + (suma_grupo / 5));
        }

        System.out.println("==== Resumen ====");
        System.out.println("Total de trabajadores validados: " + total_validos);
        System.out.println("Total de trabajadores rechazados: " + rechazados);
        System.out.println("Total de horas trabajadas: " + total_general);
        System.out.println("Promedio de horas trabajadas: " + (total_general / total_validos));
        System.out.println("       CATEGORIAS Y PORCENTAJES     ");
        System.out.println("Trabajadores con bajo rendimiento: " + cont_bajo + " (" + (cont_bajo * 100 / total_validos) + "%)");
        System.out.println("Trabajadores con rendimiento normal: " + cont_normal + " (" + (cont_normal * 100 / total_validos) + "%)");
        System.out.println("Trabajadores con alto rendimiento: " + cont_alto + " (" + (cont_alto * 100 / total_validos) + "%)");
        System.out.println("Horas máximas trabajadas: " + max_horas);
        System.out.println("Horas mínimas trabajadas: " + min_horas);
        System.out.println("Desea procesar otro conjunto de grupos? (si/no)");
        respuesta = scanner.next();
    }while (respuesta.equalsIgnoreCase("si"));
    }
}
