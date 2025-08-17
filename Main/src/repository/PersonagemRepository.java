package repository;

import model.Personagem;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PersonagemRepository {
    private final String arquivo = "personagens.txt";

    // Carrega personagens do arquivo
    public List<Personagem> carregarPersonagens() {
        List<Personagem> listaPersonagens = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(" \\| ");
                if (dados.length == 4) {
                    String nome = dados[0];
                    String modelagem = dados[1];
                    String tamanho = dados[2];
                    int quantidade = Integer.parseInt(dados[3]);
                    listaPersonagens.add(new Personagem(nome, modelagem, tamanho, quantidade));
                }
            }
        } catch (IOException e) {
            System.out.println("Nenhum arquivo encontrado. Começando com uma lista vazia.");
        }
        return listaPersonagens;
    }

    // Salva personagens no arquivo
    public void salvarPersonagens(List<Personagem> listaPersonagens) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo))) {
            for (Personagem p : listaPersonagens) {
                bw.write(p.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar os dados.");
        }
    }
}