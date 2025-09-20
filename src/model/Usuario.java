package model;

public class Usuario {
    private String nome;
    private Endereco endereco;

    public Usuario(String nome, Endereco endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }

    public String getNome() { return nome; }
    public Endereco getEndereco() { return endereco; }

    public void exibirUsuario() {
        System.out.println("Usuário: " + nome);
        System.out.println("Endereço: " + endereco);
    }

    public String avaliarNivelDeRisco(String tipoDesastre, String gravidade) {
        String mensagem = "Evento: " + tipoDesastre + " | Gravidade: " + gravidade.toUpperCase() + "\n";

        switch (gravidade.toLowerCase()) {
            case "alta":
                mensagem += "⚠️ Risco muito alto. Recomendamos que você evacue a área imediatamente.";
                break;
            case "média":
                mensagem += "⚠️ Risco moderado. Tome precauções e evite sair de casa.";
                break;
            default:
                mensagem += "✅ Risco leve. Continue atento às atualizações.";
        }

        return mensagem;
    }
    
    
    
    
    
    
}
