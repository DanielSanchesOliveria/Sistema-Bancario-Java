import java.util.Scanner;
void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.println("digite seu nome");
    String nome_usu = scanner.nextLine();

    System.out.println("digite seu saldo inicial");
    double saldo_usu = scanner.nextDouble();


    int operacao = -1;

    while (operacao != 0) {
        System.out.println("==================");
        System.out.println("\nBem-vindo!!! " + nome_usu);
        System.out.println("\nSaldo atual: " + saldo_usu);
        System.out.println("==================");
        System.out.println("\nOperações");
        System.out.println("""
                1 - Consultar saldo
                2 - Receber valor
                3 - Transferir valor
                0 - Sair
                """);
        System.out.println("digite a opção desejada:");
        operacao = scanner.nextInt();
        switch (operacao) {
            case 1:
                System.out.println("seu saldo atual é:" + saldo_usu);
                break;

            case 2:
                System.out.println("informe o valor a receber:");
                double valor_info = scanner.nextDouble();
                saldo_usu = saldo_usu + valor_info;
                break;

            case 3:
                System.out.println("informe o valor a ser transferido");
                double valor_transfe = scanner.nextDouble();
                if (valor_transfe <= saldo_usu){
                    saldo_usu = saldo_usu - valor_transfe;
                }
                else {
                    System.out.println("saldo insuficiente");
                }

                break;
            default:
                System.out.println("tente outra opção");
        }
    }
}