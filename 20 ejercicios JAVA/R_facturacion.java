import java.util.Scanner;
public class R_facturacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double importe, impuesto, total_operacion = 0.0;
        Double suma_factura, impuesto_factura, total_factura = 0.0;
        Double total_importe, total_impuestos, total_facturado_general, promedio_general = 0.0;
        Double max_importe, min_importe = 0.0;
        Double monto_bajo, monto_moderado, monto_alto, monto_elevado = 0.0;
        Double porc_bajo, porc_moderado, porc_alto, porc_elevado = 0.0;
        int cant_facturas, registro, categoria = 0;
        int total_validos, rechazados, total_procesados = 0;
        int cont_bajo, cont_moderado, cont_alto, cont_elevado = 0;
        String respuesta = "";
        do {
            total_importe = 0.0;
            total_impuestos = 0.0;
            total_facturado_general = 0.0;
            total_validos = 0;
            rechazados = 0;
            total_procesados = 0;

            monto_bajo = 0.0;
            monto_moderado = 0.0;
            monto_alto = 0.0;
            monto_elevado = 0.0;

            cont_bajo = 0;
            cont_moderado = 0;
            cont_alto = 0;
            cont_elevado = 0;
            max_importe = 0.0;
            min_importe = 10001.0;

            System.out.println("==== Bienvenido al Sistema de Facturacion ====");
            System.out.println("== Cuantas facturas desea procesar? ==");
            cant_facturas = scanner.nextInt();
            while (cant_facturas < 1) {
                System.out.println("Error, debe ingresar al menos 1 factura");
                System.out.println("Ingrese nuevamente...");
                cant_facturas = scanner.nextInt();
            }

            for (int i = 1; i <= cant_facturas; i++) {
                System.out.println("Procesando factura " + i);
                suma_factura = 0.0;
                impuesto_factura = 0.0;
                total_factura = 0.0;

                for (registro = 1; registro <= 12; registro++) {
                    System.out.println("Operacion " + registro + " - Ingrese el importe en dolares (1 a 10000):");
                    importe = scanner.nextDouble();
                    while (importe < 1 || importe > 10000) {
                        System.out.println("Error, el importe debe estar entre 1 y 10000 dolares");
                        System.out.println("Ingrese nuevamente...");
                        importe = scanner.nextDouble();
                        rechazados = rechazados + 1;
                    }
                    impuesto = importe * 0.15;
                    total_operacion = importe + impuesto;
                    System.out.println("Importe base: $" + importe + " | Impuesto (15%): $" + impuesto + " | Total operacion: $" + total_operacion);
                    if (importe <= 2500) {
                        categoria = 1;
                        cont_bajo = cont_bajo + 1;
                        monto_bajo = monto_bajo + importe;
                    } else if (importe <= 5000) {
                        categoria = 2;
                        cont_moderado = cont_moderado + 1;
                        monto_moderado = monto_moderado + importe;
                    } else if (importe <= 7500) {
                        categoria = 3;
                        cont_alto = cont_alto + 1;
                        monto_alto = monto_alto + importe;
                    } else {
                        categoria = 4;
                        cont_elevado = cont_elevado + 1;
                        monto_elevado = monto_elevado + importe;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Categoria: Facturacion baja");
                            break;
                        case 2:
                            System.out.println("Categoria: Facturacion moderada");
                            break;
                        case 3:
                            System.out.println("Categoria: Facturacion alta");
                            break;
                        case 4:
                            System.out.println("¡ALERTA! Operacion de facturacion elevada");
                            break;
                    }
                    if (importe <= 5000) {
                        if (importe <= 1000) {
                            System.out.println("Situacion: Consumo menor - Emision de comprobante simplificado");
                        } else {
                            System.out.println("Situacion: Operacion comercial estandar");
                        }
                    } else {
                        if (importe >= 8500) {
                            System.out.println("Situacion: Operacion corporativa mayor - Requiere autorizacion fiscal");
                        } else {
                            System.out.println("Situacion: Operacion empresarial de alto monto");
                        }
                    }
                    if (importe > max_importe) {
                        max_importe = importe;
                    }
                    if (importe < min_importe) {
                        min_importe = importe;
                    }

                    suma_factura = suma_factura + importe;
                    impuesto_factura = impuesto_factura + impuesto;
                    total_factura = total_factura + total_operacion;

                    total_importe = total_importe + importe;
                    total_impuestos = total_impuestos + impuesto;
                    total_facturado_general = total_facturado_general + total_operacion;
                    total_validos = total_validos + 1;
                }

                System.out.println("INFORME PARCIAL DE LA FACTURA " + i);
                System.out.println("Subtotal de importes de la factura: $" + suma_factura);
                System.out.println("Total de impuestos de la factura (15%): $" + impuesto_factura);
                System.out.println("Total general de la factura (con impuestos): $" + total_factura);
                System.out.println("Promedio de importe por operacion (12 registros): $" + (suma_factura / 12));
                System.out.println("===============================================");
            }

            total_procesados = total_validos + rechazados;
            promedio_general = total_importe / total_validos;

            porc_bajo = (cont_bajo * 100.0) / total_validos;
            porc_moderado = (cont_moderado * 100.0) / total_validos;
            porc_alto = (cont_alto * 100.0) / total_validos;
            porc_elevado = (cont_elevado * 100.0) / total_validos;

            System.out.println("   INFORME GENERAL DEL SISTEMA DE FACTURACION   ");
            System.out.println("Total de registros procesados: " + total_procesados);
            System.out.println("Subtotal general de importes: $" + total_importe);
            System.out.println("Total general de impuestos calculados (15%): $" + total_impuestos);
            System.out.println("Total general facturado (importes + impuestos): $" + total_facturado_general);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio general de importe: $" + promedio_general);
            System.out.println("Mayor importe registrado: $" + max_importe);
            System.out.println("Menor importe registrado: $" + min_importe);
            System.out.println("  Distribucion de cantidades por categoria  ");
            System.out.println("Facturacion baja $1-$2500: " + cont_bajo + "  (" + porc_bajo + "%) - Monto: $" + monto_bajo);
            System.out.println("Facturacion moderada $2501-$5000: " + cont_moderado + " (" + porc_moderado + "%) - Monto: $" + monto_moderado);
            System.out.println("Facturacion alta $5001-$7500: " + cont_alto + "  (" + porc_alto + "%) - Monto: $" + monto_alto);
            System.out.println("Facturacion elevada $7501-$10000: " + cont_elevado + "  (" + porc_elevado + "%) - Monto: $" + monto_elevado);

            if (promedio_general <= 2500) {
                System.out.println("Clasificacion final: Volumen de facturacion bajo");
            } else if (promedio_general <= 5000) {
                System.out.println("Clasificacion final: Volumen de facturacion moderado");
            } else if (promedio_general <= 7500) {
                System.out.println("Clasificacion final: Volumen de facturacion alto");
            } else {
                System.out.println("Clasificacion final: Volumen de facturacion corporativo elevado");
            }

            System.out.println("Desea realizar otro registro? (si/no)");
            respuesta = scanner.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
}
