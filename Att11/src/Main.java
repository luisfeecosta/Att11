import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
import service.decorator.PacoteMultiTela;
import service.decorator.PacoteFrete;
import service.decorator.PacoteCaixaSurpresa;
import service.decorator.PacoteCartaoPlat;
import service.decorator.PacoteCashBack;
import service.AssinaturaBase;
import service.StreamService;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Set<Integer> selecionados = new LinkedHashSet<>();

        System.out.println("========================================");
        System.out.println("       STREAMFLIX - MONTE SEU PLANO     ");
        System.out.println("========================================");

        while (true) {
            exibirMenu(selecionados);

            System.out.print("Escolha uma opcao: ");
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                break;
            }

            if (entrada.equals("9")) {
                selecionados.clear();
                System.out.println("\n>> Selecao limpa!\n");
                continue;
            }

            try {
                int opcao = Integer.parseInt(entrada);
                if (opcao < 1 || opcao > 5) {
                    System.out.println("\n>> Opção invalida. Digite um numero entre 1 e 5.\n");
                    continue;
                }

                if (selecionados.contains(opcao)) {
                    selecionados.remove(opcao);
                    System.out.println("\n>> Pacote removido!\n");
                } else {
                    selecionados.add(opcao);
                    System.out.println("\n>> Pacote adicionado!\n");
                }

            } catch (NumberFormatException e) {
                System.out.println("\n>> Entrada invalida. Digite apenas numeros.\n");
            }
        }

        // Monta o plano final com Decorator
        StreamService plano = new AssinaturaBase();
        for (int pacote : selecionados) {
            plano = aplicarPacote(plano, pacote);
        }

        // Exibe o resumo final
        System.out.println("\n========================================");
        System.out.println("         RESUMO DA SUA ASSINATURA       ");
        System.out.println("========================================");
        System.out.println(plano.getDescricao());
        System.out.println("----------------------------------------");
        System.out.printf("  TOTAL MENSAL: R$ %.2f%n", plano.getPreco());
        System.out.println("========================================");
        System.out.println("Assinatura confirmada! Bom streaming! ");

        scanner.close();
    }

    private static void exibirMenu(Set<Integer> selecionados) {
        System.out.println("----------------------------------------");
        System.out.println("  [BASE] Assinatura Base (1 dispositivo) ............. R$  9,99  ✔");
        System.out.println("----------------------------------------");
        System.out.println("  PACOTES OPCIONAIS (digite o número para adicionar/remover):");
        System.out.println();
        exibirOpcao(1, "Multi-Tela    (varios dispositivos) ......... R$ 19,99", selecionados);
        exibirOpcao(2, "Frete Grátis  (frete em produtos) ........... R$  9,99", selecionados);
        exibirOpcao(3, "Caixa Surpresa (filmes e series) ............ R$ 29,99", selecionados);
        exibirOpcao(4, "Cartao Platinum (beneficios exclusivos) ..... R$ 49,99", selecionados);
        exibirOpcao(5, "Cash Back      (retorno em compras) ......... R$ 19,99", selecionados);
        System.out.println();
        System.out.println("  [9] Limpar selecao");
        System.out.println("  [0] Confirmar assinatura");
        System.out.println("----------------------------------------");

        if (!selecionados.isEmpty()) {
            double total = 9.99;
            for (int s : selecionados) total += getPreco(s);
            System.out.printf("  Pacotes selecionados: %d  |  Total estimado: R$ %.2f%n",
                    selecionados.size(), total);
        } else {
            System.out.println("  Nenhum pacote adicional selecionado.");
        }
        System.out.println();
    }

    private static void exibirOpcao(int num, String descricao, Set<Integer> selecionados) {
        String marcador = selecionados.contains(num) ? "[✔]" : "[ ]";
        System.out.printf("  %s %d. %s%n", marcador, num, descricao);
    }

    private static StreamService aplicarPacote(StreamService service, int opcao) {
        switch (opcao) {
            case 1: return new PacoteMultiTela(service);
            case 2: return new PacoteFrete(service);
            case 3: return new PacoteCaixaSurpresa(service);
            case 4: return new PacoteCartaoPlat(service);
            case 5: return new PacoteCashBack(service);
            default: return service;
        }
    }

    private static double getPreco(int opcao) {
        switch (opcao) {
            case 1: return 19.99;
            case 2: return 9.99;
            case 3: return 29.99;
            case 4: return 49.99;
            case 5: return 19.99;
            default: return 0;
        }
    }
}