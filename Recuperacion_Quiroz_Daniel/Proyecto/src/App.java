
import Bibliotecas.Estadistica;
import Bibliotecas.Fechas;
import Bibliotecas.Matematicas;
import Bibliotecas.Texto;

import java.util.Scanner;
import java.time.LocalDate;
import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Estadistica");
            System.out.println("2. Fechas");
            System.out.println("3. Matematicas");
            System.out.println("4. Texto");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    System.out.println("\n--- ESTADISTICA ---");
                    System.out.print("Cantidad de notas: ");
                    int cantidad = sc.nextInt();
                    int[] notas = Estadistica.generarNotas(cantidad);
                    System.out.println("Notas generadas: " + Arrays.toString(notas));
                    System.out.println("Promedio: " + Estadistica.promedio(notas));
                    System.out.println("Maximo: " + Estadistica.maximo(notas));
                    System.out.println("Minimo: " + Estadistica.minimo(notas));
                    System.out.println("Aprobados: " + Estadistica.aprobados(notas));
                    System.out.println("Reprobados: " + Estadistica.reprobados(notas));
                    System.out.println("Notas ordenadas: " + Arrays.toString(Estadistica.ordenar(notas)));
                    System.out.println("Mediana: " + Estadistica.mediana(notas));
                    break;
                case 2:
                    System.out.println("\n--- FECHAS ---");
                    System.out.print("Ingrese fecha de nacimiento (AAAA-MM-DD): ");
                    LocalDate nacimiento = LocalDate.parse(sc.nextLine());
                    System.out.println("Edad: " + Fechas.calcularEdad(nacimiento));
                    System.out.println("Dias vividos: " + Fechas.diasVividos(nacimiento));
                    System.out.println("Dia de la semana: " + Fechas.diaSemana(nacimiento));
                    System.out.println("Fecha formateada: " + Fechas.formatear(nacimiento));
                    System.out.print("Dias que desea sumar: ");
                    int dias = sc.nextInt();
                    System.out.println("Nueva fecha: " + Fechas.sumarDias(nacimiento, dias));
                    System.out.print("Ingrese un anio para comprobar si es bisiesto: ");
                    int anio = sc.nextInt();
                    System.out.println("Es bisiesto: " + Fechas.esBisiesto(anio));
                    System.out.print("Meses que desea sumar: ");
                    int meses = sc.nextInt();
                    System.out.println("Nueva fecha: " + Fechas.sumarMeses(nacimiento, meses));
                    break;
                case 3:
                    System.out.println("\n--- MATEMATICAS ---");
                    System.out.print("Ingrese el primer numero: ");
                    double a = sc.nextDouble();
                    System.out.print("Ingrese el segundo numero: ");
                    double b = sc.nextDouble();
                    System.out.println("Suma: " + Matematicas.sumar(a, b));
                    System.out.println("Resta: " + Matematicas.restar(a, b));
                    System.out.println("Multiplicacion: " + Matematicas.multiplicar(a, b));
                    System.out.println("Division: " + Matematicas.dividir(a, b));
                    System.out.println("Potencia: " + Matematicas.potencia(a, b));
                    System.out.println("Raiz del primer numero: " + Matematicas.raiz(a));
                    System.out.println("Numero mayor: " + Matematicas.mayor(a, b));
                    System.out.println("Primer numero redondeado: " + Matematicas.redondear(a));
                    break;
                case 4:
                    System.out.println("\n--- TEXTO ---");
                    System.out.print("Ingrese un texto: ");
                    String texto = sc.nextLine();
                    System.out.println("Mayusculas: " + Texto.mayusculas(texto));
                    System.out.println("Minusculas: " + Texto.minusculas(texto));
                    System.out.println("Cantidad de caracteres: " + Texto.contarCaracteres(texto));
                    System.out.println("Texto invertido: " + Texto.invertir(texto));
                    System.out.print("Texto que desea reemplazar: ");
                    String buscar = sc.nextLine();
                    System.out.print("Texto nuevo: ");
                    String reemplazo = sc.nextLine();
                    System.out.println("Texto reemplazado: " +
                            Texto.reemplazar(texto, buscar, reemplazo));
                    if (!texto.isEmpty()) {
                        System.out.println("Primera letra mayuscula: " +
                                Texto.primeraMayuscula(texto));
                    }
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }
}