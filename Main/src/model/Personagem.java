package model;

public class Personagem {
    private String nome;
    private String modelagem; // "Longo" ou "Curto"
    private String tamanho;   // "P", "M", "G" ou "GG"
    private int quantidade;

    // Construtor
    public Personagem(String nome, String modelagem, String tamanho, int quantidade) {
        this.nome = nome;
        this.modelagem = modelagem;
        this.tamanho = tamanho;
        this.quantidade = quantidade;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getModelagem() {
        return modelagem;
    }

    public void setModelagem(String modelagem) {
        this.modelagem = modelagem;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return nome + " | " + modelagem + " | " + tamanho + " | " + quantidade;
    }
}