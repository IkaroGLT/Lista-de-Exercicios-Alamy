import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Tabuada {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Digite um número: ");
        int num = entrada.nextInt();
        
        String nomeArquivo = "tabuada_" + num + ".txt";
        
        try {
            FileWriter arquivo = new FileWriter(nomeArquivo);
            
            for (int i = 1; i <= 10; i++) {
                int resultado = num * i;
                arquivo.write(num + " x " + i + " = " + resultado + "\n");
            }
            
            arquivo.close();
            System.out.println("Arquivo '" + nomeArquivo + "' criado com sucesso!");
            
        } catch (IOException e) {
            System.out.println("Erro ao criar o arquivo!");
        }
        
        entrada.close();
    }
    

public class Tabuada2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Digite o número da tabuada que deseja ler: ");
        int num = entrada.nextInt();
        
        String nomeArquivo = "tabuada_" + num + ".txt";
        File arquivo = new File(nomeArquivo);
        
        if (arquivo.exists()) {
            try {
                Scanner leitor = new Scanner(arquivo);
                System.out.println("\nConteúdo do arquivo " + nomeArquivo + ":");
                
                while (leitor.hasNextLine()) {
                    System.out.println(leitor.nextLine());
                }
                
                leitor.close();
            } catch (FileNotFoundException e) {
                System.out.println("Erro ao abrir o arquivo!");
            }
        } else {
            System.out.println("O arquivo " + nomeArquivo + " não existe.");
        }
        
        entrada.close();
    }
}
}
