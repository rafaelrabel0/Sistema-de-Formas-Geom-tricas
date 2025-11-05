import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Forma> minhasFormas = new ArrayList<>();

        minhasFormas.add(new Circulo(10.0));
        minhasFormas.add(new Quadrado(5.0));
        minhasFormas.add(new Triangulo(8.0, 6.0));
        minhasFormas.add(new Quadrado(3.5));
        minhasFormas.add(new Circulo(2.0));

        System.out.println("--- Processando Formas (Polimorfismo) ---");

        for (Forma forma : minhasFormas) {
            forma.desenhar();
            double area = forma.calcularArea();
            System.out.printf("Área calculada: %.2f\n", area);
            System.out.println("----------------------------------------");
        }
    }
}