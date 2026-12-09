import java.util.Scanner;
public class L_electrico {
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    Double consumo, suma_medidor, total_consumo, promedio_general = 0.0;
    Double max_consumo, min_consumo = 0.0;
    int cant_medidores, num_medidor, registro, categoria = 0;
    int total_validos, rechazados = 0;
    int cont_bajo, cont_moderado, cont_alto, cont_sobrecarga = 0;
    String respuesta = "";
    do {
        total_consumo = 0.0;
        total_validos = 0;
        rechazados = 0;

        cont_bajo = 0;
        cont_moderado = 0;
        cont_alto = 0;
        cont_sobrecarga = 0;
        max_consumo = 0.0;
        min_consumo = 1001.0;
        System.out.println("==== Bienvenido al programa de consumo electrico ====");
        System.out.println("==  Cuantos medidores desea registrar?  ==");
        cant_medidores = scanner.nextInt();
        while (cant_medidores < 1 || cant_medidores > 10) {
            System.out.println("Error, el valor debe ser entre 1 y 10");
            System.out.println("Ingrese nuevamente...");
            cant_medidores = scanner.nextInt();
        }
        for (int i = 1; i <= cant_medidores; i++) {
            System.out.println("Procesando medidor " + i);
            suma_medidor = 0.0;
            for (registro = 1; registro <= 5; registro++) {
                System.out.println("Registro " + registro + " Ingrese el consumo electrico del medidor en kWh:");
                consumo = scanner.nextDouble();
                while (consumo < 1 || consumo > 1000) {
                    System.out.println("Error, el valor debe ser entre 1 y 1000");
                    System.out.println("Ingrese nuevamente...");
                    consumo = scanner.nextDouble();
                    rechazados = rechazados + 1;
                }
                if (consumo <= 250) {
                    categoria = 1;
                    cont_bajo = cont_bajo + 1;
                } else if (consumo <= 600) {
                    categoria = 2;
                    cont_moderado = cont_moderado + 1;
                } else if (consumo <= 1000) {
                    categoria = 3;
                    cont_alto = cont_alto + 1;
                } else {
                    categoria = 4;
                    cont_sobrecarga = cont_sobrecarga + 1;
                }
                switch (categoria) {
                    case 1:
                        System.out.println("Categoria: Bajo consumo");
                        break;
                    case 2:
                        System.out.println("Categoria: Consumo moderado");
                        break;
                    case 3:
                        System.out.println("Categoria: Alto consumo");
                        break;
                    case 4:
                        System.out.println("¡ALERTA! Riesgo de sobrecarga eléctrica");
                        break;
                }
                if (consumo > max_consumo) {
                    max_consumo = consumo;
                }
                if (consumo < min_consumo) {
                    min_consumo = consumo;
                }
                suma_medidor = suma_medidor + consumo;
                total_consumo = total_consumo + consumo;
                total_validos = total_validos + 1;
            }
            System.out.println("INFORME PARCIAL DEL MEDIDOR " + i);
            System.out.println("El total de consumo del medidor fue: " + suma_medidor + " kWh");
            System.out.println("El consumo promedio del medidor fue: " + (suma_medidor / 5) + " kWh");
            System.out.println("===============================================");  
        }
        promedio_general = total_consumo / total_validos;
        System.out.println("======  INFORME GENERAL DE LOS DATOS  ======");
        System.out.println("El total general de consumo fue: " + total_consumo + " kWh");
        System.out.println("Los registros rechazados fueron: " + rechazados);
        System.out.println("El consumo promedio general fue: " + (total_consumo / total_validos) + " kWh");
        System.out.println("El consumo maximo registrado fue: " + max_consumo + " kWh");
        System.out.println("El consumo minimo registrado fue: " + min_consumo + " kWh");
        System.out.println("Cantidad de registros por categoria:");
        System.out.println("Bajo consumo: " + cont_bajo);
        System.out.println("Consumo moderado: " + cont_moderado);
        System.out.println("Alto consumo: " + cont_alto);
        System.out.println("Sobrecarga: " + cont_sobrecarga);
        if (promedio_general > 250){
            System.out.println("Clasificacion: Eficiencia Energética Optima");
        } else if(promedio_general > 600){
            System.out.println("Clasificacion: Eficiencia Energética estandar");
        } else {
            System.out.println("Clasificacion: Consumo Energético Critico");
        }
        System.out.println("Desea realizar otro registro? (si/no)");
        respuesta = scanner.next();
    } while (respuesta.equalsIgnoreCase("si"));
    }
}
