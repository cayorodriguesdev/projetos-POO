import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TV tv = new TV(1);

        // adicionar alguns canais
        tv.adicionarCanal(new Canal(2, "SBT"));
        tv.adicionarCanal(new Canal(4, "Band"));
        tv.adicionarCanal(new Canal(5, "Record"));
        tv.adicionarCanal(new Canal(7, "Globo"));

        boolean sair = false;
        while (!sair) {
            System.out.println("\n--- MENU TV ---");
            System.out.println("1 - Ligar");
            System.out.println("2 - Desligar");
            System.out.println("3 - Aumentar volume");
            System.out.println("4 - Diminuir volume");
            System.out.println("5 - Trocar para próximo canal");
            System.out.println("6 - Trocar para canal anterior");
            System.out.println("7 - Escolher canal por número");
            System.out.println("8 - Listar canais");
            System.out.println("9 - Ver informações da TV");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            int opc = -1;
            try {
                opc = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida");
                continue;
            }

            switch (opc) {
                case 1:
                    tv.ligar();
                    break;
                case 2:
                    tv.desligar();
                    break;
                case 3:
                    tv.aumentarVolume();
                    System.out.println("Volume: " + tv.getVolume());
                    break;
                case 4:
                    tv.diminuirVolume();
                    System.out.println("Volume: " + tv.getVolume());
                    break;
                case 5:
                    tv.proximoCanal();
                    System.out.println("Canal atual: " + tv.getCanalAtual());
                    break;
                case 6:
                    tv.canalAnterior();
                    System.out.println("Canal atual: " + tv.getCanalAtual());
                    break;
                case 7:
                    System.out.print("Digite o número do canal: ");
                    try {
                        int num = Integer.parseInt(sc.nextLine());
                        tv.trocarCanal(num);
                        System.out.println("Canal atual: " + tv.getCanalAtual());
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido");
                    }
                    break;
                case 8:
                    tv.listarCanais();
                    break;
                case 9:
                    if (tv.isLigada()) {
                        System.out.println("TV " + tv.getIdTV());
                        System.out.println("Volume: " + tv.getVolume());
                        System.out.println("Canal atual: " + tv.getCanalAtual());
                    } else {
                        System.out.println("A TV está desligada.");
                    }
                    break;
                case 0:
                    sair = true;
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }

        sc.close();
        System.out.println("Programa finalizado.");
    }
}
