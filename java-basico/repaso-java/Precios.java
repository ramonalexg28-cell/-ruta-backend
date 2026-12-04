import java.util.Scanner;
public class Precios {
    public static void main(String[] args) {
        double[] precios = {899, 349, 4500, 18999, 1299};
        double mayor = precios[0];
        double menor = precios[0];
        double suma = 0;
        int caros = 0;
        for (int i = 0; i < precios.length; i++) {
            System.out.println("Posición " + i + ": $" + precios[i]);
        }
        for (double p : precios) {
            suma += p;
            if (p > mayor) mayor = p;
            if (p < menor) menor = p;
            if (p > 1000) caros++;
        }
        System.out.println("Mayor: " + mayor + ", menor: " + menor);
        System.out.println("Promedio: " + (suma / precios.length));
        System.out.println("Productos caros: " + caros);
        // Leer del teclado hasta que escriban 0
        Scanner sc = new Scanner(System.in);
        double total = 0;
        while (true) {
            System.out.print("Precio a sumar (0 para terminar): ");
            double precio = sc.nextDouble();
            if (precio == 0) break;
total += precio;
}
System.out.println("Total del carrito: $" + total);
}
}