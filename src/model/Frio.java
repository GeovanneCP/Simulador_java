package model;

public class Frio extends Desastre {
    public Frio(String gravidade) {
        super("Frio Extremo", gravidade);
    }

    @Override
    public String gerarMensagem() {
        switch (gravidade.toLowerCase()) {
            case "alta":
                return "⚠️ Frio intenso! Procure abrigo e use agasalhos pesados.";
            case "média":
                return "🧥 Frio moderado. Vista-se bem.";
            default:
                return "🙂 Frio leve. Nenhum risco relevante.";
        }
    }
}