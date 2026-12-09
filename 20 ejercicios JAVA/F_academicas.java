import java.util.Scanner;
public class F_academicas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double nota, promedio, total_notas = 0.0;
        int cant_grupos, suma_grupo, num_grupo, estudiante, rechazados, total_validos = 0;
        Double max_nota, min_nota, mejor_promedio, mejor_grupo = 0.0;
        int cont_reprobados, cont_aprobados, cont_sobresaliente, cont_honor = 0;
        String respuesta = "";
        do {
            total_notas = 0.0;
            total_validos = 0;
            rechazados = 0;

            cont_reprobados = 0;
            cont_aprobados = 0;
            cont_sobresaliente = 0;
            cont_honor = 0;

            max_nota = 0.0;
            min_nota = 101.0;
            mejor_promedio = 0.0;
            mejor_grupo = 0.0;

            System.out.println(" === SISTEMA DE CALIFICACIONES === ");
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
                for(estudiante = 1; estudiante <= 8; estudiante++) {
                    System.out.print("Estudiante " + estudiante + " ingrese la calificacion:  ");
                    nota = sc.nextDouble();
                    while (nota < 1 || nota > 100) {
                        System.out.println("La nota debe estar entre 1 y 100");
                        System.out.print("Ingrese nuevamente la nota del estudiante " + estudiante + ": ");
                        nota = sc.nextDouble();
                    }
                    if (nota >= 1 && nota <= 69) {
                        System.out.println("CATEGORIA: REPROBADO");
                        cont_reprobados = cont_reprobados + 1;
                    } else if (nota >= 70 && nota <= 89) {
                        System.out.println("CATEGORIA: APROBADO");
                        cont_aprobados = cont_aprobados + 1;
                    } else if (nota >= 90 && nota <= 99) {
                        System.out.println("CATEGORIA: SOBRESALIENTE");
                        cont_sobresaliente = cont_sobresaliente + 1;
                    } else if (nota == 100) {
                        System.out.println("¡Mención de Honor por puntaje perfecto en el Grupo "+ i + "!");
                        cont_honor = cont_honor + 1;
                    }
                    if(nota>max_nota){
                        max_nota = nota;
                    }
                    if(nota<min_nota){
                        min_nota = nota;
                    }
                    suma_grupo = (int) (suma_grupo + nota);
                    total_notas = total_notas + nota;
                    total_validos = total_validos + 1;

                }
                promedio = (double) (suma_grupo / 8);
                if(promedio>mejor_promedio){
                    mejor_promedio = promedio;
                    mejor_grupo = (double) i;
                }
                System.out.println("   INFORME PARCIAL DEL GRUPO   ");
                System.out.println("Suma de puntos del grupo: " + suma_grupo);
                System.out.println("Promedio del grupo: " + promedio);

            }
            if (total_validos > 0){System.out.println("       INFORME GENERAL     ");
            System.out.println("Cantidad de estudiantes evaluados: " + total_validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Suma de todas las notas: " + total_notas);
            System.out.println(" Promedio general: "+ (total_notas / total_validos));
            System.out.println("Calificación más alta: " + max_nota);
            System.out.println("Calificación más baja: " + min_nota);
            System.out.println("Grupo con mejor promedio: " + mejor_grupo + " con un promedio de: " + mejor_promedio);
            System.out.println("     Clasificacion y porcentajes    ");
            System.out.println("Reprobados: " + cont_reprobados + " (" + (cont_reprobados * 100.0 / total_validos) + "%)");
            System.out.println("Aprobados: " + cont_aprobados + " (" + (cont_aprobados * 100.0 / total_validos) + "%)");
            System.out.println("Sobresalientes: " + cont_sobresaliente + " (" + (cont_sobresaliente * 100.0 / total_validos) + "%)");
            System.out.println("Con honores: " + cont_honor + " (" + (cont_honor * 100.0 / total_validos) + "%)");
        }else{
            System.out.println("No se procesaron estudiantes válidos.");
        }
            System.out.print("Desea evaluar otro conjunto de grupos? (si/no): ");
            respuesta = sc.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
}
