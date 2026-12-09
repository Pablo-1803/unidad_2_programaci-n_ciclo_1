import java.util.Scanner;
public class I_sistemabanco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double saldo = 0.0;
        Double promedio, total_saldos = 0.0;
        int cant_grupos, suma_grupo, num_grupo, cliente, rechazados, total_validos = 0;
        Double max_saldo, min_saldo, mejor_promedio, mejor_grupo = 0.0;
        int cont_bajo, cont_medio, cont_alto, cont_sin_fondos, cont_vip_elite = 0;
        String respuesta = "";
        do {
            total_saldos = 0.0;
            total_validos = 0;
            rechazados = 0;

            cont_bajo = 0;
            cont_medio = 0;
            cont_alto = 0;
            cont_sin_fondos = 0;
            cont_vip_elite = 0;

            max_saldo = 0.0;
            min_saldo = 1001.0;
            mejor_promedio = 0.0;
            mejor_grupo = 0.0;

            System.out.println(" === Administración de inventario === ");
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
                for(cliente = 1; cliente <= 8; cliente++) {
                    System.out.print("Cliente " + cliente + " ingrese el saldo de $1 - $10000:  ");
                    saldo = sc.nextDouble();
                    while (saldo < 0 || saldo > 10000) {
                        System.out.println("El saldo debe estar entre 1 y 10000");
                        System.out.print("Ingrese nuevamente el saldo del cliente " + cliente + ": ");
                        saldo = sc.nextDouble();
                        rechazados = rechazados + 1;
                    }
                    if (saldo >= 1 && saldo <= 2000) {
                        System.out.println("CATEGORIA: SALDO BAJO");
                        cont_bajo = cont_bajo + 1;
                    } else if (saldo >= 2001 && saldo <= 6000) {
                        System.out.println("CATEGORIA: SALDO MEDIO");
                        cont_medio = cont_medio + 1;
                    } else if (saldo >= 6001 && saldo <= 8000) {
                        System.out.println("CATEGORIA: SALDO ALTO VIP");
                        cont_alto = cont_alto + 1;
                    } 
                    if (saldo >= 8001 && saldo <= 10000) {
                        System.out.println("¡Cliente Preferencial Élite identificado en el Grupo: "+i+"!");
                        cont_vip_elite = cont_vip_elite + 1;
                    }
                    if(saldo>max_saldo){
                        max_saldo = saldo;
                    }
                    if(saldo<min_saldo){
                        min_saldo = saldo;
                    }
                    suma_grupo = (int) (suma_grupo + saldo);
                    total_saldos = total_saldos + saldo;
                    total_validos = total_validos + 1;

                }
                promedio = (double) (suma_grupo / 8);
                if(promedio>mejor_promedio){
                    mejor_promedio = promedio;
                    mejor_grupo = (double) i;
                }
                System.out.println("   INFORME PARCIAL DEL GRUPO   ");
                System.out.println("Suma de saldo del grupo: $" + suma_grupo);
                System.out.println("Promedio de saldo del grupo: $" + promedio);

            }
            if (total_validos > 0){
            System.out.println("       INFORME GENERAL     ");
            System.out.println("Cantidad de saldo evaluado: " + total_validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Suma de todas las ventas: $" + total_saldos);
            System.out.println("Promedio general: $"+ (total_saldos / total_validos));
            System.out.println("Saldo más alto: $" + max_saldo);
            System.out.println("Saldo más bajo: $" + min_saldo);
            System.out.println("Grupo con mejor promedio: " + mejor_grupo + " con un promedio de: $" + mejor_promedio);
            System.out.println("     Clasificacion y porcentajes    ");
            System.out.println("Saldo Bajo: " + cont_bajo + " (" + (cont_bajo * 100.0 / total_validos) + "%)");
            System.out.println("Saldo Medio: " + cont_medio + " (" + (cont_medio * 100.0 / total_validos) + "%)");
            System.out.println("Saldo Alto: " + cont_alto + " (" + (cont_alto    * 100.0 / total_validos) + "%)");
            System.out.println("Cliente Preferencial Élite: " + cont_vip_elite);
        }else{
            System.out.println("No se procesaron vendedores válidos.");
        }
            System.out.print("Desea evaluar otro conjunto de grupos? (si/no): ");
            respuesta = sc.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
}
