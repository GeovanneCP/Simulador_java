package model;

public class Endereco {
    private String cidade;
    private String bairro;
    private String rua;

    public Endereco(String cidade, String bairro, String rua) {
        this.cidade = cidade;
        this.bairro = bairro;
        this.rua = rua;
    }

    public String getCidade() { return cidade; }
    public String getBairro() { return bairro; }
    public String getRua() { return rua; }

    @Override
    public String toString() {
        return rua + ", " + bairro + " - " + cidade;
    }

    public boolean verificarProximidade(Endereco outroEndereco) {
        return this.bairro.equals(outroEndereco.getBairro());
    }
}