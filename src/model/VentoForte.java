package model;

public class VentoForte extends Desastre {
    public VentoForte(String gravidade) {
        super("Vento Forte", gravidade);
    }

    @Override
    public String gerarMensagem() {
        switch (gravidade.toLowerCase()) {
            case "alta":
                return "⚠️ Vento muito forte! Evite sair e feche bem janelas e portas.";
            case "média":
                return "Vento moderado. Cuidado com objetos soltos.";
            default:
                return "Vento leve. Nenhum risco grave no momento.";
        }
    }
}
