
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class Receita {

    public static void main(String[] args) throws IOException {

        Scanner ler = new Scanner(System.in);

        // Nome da receita
        System.out.print("Nome da receita: ");
        String nomeReceita = ler.nextLine();

        // Lista de ingredientes
        ArrayList<String> ingredientes = new ArrayList<>();

        System.out.println("\nDigite os ingredientes:");
        System.out.println("(ENTER vazio para parar)");

        while (true) {

            String ingrediente = ler.nextLine();

            if (ingrediente.isEmpty()) {
                break;
            }

            ingredientes.add(ingrediente);
        }

        // Lista de instruções
        ArrayList<String> instrucoes = new ArrayList<>();

        System.out.println("\nDigite o modo de preparo:");
        System.out.println("(ENTER vazio para parar)");

        while (true) {

            String passo = ler.nextLine();

            if (passo.isEmpty()) {
                break;
            }

            instrucoes.add(passo);
        }

        // Mostrar na tela
        System.out.println("\n===== RECEITA =====");

        System.out.println("\n" + nomeReceita);

        System.out.println("\nIngredientes:");

        for (int i = 0; i < ingredientes.size(); i++) {

            System.out.println(
                    (i + 1) + ". " + ingredientes.get(i)
            );
        }

        System.out.println("\nModo de preparo:");

        for (int i = 0; i < instrucoes.size(); i++) {

            System.out.println(
                    "Passo " + (i + 1) + ": " + instrucoes.get(i)
            );
        }

        // Criar arquivo TXT
        FileWriter arquivo = new FileWriter(nomeReceita + ".txt");

        arquivo.write(nomeReceita + "\n\n");

        arquivo.write("Ingredientes:\n");

        for (int i = 0; i < ingredientes.size(); i++) {

            arquivo.write(
                    (i + 1) + ". " + ingredientes.get(i) + "\n"
            );
        }

        arquivo.write("\nModo de preparo:\n");

        for (int i = 0; i < instrucoes.size(); i++) {

            arquivo.write(
                    "Passo " + (i + 1) + ": " + instrucoes.get(i) + "\n"
            );
        }

        arquivo.close();

        System.out.println("\nArquivo criado com sucesso!");

        ler.close();
    }
}