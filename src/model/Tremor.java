package model;

public class Tremor extends Desastre {
    public Tremor(String gravidade) {
        super("Tremor de Terra", gravidade);
    }

    @Override
    public String gerarMensagem() {
        switch (gravidade.toLowerCase()) {
            case "alta":
                return "⚠️ Tremor forte registrado! Afaste-se de janelas e estruturas frágeis.";
            case "média":
                return "🌍 Tremor moderado. Fique atento a réplicas.";
            default:
                return "📉 Tremor leve ou imperceptível.";
        }
    }
}
