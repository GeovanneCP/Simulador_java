package model;

public class Desastre {
    protected String tipo;
    protected String gravidade;

    public Desastre(String tipo, String gravidade) {
        this.tipo = tipo;
        this.gravidade = gravidade;
    }

    public String gerarMensagem() {
        return tipo + " (" + gravidade + ")";
    }

	public String getTipo() {
		return tipo;
	}

	public String getGravidade() {
		return gravidade;
	}
    
	
    
    
    
    
    
}
