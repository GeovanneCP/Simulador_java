package model;

public class Enchente extends Desastre {
    public Enchente(String gravidade) {
        super("Enchente", gravidade);
    }

    @Override
    public String gerarMensagem() {
        switch (gravidade.toLowerCase()) {
            case "alta":
                return "Enchente severa! Evacue áreas baixas imediatamente!";
            case "média":
                return "Enchente moderada. Evite transitar por ruas alagadas.";
            default:
                return "Possibilidade de alagamento leve. Mantenha-se atento.";
        }
    }
}