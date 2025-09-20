package model;

public class Calor extends Desastre {
    public Calor(String gravidade) {
        super("Calor Extremo", gravidade);
    }

    @Override
    public String gerarMensagem() {
        return super.gerarMensagem() + " — Hidrate-se e evite sair.";
    }
}
