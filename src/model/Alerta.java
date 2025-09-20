package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Alerta {
    private Desastre desastre;
    private Endereco local;
    private Usuario usuario;
    private LocalDateTime dataHora;

    public Alerta(Desastre desastre, Endereco local, Usuario usuario, LocalDateTime dataHora) {
        this.desastre = desastre;
        this.local = local;
        this.usuario = usuario;
        this.dataHora = dataHora;
    }

    //Alerta anônimo
    public Alerta(Desastre desastre, Endereco local, LocalDateTime dataHora) {
        this.desastre = desastre;
        this.local = local;
        this.usuario = null;
        this.dataHora = dataHora;
    }

    public String getResumo() {
        String autor = (usuario != null) ? usuario.getNome() : "Anônimo";
        return desastre.gerarMensagem() + " em " + local + " em " + dataHora.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")) + " — Reportado por: " + autor;
    }

    public String getResumo(Usuario solicitante) {
        if (local.getBairro().equalsIgnoreCase(solicitante.getEndereco().getBairro())) {
            return "ALERTA PRÓXIMO: " + getResumo();
        } else {
            return "ALERTA REGISTRADO: " + getResumo();
        }
    }
    
    public static List<Alerta> filtrarAlertasPorTipo(List<Alerta> alertas, String tipo) {
        List<Alerta> filtrados = new ArrayList<>();

        for (Alerta alerta : alertas) {
            if (alerta.getDesastre().getTipo().equalsIgnoreCase(tipo)) {
                filtrados.add(alerta);
            }
        }

        return filtrados;
    }

    public String getBairro() {
        return local.getBairro();
    }

    public Usuario getUsuario() {
        return usuario;
    }
    
    public LocalDateTime getDataHora() {
        return dataHora;
    }

	public Endereco getLocal() {
		return local;
	}

	public Desastre getDesastre() {
		return desastre;
	}
	
	
    
    
}