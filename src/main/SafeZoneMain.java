package main;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Alerta;
import model.Calor;
import model.Desastre;
import model.Enchente;
import model.Endereco;
import model.Frio;
import model.Tremor;
import model.Usuario;
import model.VentoForte;

public class SafeZoneMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Alerta> alertas = new ArrayList<>();

    
        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();
        while (nome.trim().isEmpty()) {
            System.out.println("Nome não pode ser vazio.");
            System.out.print("Digite seu nome: ");
            nome = sc.nextLine();
        }

        System.out.println("Cadastro do endereço:");
        System.out.print("Cidade: ");
        String cidade = sc.nextLine();
        while (cidade.trim().isEmpty()) {
            System.out.println("Cidade não pode ser vazia.");
            System.out.print("Cidade: ");
            cidade = sc.nextLine();
        }

        System.out.print("Bairro: ");
        String bairro = sc.nextLine();
        while (bairro.trim().isEmpty()) {
            System.out.println("Bairro não pode ser vazio.");
            System.out.print("Bairro: ");
            bairro = sc.nextLine();
        }

        System.out.print("Rua: ");
        String rua = sc.nextLine();
        while (rua.trim().isEmpty()) {
            System.out.println("Rua não pode ser vazia.");
            System.out.print("Rua: ");
            rua = sc.nextLine();
        }

        Endereco enderecoUsuario = new Endereco(cidade, bairro, rua);
        Usuario usuario = new Usuario(nome, enderecoUsuario);
//Adicionados alertas genéricos.
        LocalDateTime now = LocalDateTime.now();
        alertas.add(new Alerta(new Calor("Alta"), new Endereco(cidade, bairro, "Rua A"), usuario, now));
        alertas.add(new Alerta(new Enchente("Média"), new Endereco(cidade, bairro, "Rua B"), usuario, now));
        alertas.add(new Alerta(new Frio("Leve"), new Endereco(cidade, bairro, "Rua C"), usuario, now));


        System.out.println("\n ALERTAS NA SUA REGIÃO (" + bairro + "):");
        for (Alerta a : alertas) {
            if (a.getBairro().equalsIgnoreCase(bairro)) {
                System.out.println("- " + a.getResumo(usuario));
// Avaliando o nível de risco para cada alerta
                System.out.println(usuario.avaliarNivelDeRisco(a.getDesastre().getTipo(), a.getDesastre().getGravidade()));
                System.out.println("----------------------------------------");
            }
        }

        System.out.println("\nDeseja reportar um novo alerta na sua região? (s/n)");
        String opcao = sc.next();

        if (opcao.equalsIgnoreCase("s")) {
            sc.nextLine(); 
            System.out.print("Tipo de desastre (calor/enchente/frio/vento forte/Tremor): ");
            String tipo = sc.nextLine();
            System.out.print("Gravidade (Baixa/Média/Alta): ");
            String gravidade = sc.nextLine();

            Desastre d = null;
            boolean tipoValido = false;
            while (!tipoValido) {
                switch (tipo.toLowerCase()) {
                    case "calor":
                        d = new Calor(gravidade);
                        tipoValido = true;
                        break;
                    case "enchente":
                        d = new Enchente(gravidade);
                        tipoValido = true;
                        break;
                    case "frio":
                        d = new Frio(gravidade);
                        tipoValido = true;
                        break;
                    case "vento":
                        d = new VentoForte(gravidade);
                        tipoValido = true;
                        break;
                    case "tremor":
                        d = new Tremor(gravidade);
                        tipoValido = true;
                        break;
                    default:
                        System.out.println("Por favor digite um tipo de alerta válido");
                        System.out.print("Tipo de desastre (calor/enchente/frio/vento forte/Tremor): ");
                        tipo = sc.nextLine();
                        break;
                }
            }

            alertas.add(new Alerta(d, enderecoUsuario, usuario, LocalDateTime.now()));
            System.out.println("Alerta adicionado com sucesso!");
        }
        
        System.out.println("\n ALERTAS ATUALIZADOS NA SUA REGIÃO (" + bairro + "):");
        for (Alerta a : alertas) {
            if (a.getBairro().equalsIgnoreCase(bairro)) {
                System.out.println("- " + a.getResumo(usuario));
// Avaliando o nível de risco para cada alerta
                System.out.println(usuario.avaliarNivelDeRisco(a.getDesastre().getTipo(), a.getDesastre().getGravidade()));
                System.out.println("----------------------------------------");
            }
        }

        System.out.println("\nDeseja filtrar os alertas por tipo? (s/n)");
        opcao = sc.next();
        
        if (opcao.equalsIgnoreCase("s")) {
            sc.nextLine();
            System.out.println("\nTipos disponíveis: Calor Extremo, Enchente, Frio Extremo, Vento Forte, Tremor de Terra");
            System.out.print("Digite o tipo de alerta que deseja filtrar: ");
            String tipoFiltro = sc.nextLine();
            
            boolean tipoFiltroValido = false;
            while (!tipoFiltroValido) {
                switch (tipoFiltro.toLowerCase()) {
                    case "calor extremo":
                    case "enchente":
                    case "frio extremo":
                    case "vento forte":
                    case "tremor de terra":
                        tipoFiltroValido = true;
                        break;
                    default:
                        System.out.println("Por favor digite um tipo de alerta válido");
                        System.out.print("Digite o tipo de alerta que deseja filtrar: ");
                        tipoFiltro = sc.nextLine();
                        break;
                }
            }
            
            List<Alerta> alertasFiltrados = Alerta.filtrarAlertasPorTipo(alertas, tipoFiltro);
            
            if (alertasFiltrados.isEmpty()) {
                System.out.println("\nNenhum alerta encontrado do tipo: " + tipoFiltro);
            } else {
                System.out.println("\nALERTAS DO TIPO " + tipoFiltro.toUpperCase() + ":");
                for (Alerta a : alertasFiltrados) {
                    System.out.println("- " + a.getResumo(usuario));
                    System.out.println(usuario.avaliarNivelDeRisco(a.getDesastre().getTipo(), a.getDesastre().getGravidade()));
                    System.out.println("----------------------------------------");
                }
            }
        }

        sc.close();
    }
}
