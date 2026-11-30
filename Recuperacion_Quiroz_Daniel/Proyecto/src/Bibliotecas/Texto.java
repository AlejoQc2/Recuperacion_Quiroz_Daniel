package Bibliotecas;

public class Texto {
    public static String mayusculas(String texto) {
        return texto.toUpperCase();
    }
    public static String minusculas(String texto) {
        return texto.toLowerCase();
    }
    public static int contarCaracteres(String texto) {
        return texto.length(); 
    }
    public static String invertir(String texto) {
        return new StringBuilder(texto).reverse().toString();
    }
    public static String reemplazar(String texto, String a, String b) {
        return texto.replace(a, b);
    }
    public static String primeraMayuscula(String texto) {
        return texto.substring(0, 1).toUpperCase() + texto.substring(1);
    }
}
