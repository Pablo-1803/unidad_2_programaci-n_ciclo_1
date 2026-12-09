import java.util.Scanner;
public class O_trasporte {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double distancia, suma_conductor, total_distancia, promedio_general = 0.0;
        Double max_distancia, min_distancia = 0.0;
        Double acum_corto_medio, acum_largo_extenso = 0.0;
        int cant_conductores, registro, categoria = 0;
        int total_validos, rechazados, total_procesados = 0;
        int cont_corta, cont_media, cont_larga, cont_extensa = 0;
        String respuesta = "";

        do {
            total_distancia = 0.0;
            total_validos = 0;
            rechazados = 0;
            total_procesados = 0;
            acum_corto_medio = 0.0;
            acum_largo_extenso = 0.0;

            cont_corta = 0;
            cont_media = 0;
            cont_larga = 0;
            cont_extensa = 0;
            max_distancia = 0.0;
            min_distancia = 501.0;

            System.out.println("   Bienvenido al Sistema de Transporte   ");
            System.out.println("   Cuantos conductores desea procesar?   ");
            cant_conductores = scanner.nextInt();
            while (cant_conductores < 1) {
                System.out.println("Error, debe ingresar al menos 1 conductor");
                System.out.println("Ingrese nuevamente...");
                cant_conductores = scanner.nextInt();
            }

            for (int i = 1; i <= cant_conductores; i++) {
                System.out.println("Procesando conductor " + i);
                suma_conductor = 0.0;

                for (registro = 1; registro <= 12; registro++) {
                    System.out.println("Viaje " + registro + " - Ingrese la distancia recorrida en km (1 a 500):");
                    distancia = scanner.nextDouble();
                    while (distancia < 1 || distancia > 500) {
                        System.out.println("Error, la distancia debe estar entre 1 y 500 km");
                        System.out.println("Ingrese nuevamente...");
                        distancia = scanner.nextDouble();
                        rechazados = rechazados + 1;
                    }
                    if (distancia <= 125) {
                        categoria = 1;
                        cont_corta = cont_corta + 1;
                    } else if (distancia <= 250) {
                        categoria = 2;
                        cont_media = cont_media + 1;
                    } else if (distancia <= 375) {
                        categoria = 3;
                        cont_larga = cont_larga + 1;
                    } else {
                        categoria = 4;
                        cont_extensa = cont_extensa + 1;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Categoria: Ruta corta");
                            break;
                        case 2:
                            System.out.println("Categoria: Ruta media");
                            break;
                        case 3:
                            System.out.println("Categoria: Ruta larga");
                            break;
                        case 4:
                            System.out.println("¡ALERTA! Ruta extensa de alto recorrido");
                            break;
                    }
                    if (distancia <= 250) {
                        acum_corto_medio = acum_corto_medio + distancia;
                        if (distancia <= 125) {
                            System.out.println("Situacion: Traslado urbano local");
                        } else {
                            System.out.println("Situacion: Traslado intermunicipal");
                        }
                    } else {
                        acum_largo_extenso = acum_largo_extenso + distancia;
                        if (distancia >= 420) {
                            System.out.println("Situacion: Ruta nacional - Requiere control de descanso");
                        } else {
                            System.out.println("Situacion: Ruta regional interprovincial");
                        }
                    }

                    // Condiciones simples para mayor y menor valor
                    if (distancia > max_distancia) {
                        max_distancia = distancia;
                    }
                    if (distancia < min_distancia) {
                        min_distancia = distancia;
                    }

                    suma_conductor = suma_conductor + distancia;
                    total_distancia = total_distancia + distancia;
                    total_validos = total_validos + 1;
                }

                System.out.println("INFORME PARCIAL DEL CONDUCTOR " + i);
                System.out.println("Total acumulado de distancia recorrida: " + suma_conductor + " km");
                System.out.println("Promedio de distancia por viaje (12 viajes): " + (suma_conductor / 12) + " km");
                if (suma_conductor > 3000) {
                    System.out.println("Analisis parcial: Conductor con alta carga de kilometraje acumulado");
                } else {
                    System.out.println("Analisis parcial: Conductor dentro del rango estandar de kilometraje");
                }
                System.out.println("===============================================");
            }

            total_procesados = total_validos + rechazados;
            promedio_general = total_distancia / total_validos;

            System.out.println("   INFORME GENERAL DEL SISTEMA DE TRANSPORTE   ");
            System.out.println("Total de registros procesados (validos + rechazados): " + total_procesados);
            System.out.println("Total acumulado de distancia recorrida: " + total_distancia + " km");
            System.out.println("Cantidad de registros validos: " + total_validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio general de distancia: " + promedio_general + " km");
            System.out.println("Mayor distancia registrada: " + max_distancia + " km");
            System.out.println("Menor distancia registrada: " + min_distancia + " km");
            System.out.println("Cantidad de registros por categoria:");
            System.out.println("Ruta corta 1-125 km: " + cont_corta);
            System.out.println("Ruta media 126-250 km: " + cont_media);
            System.out.println("Ruta larga 251-375 km: " + cont_larga);
            System.out.println("Ruta extensa 376-500 km: " + cont_extensa);
            System.out.println("--- Analisis de resultados acumulados ---");
            System.out.println("Acumulado en rutas cortas y medias: " + acum_corto_medio + " km");
            System.out.println("Acumulado en rutas largas y extensas: " + acum_largo_extenso + " km");

            if (acum_largo_extenso > acum_corto_medio) {
                System.out.println("Tendencia acumulada: Predominan los trayectos de larga distancia");
            } else {
                System.out.println("Tendencia acumulada: Predominan los trayectos cortos e intermunicipales");
            }

            if (promedio_general <= 125) {
                System.out.println("Clasificacion final: Operacion de transporte local");
            } else if (promedio_general <= 250) {
                System.out.println("Clasificacion final: Operacion de transporte moderada");
            } else if (promedio_general <= 375) {
                System.out.println("Clasificacion final: Operacion de transporte intensiva");
            } else {
                System.out.println("Clasificacion final: Operacion de transporte de largo alcance");
            }

            System.out.println("Desea realizar otro registro? (si/no)");
            respuesta = scanner.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
}