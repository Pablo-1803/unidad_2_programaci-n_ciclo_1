import java.util.Scanner;
public class Q_asistencia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double horas, suma_trabajador, total_horas, promedio_general = 0.0;
        Double max_horas, min_horas = 0.0;
        Double horas_baja, horas_parcial, horas_completa, horas_extra = 0.0;
        Double porc_baja, porc_parcial, porc_completa, porc_extra = 0.0;
        int cant_trabajadores, registro, categoria = 0;
        int total_validos, rechazados, total_procesados = 0;
        int cont_baja, cont_parcial, cont_completa, cont_extra = 0;
        String respuesta = "";

        do {
            total_horas = 0.0;
            total_validos = 0;
            rechazados = 0;
            total_procesados = 0;

            horas_baja = 0.0;
            horas_parcial = 0.0;
            horas_completa = 0.0;
            horas_extra = 0.0;

            cont_baja = 0;
            cont_parcial = 0;
            cont_completa = 0;
            cont_extra = 0;
            max_horas = -1.0;
            min_horas = 241.0;

            System.out.println("==== Bienvenido al Sistema de Control de Asistencia ====");
            System.out.println("== Cuantos trabajadores desea procesar? ==");
            cant_trabajadores = scanner.nextInt();
            while (cant_trabajadores < 1) {
                System.out.println("Error, debe ingresar al menos 1 trabajador");
                System.out.println("Ingrese nuevamente...");
                cant_trabajadores = scanner.nextInt();
            }

            for (int i = 1; i <= cant_trabajadores; i++) {
                System.out.println("Procesando trabajador " + i);
                suma_trabajador = 0.0;

                for (registro = 1; registro <= 12; registro++) {
                    System.out.println("Registro " + registro + " - Ingrese las horas trabajadas (0 a 240 horas):");
                    horas = scanner.nextDouble();
                    while (horas < 0 || horas > 240) {
                        System.out.println("Error, las horas trabajadas deben estar entre 0 y 240");
                        System.out.println("Ingrese nuevamente...");
                        horas = scanner.nextDouble();
                        rechazados = rechazados + 1;
                    }
                    if (horas <= 60) {
                        categoria = 1;
                        cont_baja = cont_baja + 1;
                        horas_baja = horas_baja + horas;
                    } else if (horas <= 120) {
                        categoria = 2;
                        cont_parcial = cont_parcial + 1;
                        horas_parcial = horas_parcial + horas;
                    } else if (horas <= 180) {
                        categoria = 3;
                        cont_completa = cont_completa + 1;
                        horas_completa = horas_completa + horas;
                    } else {
                        categoria = 4;
                        cont_extra = cont_extra + 1;
                        horas_extra = horas_extra + horas;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Categoria: Asistencia baja");
                            break;
                        case 2:
                            System.out.println("Categoria: Jornada parcial");
                            break;
                        case 3:
                            System.out.println("Categoria: Jornada completa");
                            break;
                        case 4:
                            System.out.println("¡ALERTA! Jornada extendida con horas extras");
                            break;
                    }
                    if (horas <= 120) {
                        if (horas == 0) {
                            System.out.println("Situacion: Inasistencia total registrada en el periodo");
                        } else {
                            System.out.println("Situacion: Asistencia reducida o medio tiempo");
                        }
                    } else {
                        if (horas >= 200) {
                            System.out.println("Situacion: Sobrecarga horaria - Verificar limite legal");
                        } else {
                            System.out.println("Situacion: Cumplimiento regular de asistencia laboral");
                        }
                    }
                    if (horas > max_horas) {
                        max_horas = horas;
                    }
                    if (horas < min_horas) {
                        min_horas = horas;
                    }
                    suma_trabajador = suma_trabajador + horas;
                    total_horas = total_horas + horas;
                    total_validos = total_validos + 1;
                }

                System.out.println("INFORME PARCIAL DEL TRABAJADOR " + i);
                System.out.println("Total de horas trabajadas: " + suma_trabajador + " horas");
                System.out.println("Promedio de horas por registro (12 registros): " + (suma_trabajador / 12) + " horas");
                if (suma_trabajador >= 1440) {
                    System.out.println("Evaluacion parcial: Cumplimiento alto de asistencia anual/grupal");
                } else {
                    System.out.println("Evaluacion parcial: Asistencia por debajo de la jornada completa");
                }
                System.out.println("===============================================");
            }

            total_procesados = total_validos + rechazados;
            promedio_general = total_horas / total_validos;

            porc_baja = (cont_baja * 100.0) / total_validos;
            porc_parcial = (cont_parcial * 100.0) / total_validos;
            porc_completa = (cont_completa * 100.0) / total_validos;
            porc_extra = (cont_extra * 100.0) / total_validos;

            System.out.println("====== INFORME GENERAL DE CONTROL DE ASISTENCIA ======");
            System.out.println("Total de registros procesados (validos + rechazados): " + total_procesados);
            System.out.println("Total acumulado de horas trabajadas: " + total_horas + " horas");
            System.out.println("Cantidad de registros validos: " + total_validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio general de horas trabajadas: " + promedio_general + " horas");
            System.out.println("Mayor cantidad de horas registrada: " + max_horas + " horas");
            System.out.println("Menor cantidad de horas registrada: " + min_horas + " horas");
            System.out.println("--- Distribucion de cantidades por categoria ---");
            System.out.println("Asistencia baja (0-60 h): " + cont_baja + " registros (" + porc_baja + "%) - Total: " + horas_baja + " horas");
            System.out.println("Jornada parcial (61-120 h): " + cont_parcial + " registros (" + porc_parcial + "%) - Total: " + horas_parcial + " horas");
            System.out.println("Jornada completa (121-180 h): " + cont_completa + " registros (" + porc_completa + "%) - Total: " + horas_completa + " horas");
            System.out.println("Jornada extendida (181-240 h): " + cont_extra + " registros (" + porc_extra + "%) - Total: " + horas_extra + " horas");

            if (promedio_general <= 60) {
                System.out.println("Clasificacion final: Asistencia laboral critica / baja");
            } else if (promedio_general <= 120) {
                System.out.println("Clasificacion final: Asistencia laboral parcial");
            } else if (promedio_general <= 180) {
                System.out.println("Clasificacion final: Asistencia laboral optima");
            } else {
                System.out.println("Clasificacion final: Asistencia laboral intensiva con horas extras");
            }

            System.out.println("Desea realizar otro registro? (si/no)");
            respuesta = scanner.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
    
}
