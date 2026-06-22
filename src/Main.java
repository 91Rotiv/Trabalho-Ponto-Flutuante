import java.util.Scanner;

public class Main {

    // Converte a parte inteira para binário
    public static String inteiroParaBinario(int n) {

        if (n == 0) {
            return "0";
        }

        String binario = "";

        while (n > 0) {
            binario = (n % 2) + binario;
            n /= 2;
        }

        return binario;
    }

    // Converte a parte fracionária para binário
    public static String fracaoParaBinario(double fracao, int limite) {

        StringBuilder binario = new StringBuilder();

        while (fracao > 0 && binario.length() < limite) {

            fracao *= 2;

            if (fracao >= 1) {
                binario.append("1");
                fracao -= 1;
            } else {
                binario.append("0");
            }
        }

        return binario.toString();
    }

    // Converte um número decimal para o formato IEEE 754
    public static void converterIEEE754(double numero) {

        String sinal = "0";

        // Verifica o sinal do número
        if (numero < 0) {
            sinal = "1";
            numero = Math.abs(numero);
        }

        // Separa a parte inteira da parte fracionária
        int parteInteira = (int) numero;
        double parteFracionaria = numero - parteInteira;

        // Converte as duas partes para binário
        String binInteiro = inteiroParaBinario(parteInteira);
        String binFracao = fracaoParaBinario(parteFracionaria, 30);

        int expoente;
        String mantissa;

        // Caso o número seja maior ou igual a 1
        if (parteInteira != 0) {

            // Calcula o expoente da forma normalizada
            expoente = binInteiro.length() - 1;

            // Remove o primeiro 1 (bit oculto)
            mantissa = binInteiro.substring(1) + binFracao;

        } else {

            // Localiza o primeiro 1 da parte fracionária
            int primeiroUm = binFracao.indexOf('1');

            // Calcula o expoente negativo
            expoente = -(primeiroUm + 1);

            // Monta a mantissa removendo o primeiro 1
            mantissa = binFracao.substring(primeiroUm + 1);
        }

        // Ajusta a mantissa para exatamente 23 bits
        if (mantissa.length() > 23) {
            mantissa = mantissa.substring(0, 23);
        } else {
            while (mantissa.length() < 23) {
                mantissa += "0";
            }
        }

        int expoenteIEEE = expoente + 127;

        // Converte o expoente para 8 bits
        String expoenteBinario =
                String.format("%8s",
                                Integer.toBinaryString(expoenteIEEE))
                        .replace(' ', '0');

        // Exibe os campos do IEEE 754
        System.out.println("\nNúmero: " + numero);
        System.out.println("Sinal: " + sinal);
        System.out.println("Expoente: " + expoenteBinario);
        System.out.println("Mantissa: " + mantissa);

        // Exibe os 32 bits completos
        System.out.println("IEEE 754:");
        System.out.println(
                sinal +
                        expoenteBinario +
                        mantissa
        );
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Entrada dos números
        System.out.print("Digite o primeiro número: ");
        double a = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        double b = sc.nextDouble();

        // Conversão do primeiro número
        System.out.println("\n=== Número 1 ===");
        converterIEEE754(a);

        // Conversão do segundo número
        System.out.println("\n=== Número 2 ===");
        converterIEEE754(b);

        // Realiza a soma dos números
        double soma = a + b;

        System.out.println("\n=== Resultado da Soma ===");
        System.out.println("Decimal: " + soma);

        // Mostra o IEEE 754 do resultado
        converterIEEE754(soma);

        sc.close();
    }
}