import java.util.Scanner;
public class D_academia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String respuesta = "";
        do{
            Double calificacion, suma_grupo = 0.0;
            Double max_nota = 0.0, min_nota = 101.0;

            int cant_grupos, num_grupo, registros = 0;
            int total_validos= 0, rechazados = 0;
            int cont_deficiente= 0, cont_insuficiente= 0, cont_bueno= 0, cont_muybueno= 0;

            System.out.println(" ==== SISTEMA DE ADMINISTRACION ==== ");
            System.out.print("Ingrese la cantidad de grupos que desea procesar: ");
            cant_grupos = sc.nextInt();
                while(cant_grupos <1 || cant_grupos > 10){
                    System.out.println("la cantidad de grupos debe ser entre 1 y 10");
                    System.out.print("Ingrese nuevamente: ");
                    cant_grupos = sc.nextInt();
                }
            for(int i = 1; i <= cant_grupos; i++){
                System.out.print("Procesando grupo: "+i);
                suma_grupo = 0.0;
                for (int registro = 1; registro <= 5; registro++){
                   System.out.println(" Estudiante "+registro+" - Ingrese su calificacion: ");
                   calificacion = sc.nextDouble();
                   while(calificacion < 1 || calificacion > 100){
                       System.out.println("La calificacion debe ser entre 1 y 100");
                       System.out.print("Ingrese nuevamente: ");
                       calificacion = sc.nextDouble();
                    } 
                    if (calificacion >= 1 && calificacion <= 50){
                    System.out.println("Calificacion Deficiente");
                    cont_deficiente = cont_deficiente + 1;
                    }
                    if(calificacion >= 51 && calificacion <= 69){
                    System.out.println("Calificacion Insuficiente");
                    cont_insuficiente = cont_insuficiente + 1;
                    }
                    if(calificacion >= 70 && calificacion <= 90){
                      System.out.println("Calificacion Buena");
                      cont_bueno = cont_bueno + 1;
                    }
                    if(calificacion >= 91 && calificacion <= 100){
                        System.out.println("Calificacion Muy Buena");
                        cont_muybueno = cont_muybueno + 1;
                    }
                    if (calificacion > max_nota){
                        max_nota = calificacion;
                    }
                    if (calificacion < min_nota){
                        min_nota = calificacion;
                    }
                    suma_grupo = suma_grupo + calificacion;
                    total_validos = total_validos + 1;
                }
                System.out.println("===========================");
                System.out.println("Informe parcial del grupo: "+i);
                System.out.println("Suma de notas: "+suma_grupo);
                System.out.println("Promedio: "+(suma_grupo/5));
                }
                System.out.println(" ===     INFORME GENERAL     === ");
                if(total_validos > 0){
                System.out.println("Total de estudiantes válidos: " + total_validos);
                System.out.println("Total de estudiantes rechazados: " + rechazados);
                System.out.println("Promedio general: " + (suma_grupo / total_validos));
                System.out.println("Nota máxima: " + max_nota);
                System.out.println("Nota mínima: " + min_nota);

                System.out.println("Clasificacion y porcentajes");
                System.out.println("- Deficiente: " + (cont_deficiente * 100) / total_validos+"%");
                System.out.println("- Insuficiente: " + (cont_insuficiente * 100) / total_validos+"%");
                System.out.println("- Buena: " + (cont_bueno * 100) / total_validos+"%");
                System.out.println("- Muy Buena: " + (cont_muybueno * 100) / total_validos+"%");
                }else {
                    System.out.println("No se ingresaron calificaciones válidas.");
                }
                System.out.print("Desea procesar otro grupo? (si/no): ");
                respuesta = sc.next();
            } while (respuesta.equalsIgnoreCase("si"));
    }
}

