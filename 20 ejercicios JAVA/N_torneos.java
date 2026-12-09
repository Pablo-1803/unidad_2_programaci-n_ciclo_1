import java.util.Scanner;
public class N_torneos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double puntuacion, suma_participante, total_puntuacion, promedio_general = 0.0;
        Double max_puntuacion, min_puntuacion = 0.0;
        int cant_participantes, registro, categoria = 0;
        int total_validos, rechazados, total_procesados = 0;
        int op_exitosas_participante, total_op_exitosas = 0;
        int cont_bajo, cont_moderado, cont_alto, cont_sobresaliente = 0;
        String respuesta = "";

        do {
            total_puntuacion = 0.0;
            total_validos = 0;
            rechazados = 0;
            total_procesados = 0;
            total_op_exitosas = 0;

            cont_bajo = 0;
            cont_moderado = 0;
            cont_alto = 0;
            cont_sobresaliente = 0;
            max_puntuacion = -1.0;
            min_puntuacion = 501.0;

            System.out.println("==== Bienvenido al Sistema de Torneos Deportivos ====");
            System.out.println("  Cuantos participantes desea procesar?  ");
            cant_participantes = scanner.nextInt();
            while (cant_participantes < 1) {
                System.out.println("Error, debe ingresar al menos 1 participante");
                System.out.println("Ingrese nuevamente...");
                cant_participantes = scanner.nextInt();
            }

            for (int i = 1; i <= cant_participantes; i++) {
                System.out.println("Procesando participante " + i);
                suma_participante = 0.0;
                op_exitosas_participante = 0;

                for (registro = 1; registro <= 5; registro++) {
                    System.out.println("Registro " + registro + " - Ingrese la puntuacion obtenida de 0 a 500 puntos:");
                    puntuacion = scanner.nextDouble();
                    while (puntuacion < 0 || puntuacion > 500) {
                        System.out.println("Error, la puntuacion debe estar entre 0 y 500 puntos");
                        System.out.println("Ingrese nuevamente...");
                        puntuacion = scanner.nextDouble();
                        rechazados = rechazados + 1;
                    }
                    if (puntuacion <= 125) {
                        categoria = 1;
                        cont_bajo = cont_bajo + 1;
                    } else if (puntuacion <= 250) {
                        categoria = 2;
                        cont_moderado = cont_moderado + 1;
                    } else if (puntuacion <= 375) {
                        categoria = 3;
                        cont_alto = cont_alto + 1;
                    } else {
                        categoria = 4;
                        cont_sobresaliente = cont_sobresaliente + 1;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Categoria: Desempeno inicial");
                            break;
                        case 2:
                            System.out.println("Categoria: Desempeno moderado");
                            break;
                        case 3:
                            System.out.println("Categoria: Desempeno alto");
                            break;
                        case 4:
                            System.out.println("¡DESTACADO! Desempeno sobresaliente");
                            break;
                    }
                    if (puntuacion <= 250) {
                        if (puntuacion <= 125) {
                            System.out.println("Situacion: Fase clasificatoria - Operacion exitosa registrada");
                        } else {
                            System.out.println("Situacion: Ronda intermedia - Operacion exitosa registrada");
                        }
                        op_exitosas_participante = op_exitosas_participante + 1;
                        total_op_exitosas = total_op_exitosas + 1;
                    } else {
                        if (puntuacion >= 420) {
                            System.out.println("Situacion: Clasificacion directa a final - Operacion exitosa registrada");
                        } else {
                            System.out.println("Situacion: Ronda semifinal - Operacion exitosa registrada");
                        }
                        op_exitosas_participante = op_exitosas_participante + 1;
                        total_op_exitosas = total_op_exitosas + 1;
                    }
                    if (puntuacion > max_puntuacion) {
                        max_puntuacion = puntuacion;
                    }
                    if (puntuacion < min_puntuacion) {
                        min_puntuacion = puntuacion;
                    }

                    suma_participante = suma_participante + puntuacion;
                    total_puntuacion = total_puntuacion + puntuacion;
                    total_validos = total_validos + 1;
                }

                System.out.println("INFORME PARCIAL DEL PARTICIPANTE " + i);
                System.out.println("Total de puntos del participante: " + suma_participante + " puntos");
                System.out.println("Promedio de puntuacion del participante: " + (suma_participante / 5) + " puntos");
                System.out.println("Operaciones exitosas del participante: " + op_exitosas_participante);
                System.out.println("===============================================");
            }

            total_procesados = total_validos + rechazados;
            promedio_general = total_puntuacion / total_validos;

            System.out.println("   INFORME GENERAL DEL TORNEO DEPORTIVO   ");
            System.out.println("Total de registros procesados: " + total_procesados);
            System.out.println("Total acumulado de puntuacion: " + total_puntuacion + " puntos");
            System.out.println("Cantidad de registros validos: " + total_validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Total de operaciones exitosas registradas: " + total_op_exitosas);
            System.out.println("Promedio general de puntuacion: " + promedio_general + " puntos");
            System.out.println("Mayor puntuacion registrada: " + max_puntuacion + " puntos");
            System.out.println("Menor puntuacion registrada: " + min_puntuacion + " puntos");
            System.out.println("Cantidad de registros por categoria:");
            System.out.println("Desempeno inicial 0-125: " + cont_bajo);
            System.out.println("Desempeno moderado 126-250: " + cont_moderado);
            System.out.println("Desempeno alto 251-375: " + cont_alto);
            System.out.println("Desempeno sobresaliente 376-500: " + cont_sobresaliente);

            if (promedio_general <= 125) {
                System.out.println("Clasificacion final: Nivel competitivo inicial");
            } else if (promedio_general <= 250) {
                System.out.println("Clasificacion final: Nivel competitivo moderado");
            } else if (promedio_general <= 375) {
                System.out.println("Clasificacion final: Nivel competitivo alto");
            } else {
                System.out.println("Clasificacion final: Torneo de alto rendimiento");
            }

            System.out.println("Desea realizar otro registro? (si/no)");
            respuesta = scanner.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
}
