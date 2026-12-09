import java.util.Scanner;
public class M_hospital {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double prioridad, suma_paciente, total_prioridad, promedio_general = 0.0;
        Double max_prioridad, min_prioridad = 0.0;
        int cant_pacientes, registro, categoria = 0;
        int total_validos, rechazados, total_procesados = 0;
        int op_exitosas_paciente, total_op_exitosas = 0;
        int cont_baja, cont_moderada, cont_alta, cont_critica = 0;
        String respuesta = "";

        do {
            total_prioridad = 0.0;
            total_validos = 0;
            rechazados = 0;
            total_procesados = 0;
            total_op_exitosas = 0;

            cont_baja = 0;
            cont_moderada = 0;
            cont_alta = 0;
            cont_critica = 0;
            max_prioridad = 0.0;
            min_prioridad = 101.0;

            System.out.println("==== Bienvenido al Sistema Hospitalario ====");
            System.out.println("== Cuantos pacientes desea procesar? ==");
            cant_pacientes = scanner.nextInt();
            while (cant_pacientes < 1) {
                System.out.println("Error, debe ingresar al menos 1 paciente");
                System.out.println("Ingrese nuevamente...");
                cant_pacientes = scanner.nextInt();
            }

            for (int i = 1; i <= cant_pacientes; i++) {
                System.out.println("Procesando paciente " + i);
                suma_paciente = 0.0;
                op_exitosas_paciente = 0;

                for (registro = 1; registro <= 5; registro++) {
                    System.out.println("Registro " + registro + " - Ingrese el nivel de prioridad en puntos del 1 a 100:");
                    prioridad = scanner.nextDouble();
                    while (prioridad < 1 || prioridad > 100) {
                        System.out.println("Error, el nivel de prioridad debe estar entre 1 y 100");
                        System.out.println("Ingrese nuevamente...");
                        prioridad = scanner.nextDouble();
                        rechazados = rechazados + 1;
                    }
                    if (prioridad <= 25) {
                        categoria = 1;
                        cont_baja = cont_baja + 1;
                    } else if (prioridad <= 50) {
                        categoria = 2;
                        cont_moderada = cont_moderada + 1;
                    } else if (prioridad <= 75) {
                        categoria = 3;
                        cont_alta = cont_alta + 1;
                    } else {
                        categoria = 4;
                        cont_critica = cont_critica + 1;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Categoria: Prioridad baja");
                            break;
                        case 2:
                            System.out.println("Categoria: Prioridad moderada");
                            break;
                        case 3:
                            System.out.println("Categoria: Prioridad alta");
                            break;
                        case 4:
                            System.out.println("¡ALERTA! Prioridad critica");
                            break;
                    }
                    if (prioridad <= 50) {
                        if (prioridad <= 25) {
                            System.out.println("Situacion: Consulta externa");
                        } else {
                            System.out.println("Situacion: Observacion ambulatoria");
                        }
                        op_exitosas_paciente = op_exitosas_paciente + 1;
                        total_op_exitosas = total_op_exitosas + 1;
                    } else {
                        if (prioridad >= 85) {
                            System.out.println("Situacion: Cirugia de emergencia ");
                        } else {
                            System.out.println("Situacion: Atencion especializada");
                        }
                        op_exitosas_paciente = op_exitosas_paciente + 1;
                        total_op_exitosas = total_op_exitosas + 1;
                    }
                    if (prioridad > max_prioridad) {
                        max_prioridad = prioridad;
                    }
                    if (prioridad < min_prioridad) {
                        min_prioridad = prioridad;
                    }

                    suma_paciente = suma_paciente + prioridad;
                    total_prioridad = total_prioridad + prioridad;
                    total_validos = total_validos + 1;
                }

                System.out.println("INFORME PARCIAL DEL PACIENTE " + i);
                System.out.println("Total de puntos de prioridad del paciente: " + suma_paciente + " puntos");
                System.out.println("Promedio de prioridad del paciente: " + (suma_paciente / 5) + " puntos");
                System.out.println("Operaciones exitosas del paciente: " + op_exitosas_paciente);
                System.out.println("===============================================");
            }

            total_procesados = total_validos + rechazados;
            promedio_general = total_prioridad / total_validos;

            System.out.println("====== INFORME GENERAL DEL SISTEMA HOSPITALARIO ======");
            System.out.println("Total de registros procesados (validos + rechazados): " + total_procesados);
            System.out.println("Total acumulado de prioridad: " + total_prioridad + " puntos");
            System.out.println("Cantidad de registros validos: " + total_validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Total de operaciones exitosas registradas: " + total_op_exitosas);
            System.out.println("Promedio general de prioridad: " + promedio_general + " puntos");
            System.out.println("Mayor valor registrado: " + max_prioridad + " puntos");
            System.out.println("Menor valor registrado: " + min_prioridad + " puntos");
            System.out.println("Cantidad de registros por categoria:");
            System.out.println("Prioridad baja 1-25: " + cont_baja);
            System.out.println("Prioridad moderada 26-50: " + cont_moderada);
            System.out.println("Prioridad alta 51-75: " + cont_alta);
            System.out.println("Prioridad critica 76-100: " + cont_critica);

            if (promedio_general <= 25) {
                System.out.println("Clasificacion: Demanda hospitalaria estable");
            } else if (promedio_general <= 50) {
                System.out.println("Clasificacion: Demanda hospitalaria moderada");
            } else if (promedio_general <= 75) {
                System.out.println("Clasificacion: Demanda hospitalaria alta");
            } else {
                System.out.println("Clasificacion: Estado critico hospitalario");
            }

            System.out.println("Desea realizar otro registro? (si/no)");
            respuesta = scanner.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
}
