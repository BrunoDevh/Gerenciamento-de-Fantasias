package service;

import model.Personagem;
import repository.PersonagemRepository;
import java.util.List;
import java.util.Scanner;

public class PersonagemService {
    private final PersonagemRepository repository;
    private final Scanner scan;

    public PersonagemService() {
        this.repository = new PersonagemRepository();
        this.scan = new Scanner(System.in);
    }

    // Adiciona um novo personagem
    public void adicionarPersonagem(List<Personagem> listaPersonagens) {
        System.out.print("Nome do Personagem: ");
        String nome = scan.nextLine();

        String modelagem = validarModelagem();
        String tamanho = validarTamanho();
        int quantidade = validarQuantidade();

        listaPersonagens.add(new Personagem(nome, modelagem, tamanho, quantidade));
        repository.salvarPersonagens(listaPersonagens);
        System.out.println("✅ Personagem adicionado com sucesso!");
    }

    // Remove um personagem
    public void removerPersonagem(List<Personagem> listaPersonagens) {
        if (listaPersonagens.isEmpty()) {
            System.out.println("❌ Nenhum personagem cadastrado.");
            return;
        }

        System.out.print("Digite o nome (ou parte) do personagem a remover: ");
        String nomeBusca = scan.nextLine().trim().toLowerCase();

        List<Personagem> encontrados = listaPersonagens.stream()
                .filter(p -> p.getNome().toLowerCase().contains(nomeBusca))
                .toList();

        if (encontrados.isEmpty()) {
            System.out.println("❌ Nenhum personagem encontrado.");
            return;
        }

        System.out.println("🔍 Personagens encontrados:");
        for (int i = 0; i < encontrados.size(); i++) {
            System.out.println((i + 1) + ". " + encontrados.get(i));
        }

        System.out.print("Escolha o número do personagem a remover: ");
        int escolha = scan.nextInt();
        scan.nextLine(); // Limpar buffer

        if (escolha < 1 || escolha > encontrados.size()) {
            System.out.println("❌ Escolha inválida.");
            return;
        }

        Personagem personagem = encontrados.get(escolha - 1);
        System.out.print("Tem certeza que deseja remover " + personagem.getNome() + "? (S/N): ");
        String confirmacao = scan.nextLine().trim().toUpperCase();

        if (confirmacao.equals("S")) {
            listaPersonagens.remove(personagem);
            repository.salvarPersonagens(listaPersonagens);
            System.out.println("✅ Personagem removido com sucesso!");
        } else {
            System.out.println("❌ Operação cancelada.");
        }
    }

    // Adiciona quantidade a um personagem
    public void adicionarQuantidade(List<Personagem> listaPersonagens) {
        if (listaPersonagens.isEmpty()) {
            System.out.println("❌ Nenhum personagem cadastrado.");
            return;
        }

        System.out.print("Digite o nome (ou parte) do personagem: ");
        String nomeBusca = scan.nextLine().trim().toLowerCase();

        List<Personagem> encontrados = listaPersonagens.stream()
                .filter(p -> p.getNome().toLowerCase().contains(nomeBusca))
                .toList();

        if (encontrados.isEmpty()) {
            System.out.println("❌ Nenhum personagem encontrado.");
            return;
        }

        System.out.println("🔍 Personagens encontrados:");
        for (int i = 0; i < encontrados.size(); i++) {
            System.out.println((i + 1) + ". " + encontrados.get(i));
        }

        System.out.print("Escolha o número do personagem: ");
        int escolha = scan.nextInt();
        scan.nextLine(); // Limpar buffer

        if (escolha < 1 || escolha > encontrados.size()) {
            System.out.println("❌ Escolha inválida.");
            return;
        }

        Personagem personagem = encontrados.get(escolha - 1);
        System.out.print("Quantidade a adicionar: ");
        int quantidade = validarQuantidade();
        personagem.setQuantidade(personagem.getQuantidade() + quantidade);
        repository.salvarPersonagens(listaPersonagens);
        System.out.println("✅ Quantidade atualizada para: " + personagem.getQuantidade());
    }

    // Remove quantidade de um personagem
    public void removerQuantidade(List<Personagem> listaPersonagens) {
        if (listaPersonagens.isEmpty()) {
            System.out.println("❌ Nenhum personagem cadastrado.");
            return;
        }

        System.out.print("Digite o nome (ou parte) do personagem: ");
        String nomeBusca = scan.nextLine().trim().toLowerCase();

        List<Personagem> encontrados = listaPersonagens.stream()
                .filter(p -> p.getNome().toLowerCase().contains(nomeBusca))
                .toList();

        if (encontrados.isEmpty()) {
            System.out.println("❌ Nenhum personagem encontrado.");
            return;
        }

        System.out.println("🔍 Personagens encontrados:");
        for (int i = 0; i < encontrados.size(); i++) {
            System.out.println((i + 1) + ". " + encontrados.get(i));
        }

        System.out.print("Escolha o número do personagem: ");
        int escolha = scan.nextInt();
        scan.nextLine(); // Limpar buffer

        if (escolha < 1 || escolha > encontrados.size()) {
            System.out.println("❌ Escolha inválida.");
            return;
        }

        Personagem personagem = encontrados.get(escolha - 1);
        System.out.print("Quantidade a remover: ");
        int quantidade = validarQuantidade();

        if (quantidade > personagem.getQuantidade()) {
            System.out.println("❌ Quantidade insuficiente!");
            return;
        }

        personagem.setQuantidade(personagem.getQuantidade() - quantidade);
        repository.salvarPersonagens(listaPersonagens);
        System.out.println("✅ Quantidade atualizada para: " + personagem.getQuantidade());
    }

    // Métodos auxiliares de validação
    private String validarModelagem() {
        while (true) {
            System.out.print("Modelagem (Longo/Curto): ");
            String modelagem = scan.nextLine().trim();
            if (modelagem.equalsIgnoreCase("Longo") || modelagem.equalsIgnoreCase("Curto")) {
                return modelagem;
            }
            System.out.println("❌ Inválido! Digite 'Longo' ou 'Curto'.");
        }
    }

    private String validarTamanho() {
        while (true) {
            System.out.print("Tamanho (P/M/G/GG): ");
            String tamanho = scan.nextLine().trim().toUpperCase();
            if (tamanho.equals("P") || tamanho.equals("M") || tamanho.equals("G") || tamanho.equals("GG")) {
                return tamanho;
            }
            System.out.println("❌ Inválido! Digite 'P', 'M', 'G' ou 'GG'.");
        }
    }

    private int validarQuantidade() {
        while (true) {
            System.out.print("Quantidade (número positivo): ");
            try {
                int quantidade = Integer.parseInt(scan.nextLine().trim());
                if (quantidade > 0) {
                    return quantidade;
                }
                System.out.println("❌ A quantidade deve ser maior que zero.");
            } catch (NumberFormatException e) {
                System.out.println("❌ Digite um número válido.");
            }
        }
    }
}