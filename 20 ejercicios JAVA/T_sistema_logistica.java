import java.util.Scanner;
public class T_sistema_logistica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double paquetes, suma_repartidor, total_paquetes, promedio_general = 0.0;
        Double max_paquetes, min_paquetes = 0.0;
        Double paq_baja, paq_moderada, paq_alta, paq_intensiva = 0.0;
        Double porc_baja, porc_moderada, porc_alta, porc_intensiva = 0.0;
        int cant_repartidores, registro, categoria = 0;
        int total_validos, rechazados, total_procesados = 0;
        int cont_baja, cont_moderada, cont_alta, cont_intensiva = 0;
        String respuesta = "";

        do {
            total_paquetes = 0.0;
            total_validos = 0;
            rechazados = 0;
            total_procesados = 0;

            paq_baja = 0.0;
            paq_moderada = 0.0;
            paq_alta = 0.0;
            paq_intensiva = 0.0;

            cont_baja = 0;
            cont_moderada = 0;
            cont_alta = 0;
            cont_intensiva = 0;
            max_paquetes = 0.0;
            min_paquetes = 501.0;

            System.out.println("  Bienvenido al Sistema de Distribucion Logistica  ");
            System.out.println("== Cuantos repartidores desea procesar? ==");
            cant_repartidores = scanner.nextInt();
            while (cant_repartidores < 1) {
                System.out.println("Error, debe ingresar al menos 1 repartidor");
                System.out.println("Ingrese nuevamente...");
                cant_repartidores = scanner.nextInt();
            }

            for (int i = 1; i <= cant_repartidores; i++) {
                System.out.println("Procesando repartidor " + i);
                suma_repartidor = 0.0;

                for (registro = 1; registro <= 12; registro++) {
                    System.out.println("Registro " + registro + " - Ingrese las entregas realizadas en paquetes 0 a 500:");
                    paquetes = scanner.nextDouble();
                    while (paquetes < 0 || paquetes > 500) {
                        System.out.println("Error, la cantidad de paquetes debe estar entre 0 y 500");
                        System.out.println("Ingrese nuevamente...");
                        paquetes = scanner.nextDouble();
                        rechazados = rechazados + 1;
                    }

                    // Condicion multiple para clasificar y distribuir cantidades
                    if (paquetes <= 125) {
                        categoria = 1;
                        cont_baja = cont_baja + 1;
                        paq_baja = paq_baja + paquetes;
                    } else if (paquetes <= 250) {
                        categoria = 2;
                        cont_moderada = cont_moderada + 1;
                        paq_moderada = paq_moderada + paquetes;
                    } else if (paquetes <= 375) {
                        categoria = 3;
                        cont_alta = cont_alta + 1;
                        paq_alta = paq_alta + paquetes;
                    } else {
                        categoria = 4;
                        cont_intensiva = cont_intensiva + 1;
                        paq_intensiva = paq_intensiva + paquetes;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Categoria: Entrega baja");
                            break;
                        case 2:
                            System.out.println("Categoria: Entrega moderada");
                            break;
                        case 3:
                            System.out.println("Categoria: Entrega alta");
                            break;
                        case 4:
                            System.out.println("¡DESTACADO! Entrega intensiva de alto volumen");
                            break;
                    }

                    // Decisiones dobles y anidadas segun los valores registrados
                    if (paquetes <= 250) {
                        if (paquetes == 0) {
                            System.out.println("Situacion: Jornada sin entregas registradas");
                        } else {
                            System.out.println("Situacion: Ruta de distribucion local estandar");
                        }
                    } else {
                        if (paquetes >= 425) {
                            System.out.println("Situacion: Meta logistica superada - Apto para bonificacion de ruta");
                        } else {
                            System.out.println("Situacion: Cumplimiento alto de entregas programadas");
                        }
                    }

                    // Condiciones simples para mayor y menor valor
                    if (paquetes > max_paquetes) {
                        max_paquetes = paquetes;
                    }
                    if (paquetes < min_paquetes) {
                        min_paquetes = paquetes;
                    }

                    suma_repartidor = suma_repartidor + paquetes;
                    total_paquetes = total_paquetes + paquetes;
                    total_validos = total_validos + 1;
                }

                System.out.println("INFORME PARCIAL DEL REPARTIDOR " + i);
                System.out.println("Total acumulado de paquetes entregados: " + suma_repartidor + " paquetes");
                System.out.println("Promedio de paquetes por registro (12 registros): " + (suma_repartidor / 12) + " paquetes");
                if ((suma_repartidor / 12) >= 250) {
                    System.out.println("Evaluacion parcial: Cumplimiento logistico optimo");
                } else {
                    System.out.println("Evaluacion parcial: Cumplimiento logistico en desarrollo");
                }
                System.out.println("===============================================");
            }

            total_procesados = total_validos + rechazados;
            promedio_general = total_paquetes / total_validos;

            porc_baja = (cont_baja * 100.0) / total_validos;
            porc_moderada = (cont_moderada * 100.0) / total_validos;
            porc_alta = (cont_alta * 100.0) / total_validos;
            porc_intensiva = (cont_intensiva * 100.0) / total_validos;

            System.out.println("====== INFORME GENERAL DE DISTRIBUCION LOGISTICA ======");
            System.out.println("Total de registros procesados (validos + rechazados): " + total_procesados);
            System.out.println("Total acumulado de paquetes entregados: " + total_paquetes + " paquetes");
            System.out.println("Cantidad de registros validos: " + total_validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio general de entregas: " + promedio_general + " paquetes");
            System.out.println("Mayor cantidad de paquetes registrada: " + max_paquetes + " paquetes");
            System.out.println("Menor cantidad de paquetes registrada: " + min_paquetes + " paquetes");
            System.out.println("--- Distribucion de cantidades por categoria ---");
            System.out.println("Entrega baja 0-125 paq: " + cont_baja + " (" + porc_baja + "%) - Total: " + paq_baja + " paquetes");
            System.out.println("Entrega moderada 126-250 paq: " + cont_moderada + " (" + porc_moderada + "%) - Total: " + paq_moderada + " paquetes");
            System.out.println("Entrega alta 251-375 paq: " + cont_alta + " (" + porc_alta + "%) - Total: " + paq_alta + " paquetes");
            System.out.println("Entrega intensiva 376-500 paq: " + cont_intensiva + " (" + porc_intensiva + "%) - Total: " + paq_intensiva + " paquetes");

            if (promedio_general <= 125) {
                System.out.println("Clasificacion final: Cumplimiento logistico bajo");
            } else if (promedio_general <= 250) {
                System.out.println("Clasificacion final: Cumplimiento logistico moderado");
            } else if (promedio_general <= 375) {
                System.out.println("Clasificacion final: Cumplimiento logistico alto");
            } else {
                System.out.println("Clasificacion final: Cumplimiento logistico sobresaliente");
            }

            System.out.println("Desea realizar otro registro? (si/no)");
            respuesta = scanner.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
}
