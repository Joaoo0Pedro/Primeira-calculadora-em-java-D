import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();

        try {
            System.out.println("Digite o primeiro numero: ");
            int a = scanner.nextInt();

            System.out.println("Digiteo segundo numero: ");
            int b = scanner.nextInt();

            System.out.println("Digite o operador (+, -, *, /): ");
            char operador = scanner.next().charAt(0); //transforma texto para char

            int resultado = calculadora.calcular(a, b, operador);
            System.out.println("Resultado = " + resultado);
        }
        catch (InputMismatchException erro){
            System.out.println("Erro: digite apenas numeros inteiro.");
        }
        catch (ArithmeticException erro){
            System.out.println("Erro: divisão não pode ser por zero. ");
        }
        catch (OperadorInvalidoException erro){
            System.out.println("Erro: operador invalido. ");
        }
        finally {
            System.out.println("Programa finalizado.");
            scanner.close();
        }
    }
}