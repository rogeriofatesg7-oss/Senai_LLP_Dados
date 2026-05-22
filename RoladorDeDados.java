import java.util.Scanner;

public class RoladorDeDados {

    public static void main(String[] args) {
        String[] faces = {
            "",
            "┌─────────┐\n│         │\n│    ●    │\n│         │\n└─────────┘",
            "┌─────────┐\n│  ●      │\n│         │\n│      ●  │\n└─────────┘",
            "┌─────────┐\n│  ●      │\n│    ●    │\n│      ●  │\n└─────────┘",
            "┌─────────┐\n│  ●   ●  │\n│         │\n│  ●   ●  │\n└─────────┘",
            "┌─────────┐\n│  ●   ●  │\n│    ●    │\n│  ●   ●  │\n└─────────┘",
            "┌─────────┐\n│  ●   ●  │\n│  ●   ●  │\n│  ●   ●  │\n└─────────┘"
        };

        Scanner ler = new Scanner(System.in);

        System.out.print("Quantos dados deseja rolar? (Enter para 1): ");
        String entrada = ler.nextLine();

        int quantidade = 1;
        if (!entrada.isEmpty() && entrada.matches("[0-9]+") && Integer.parseInt(entrada) > 0) {
            quantidade = Integer.parseInt(entrada);
        } else if (!entrada.isEmpty()) {
            System.out.println("Entrada inválida. Usando 1 dado.");
        }

        System.out.println("\nRolando " + quantidade + " dado(s)...\n");

        int total = 0;
        for (int i = 1; i <= quantidade; i++) {
            int resultado = (int) (Math.random() * 6) + 1;
            total += resultado;
            System.out.println("Dado " + i + ":");
            System.out.println(faces[resultado]);
        }

        if (quantidade > 1) {
            System.out.println("Total: " + total);
        }

        scanner.close();
    }
}