import java.util.Locale;
import java.util.Scanner;

public class Ape_8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String entrada, cadX, cadY, car, rumbo = "";
        Double coordX, coordY, modulo, angulo = 0.0;
        int i = 0;
        Boolean coma = true;
        System.out.println("== Conversor de Coordenadas Rectangulares a Geograficas ==");
        System.out.println("El objetivo es transformar coordenadas x, y a un rumbo.");
        System.out.println("");

        entrada = "";
        while (!entrada.equalsIgnoreCase("salir")){
            System.out.print("Ingrese las coordenadas x, y o escriba 'salir' para terminar: ");
            entrada = scanner.nextLine().trim();
            if (!entrada.equalsIgnoreCase("salir")) {
                String limpia = entrada.replace("(", "").replace(")", "").replace(" ", "");
                String[] partes = limpia.split(",");

                if (partes.length == 2) {
                    try {
                        double x = Double.parseDouble(partes[0]);
                        double y = Double.parseDouble(partes[1]);

                        modulo = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
                        rumbo="";

                        if (x == 0 && y == 0) {
                            rumbo = "Origen (sin dirección)";
                        } else if (x == 0 && y > 0) {
                            rumbo = "N";
                        } else if (x == 0 && y < 0) {
                            rumbo = "S";
                        } else if (y == 0 && x > 0) {
                            rumbo = "E";
                        } else if (y == 0 && x < 0) {
                            rumbo = "O";
                        } else {
                            angulo = Math.toDegrees(Math.atan(Math.abs(x) / Math.abs(y)));

                            if (x > 0 && y > 0) {
                                rumbo = String.format(Locale.US, "N %.2f° E", angulo);
                            } else if (x < 0 && y > 0) {
                                rumbo = String.format(Locale.US, "N %.2f° O", angulo);
                            } else if (x < 0 && y < 0) {
                                rumbo = String.format(Locale.US, "S %.2f° O", angulo);
                            } else {
                                rumbo = String.format(Locale.US, "S %.2f° E", angulo);
                            }
                        }

                        System.out.printf(Locale.US, "Coordenada geográfica: (%.2f; %s)%n%n", modulo, rumbo);

                    } catch (NumberFormatException e) {
                        System.out.println("Error: Ingrese números válidos usando punto decimal. Ejemplo: (-3.5, 4.2)\n");
                    }
                } else {
                    System.out.println("Datos inválidos. Use el formato (x, y), por ejemplo: (-3.5, 4.2)\n");
                }
            }
        }

        System.out.println("Programa finalizado.");
        scanner.close();

        }
    }

