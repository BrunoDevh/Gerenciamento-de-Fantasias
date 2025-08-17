import model.Personagem;
import repository.PersonagemRepository;
import service.PersonagemService;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PersonagemRepository repository = new PersonagemRepository();
        PersonagemService service = new PersonagemService();
        Scanner scan = new Scanner(System.in);
        List<Personagem> listaPersonagens = repository.carregarPersonagens();

        boolean executando = true;
        while (executando) {
            System.out.println("\n=== � MENU ===");
            System.out.println("1. ➕ Adicionar personagem");
            System.out.println("2. ➖ Remover personagem");
            System.out.println("3. 🔼 Adicionar quantidade");
            System.out.println("4. 🔽 Remover quantidade");
            System.out.println("5. 📋 Listar personagens");
            System.out.println("6. ❌ Sair");
            System.out.print("Escolha uma opção (1-6): ");

            try {
                int opcao = Integer.parseInt(scan.nextLine());
                switch (opcao) {
                    case 1:
                        service.adicionarPersonagem(listaPersonagens);
                        break;
                    case 2:
                        service.removerPersonagem(listaPersonagens);
                        break;
                    case 3:
                        service.adicionarQuantidade(listaPersonagens);
                        break;
                    case 4:
                        service.removerQuantidade(listaPersonagens);
                        break;
                    case 5:
                        exibirPersonagens(listaPersonagens);
                        break;
                    case 6:
                        executando = false;
                        System.out.println("👋 Saindo...");
                        break;
                    default:
                        System.out.println("❌ Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Digite um número válido!");
            }
        }
    }

    private static void exibirPersonagens(List<Personagem> listaPersonagens) {
        if (listaPersonagens.isEmpty()) {
            System.out.println("📭 Nenhum personagem cadastrado.");
            return;
        }
        System.out.println("\n=== 📋 PERSONAGENS ===");
        for (Personagem p : listaPersonagens) {
            System.out.println(p);
        }
        System.out.println("========================");
    }
}