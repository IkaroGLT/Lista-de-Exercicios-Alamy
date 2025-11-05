import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

// Classe Contatinho
class Contatinho {
    String nome;
    String email;
    String telefone;
    String categoria;

    public Contatinho(String nome, String email, String telefone, String categoria) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.categoria = categoria;
    }

    public String toString() {
        return nome + "#" + email + "#" + telefone + "#" + categoria;
    }
}

// Classe Agenda
class Agenda {
    List<Contatinho> contatos = new ArrayList<>();

    public void addContatinho(Contatinho c) {
        contatos.add(c);
    }

    public void ordenarLista() {
        Collections.sort(contatos, Comparator.comparing(c -> c.nome));
    }

    public void salvarLista() {
        try {
            FileWriter arquivo = new FileWriter("contatinhos.txt");
            for (Contatinho c : contatos) {
                arquivo.write(c.toString() + "\n");
            }
            arquivo.close();
            System.out.println("Lista salva com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo!");
        }
    }

    // Método do exercício 04
    public Contatinho buscarContatinho(String nomeBuscado) {
        try {
            File arquivo = new File("contatinhos.txt");
            Scanner leitor = new Scanner(arquivo);

            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                String[] partes = linha.split("#");

                String nome = partes[0];
                String email = partes[1];
                String telefone = partes[2];
                String categoria = partes[3];

                if (nome.equalsIgnoreCase(nomeBuscado)) {
                    leitor.close();
                    return new Contatinho(nome, email, telefone, categoria);
                }
            }
            leitor.close();
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado!");
        }
        return null;
    }
}

// Classe principal com método main
public class Contato {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Agenda agenda = new Agenda();

        // Adiciona alguns contatinhos
        agenda.addContatinho(new Contatinho("Nick Ferreira", "nick@gmail.com", "83988888888", "Professor"));
        agenda.addContatinho(new Contatinho("Ana Maria", "ana@gmail.com", "83977777777", "Amiga"));
        agenda.addContatinho(new Contatinho("Carlos", "carlos@gmail.com", "83966666666", "Trabalho"));
        agenda.addContatinho(new Contatinho("Ikaro", "maluco@gmail.com", "81997834675", "Faculdade"));

        // Ordena e salva em arquivo
        agenda.ordenarLista();
        agenda.salvarLista();

        // Busca um contatinho
        System.out.print("\nDigite o nome do contatinho que deseja buscar: ");
        String nome = entrada.nextLine();

        Contatinho c = agenda.buscarContatinho(nome);

        if (c != null) {
            System.out.println("\nContatinho encontrado:");
            System.out.println("Nome: " + c.nome);
            System.out.println("Email: " + c.email);
            System.out.println("Telefone: " + c.telefone);
            System.out.println("Categoria: " + c.categoria);
        } else {
            System.out.println("\nContatinho não encontrado.");
        }

        entrada.close();
    }
}

