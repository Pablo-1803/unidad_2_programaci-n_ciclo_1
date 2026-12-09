import java.util.Scanner;
public class P_bibloteca {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double libros, suma_lector, total_libros, promedio_general = 0.0;
        Double max_libros, min_libros = 0.0;
        Double acum_bajo_moderado, acum_alto_intensivo = 0.0;
        int cant_lectores, registro, categoria = 0;
        int total_validos, rechazados, total_procesados = 0;
        int cont_bajo, cont_moderado, cont_alto, cont_intensivo = 0;
        String respuesta = "";

        do {
            total_libros = 0.0;
            total_validos = 0;
            rechazados = 0;
            total_procesados = 0;
            acum_bajo_moderado = 0.0;
            acum_alto_intensivo = 0.0;

            cont_bajo = 0;
            cont_moderado = 0;
            cont_alto = 0;
            cont_intensivo = 0;
            max_libros = -1.0;
            min_libros = 31.0;

            System.out.println("==== Bienvenido al Sistema de Gestion de Biblioteca ====");
            System.out.println("== Cuantos lectores desea procesar? ==");
            cant_lectores = scanner.nextInt();
            while (cant_lectores < 1) {
                System.out.println("Error, debe ingresar al menos 1 lector");
                System.out.println("Ingrese nuevamente...");
                cant_lectores = scanner.nextInt();
            }

            for (int i = 1; i <= cant_lectores; i++) {
                System.out.println("Procesando lector " + i);
                suma_lector = 0.0;

                for (registro = 1; registro <= 12; registro++) {
                    System.out.println("Registro " + registro + " - Ingrese la cantidad de libros prestados (0 a 30 libros):");
                    libros = scanner.nextDouble();
                    while (libros < 0 || libros > 30) {
                        System.out.println("Error, la cantidad debe estar entre 0 y 30 libros");
                        System.out.println("Ingrese nuevamente...");
                        libros = scanner.nextDouble();
                        rechazados = rechazados + 1;
                    }
                    if (libros <= 7) {
                        categoria = 1;
                        cont_bajo = cont_bajo + 1;
                    } else if (libros <= 15) {
                        categoria = 2;
                        cont_moderado = cont_moderado + 1;
                    } else if (libros <= 23) {
                        categoria = 3;
                        cont_alto = cont_alto + 1;
                    } else {
                        categoria = 4;
                        cont_intensivo = cont_intensivo + 1;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Categoria: Prestamo bajo");
                            break;
                        case 2:
                            System.out.println("Categoria: Prestamo moderado");
                            break;
                        case 3:
                            System.out.println("Categoria: Prestamo alto");
                            break;
                        case 4:
                            System.out.println("¡ALERTA! Prestamo intensivo cerca del limite");
                            break;
                    }
                    if (libros <= 15) {
                        acum_bajo_moderado = acum_bajo_moderado + libros;
                        if (libros == 0) {
                            System.out.println("Situacion: Periodo sin prestamos registrados");
                        } else {
                            System.out.println("Situacion: Prestamo bibliografico estandar");
                        }
                    } else {
                        acum_alto_intensivo = acum_alto_intensivo + libros;
                        if (libros >= 25) {
                            System.out.println("Situacion: Cercano al cupo maximo - Verificar devoluciones pendientes");
                        } else {
                            System.out.println("Situacion: Lector frecuente con alta demanda");
                        }
                    }
                    if (libros > max_libros) {
                        max_libros = libros;
                    }
                    if (libros < min_libros) {
                        min_libros = libros;
                    }

                    suma_lector = suma_lector + libros;
                    total_libros = total_libros + libros;
                    total_validos = total_validos + 1;
                }

                System.out.println("INFORME PARCIAL DEL LECTOR " + i);
                System.out.println("Total acumulado de libros prestados: " + suma_lector + " libros");
                System.out.println("Promedio de libros por registro (12 registros): " + (suma_lector / 12) + " libros");
                if (suma_lector > 180) {
                    System.out.println("Analisis parcial: Lector con alto volumen acumulado de prestamos");
                } else {
                    System.out.println("Analisis parcial: Lector dentro del rango regular de prestamos");
                }
                System.out.println("===============================================");
            }

            total_procesados = total_validos + rechazados;
            promedio_general = total_libros / total_validos;

            System.out.println("====== INFORME GENERAL DE LA BIBLIOTECA ======");
            System.out.println("Total de registros procesados (validos + rechazados): " + total_procesados);
            System.out.println("Total acumulado de libros prestados: " + total_libros + " libros");
            System.out.println("Cantidad de registros validos: " + total_validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio general de libros prestados: " + promedio_general + " libros");
            System.out.println("Mayor cantidad registrada: " + max_libros + " libros");
            System.out.println("Menor cantidad registrada: " + min_libros + " libros");
            System.out.println("Cantidad de registros por categoria:");
            System.out.println("Prestamo bajo 0-7 libros: " + cont_bajo);
            System.out.println("Prestamo moderado 8-15 libros: " + cont_moderado);
            System.out.println("Prestamo alto 16-23 libros: " + cont_alto);
            System.out.println("Prestamo intensivo 24-30 libros: " + cont_intensivo);
            System.out.println("--- Analisis de resultados acumulados ---");
            System.out.println("Acumulado en prestamos bajos y moderados: " + acum_bajo_moderado + " libros");
            System.out.println("Acumulado en prestamos altos e intensivos: " + acum_alto_intensivo + " libros");

            if (acum_alto_intensivo > acum_bajo_moderado) {
                System.out.println("Tendencia acumulada: Predominan los prestamos de alta demanda");
            } else {
                System.out.println("Tendencia acumulada: Predominan los prestamos regulares");
            }

            if (promedio_general <= 7) {
                System.out.println("Clasificacion final: Circulacion bibliografica baja");
            } else if (promedio_general <= 15) {
                System.out.println("Clasificacion final: Circulacion bibliografica moderada");
            } else if (promedio_general <= 23) {
                System.out.println("Clasificacion final: Circulacion bibliografica alta");
            } else {
                System.out.println("Clasificacion final: Circulacion bibliografica intensiva");
            }

            System.out.println("Desea realizar otro registro? si/no");
            respuesta = scanner.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
}
