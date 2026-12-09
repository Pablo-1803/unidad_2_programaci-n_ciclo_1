import java.util.Scanner;
public class S_academia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double nivel, suma_participante, total_puntos, promedio_general = 0.0;
        Double max_nivel, min_nivel = 0.0;
        Double puntos_inicial, puntos_basico, puntos_intermedio, puntos_avanzado = 0.0;
        Double porc_inicial, porc_basico, porc_intermedio, porc_avanzado = 0.0;
        int cant_participantes, registro, categoria = 0;
        int total_validos, rechazados, total_procesados = 0;
        int cont_inicial, cont_basico, cont_intermedio, cont_avanzado = 0;
        String respuesta = "";

        do {
            total_puntos = 0.0;
            total_validos = 0;
            rechazados = 0;
            total_procesados = 0;

            puntos_inicial = 0.0;
            puntos_basico = 0.0;
            puntos_intermedio = 0.0;
            puntos_avanzado = 0.0;

            cont_inicial = 0;
            cont_basico = 0;
            cont_intermedio = 0;
            cont_avanzado = 0;
            max_nivel = 0.0;
            min_nivel = 101.0;

            System.out.println("==== Bienvenido al Sistema de Administracion de la Academia ====");
            System.out.println("== Cuantos participantes desea procesar? ==");
            cant_participantes = scanner.nextInt();
            while (cant_participantes < 1) {
                System.out.println("Error, debe ingresar al menos 1 participante");
                System.out.println("Ingrese nuevamente...");
                cant_participantes = scanner.nextInt();
            }

            for (int i = 1; i <= cant_participantes; i++) {
                System.out.println("Procesando participante " + i);
                suma_participante = 0.0;

                for (registro = 1; registro <= 12; registro++) {
                    System.out.println("Evaluacion " + registro + " - Ingrese el nivel alcanzado en puntos (0 a 100):");
                    nivel = scanner.nextDouble();
                    while (nivel < 0 || nivel > 100) {
                        System.out.println("Error, el nivel alcanzado debe estar entre 0 y 100 puntos");
                        System.out.println("Ingrese nuevamente...");
                        nivel = scanner.nextDouble();
                        rechazados = rechazados + 1;
                    }
                    if (nivel <= 25) {
                        categoria = 1;
                        cont_inicial = cont_inicial + 1;
                        puntos_inicial = puntos_inicial + nivel;
                    } else if (nivel <= 50) {
                        categoria = 2;
                        cont_basico = cont_basico + 1;
                        puntos_basico = puntos_basico + nivel;
                    } else if (nivel <= 75) {
                        categoria = 3;
                        cont_intermedio = cont_intermedio + 1;
                        puntos_intermedio = puntos_intermedio + nivel;
                    } else {
                        categoria = 4;
                        cont_avanzado = cont_avanzado + 1;
                        puntos_avanzado = puntos_avanzado + nivel;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Categoria: Nivel inicial");
                            break;
                        case 2:
                            System.out.println("Categoria: Nivel basico");
                            break;
                        case 3:
                            System.out.println("Categoria: Nivel intermedio");
                            break;
                        case 4:
                            System.out.println("¡EXCELENTE! Nivel avanzado alcanzado");
                            break;
                    }
                    if (nivel <= 50) {
                        if (nivel < 30) {
                            System.out.println("Situacion: Progreso insuficiente - Requiere tutoria de refuerzo");
                        } else {
                            System.out.println("Situacion: Progreso en proceso de nivelacion academica");
                        }
                    } else {
                        if (nivel >= 90) {
                            System.out.println("Situacion: Dominio sobresaliente - Apto para certificacion con honores");
                        } else {
                            System.out.println("Situacion: Progreso de aprendizaje satisfactorio");
                        }
                    }
                    if (nivel > max_nivel) {
                        max_nivel = nivel;
                    }
                    if (nivel < min_nivel) {
                        min_nivel = nivel;
                    }

                    suma_participante = suma_participante + nivel;
                    total_puntos = total_puntos + nivel;
                    total_validos = total_validos + 1;
                }

                System.out.println("INFORME PARCIAL DEL PARTICIPANTE " + i);
                System.out.println("Total de puntos acumulados: " + suma_participante + " puntos");
                System.out.println("Promedio de nivel alcanzado (12 evaluaciones): " + (suma_participante / 12) + " puntos");
                if ((suma_participante / 12) >= 70) {
                    System.out.println("Evaluacion parcial: Progreso de aprendizaje aprobado");
                } else {
                    System.out.println("Evaluacion parcial: Progreso de aprendizaje en desarrollo");
                }
                System.out.println("===============================================");
            }

            total_procesados = total_validos + rechazados;
            promedio_general = total_puntos / total_validos;

            porc_inicial = (cont_inicial * 100.0) / total_validos;
            porc_basico = (cont_basico * 100.0) / total_validos;
            porc_intermedio = (cont_intermedio * 100.0) / total_validos;
            porc_avanzado = (cont_avanzado * 100.0) / total_validos;

            System.out.println("   INFORME GENERAL DE LA ACADEMIA   ");
            System.out.println("Total de registros procesados (validos + rechazados): " + total_procesados);
            System.out.println("Total acumulado de puntos de evaluacion: " + total_puntos + " puntos");
            System.out.println("Cantidad de registros validos: " + total_validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio general de nivel alcanzado: " + promedio_general + " puntos");
            System.out.println("Mayor puntuacion registrada: " + max_nivel + " puntos");
            System.out.println("Menor puntuacion registrada: " + min_nivel + " puntos");
            System.out.println("--- Distribucion de cantidades por categoria ---");
            System.out.println("Nivel inicial 0-25 pts: " + cont_inicial + " (" + porc_inicial + "%) - Total: " + puntos_inicial + " pts");
            System.out.println("Nivel basico 26-50 pts: " + cont_basico + " (" + porc_basico + "%) - Total: " + puntos_basico + " pts");
            System.out.println("Nivel intermedio 51-75 pts: " + cont_intermedio + " (" + porc_intermedio + "%) - Total: " + puntos_intermedio + " pts");
            System.out.println("Nivel avanzado 76-100 pts: " + cont_avanzado + " (" + porc_avanzado + "%) - Total: " + puntos_avanzado + " pts");

            if (promedio_general <= 25) {
                System.out.println("Clasificacion final: Progreso academico inicial");
            } else if (promedio_general <= 50) {
                System.out.println("Clasificacion final: Progreso academico basico");
            } else if (promedio_general <= 75) {
                System.out.println("Clasificacion final: Progreso academico intermedio");
            } else {
                System.out.println("Clasificacion final: Progreso academico avanzado de excelencia");
            }

            System.out.println("Desea realizar otro registro? (si/no)");
            respuesta = scanner.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
}
