import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<PastaItem> menu = PastaMenu.getInstance().getDishes();

        System.out.println("Welcome to OO Pasta!");

        for (int i = 0; i < menu.size(); i++) {
            printItem((i + 1) + ".", menu.get(i));
        }

        try (Scanner input = new Scanner(System.in)) {
            int pastaChoice = readChoice(
                    input, "Choose a pasta (1-" + menu.size() + "): ", 1, menu.size());

            if (pastaChoice == -1) {
                return;
            }

            OrderDraft draft = new OrderDraft(menu.get(pastaChoice - 1));
            printItem("Selected pasta", draft.getItem());

            System.out.println("0. No topping");
            System.out.println("1. Extra cheese - $1.50");
            System.out.println("2. Extra mushrooms - $2.00");
            int topping = readChoice(input, "Choose a topping (0-2): ", 0, 2);

            if (topping == -1) {
                return;
            }

            if (topping != 0) {
                OrderDraft.Memento beforeTopping = draft.save();

                if (topping == 1) {
                    draft.addExtraCheese();
                } else {
                    draft.addExtraMushrooms();
                }

                printItem("Updated pasta", draft.getItem());

                int undo = readChoice(input, "Undo topping? (1 = yes, 0 = no): ", 0, 1);
                if (undo == -1) {
                    return;
                }
                if (undo == 1) {
                    draft.restore(beforeTopping);
                    printItem("Updated pasta", draft.getItem());
                }
            }

            PastaItem finalItem = draft.getItem();
            printItem("Order summary", finalItem);

            int confirmation = readChoice(
                    input, "Place this order? (1 = yes, 0 = no): ", 0, 1);

            if (confirmation == 1) {
                printItem("Order placed", finalItem);
            } else {
                System.out.println("Order cancelled.");
            }
        }
    }

    private static int readChoice(Scanner input, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);

            if (!input.hasNextLine()) {
                return -1;
            }

            try {
                int choice = Integer.parseInt(input.nextLine().trim());
                if (choice >= min && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException exception) {
                // Text and out-of-range numbers get the same message.
            }

            System.out.printf("Please enter a number from %d to %d.%n", min, max);
        }
    }

    private static void printItem(String label, PastaItem item) {
        System.out.printf("%s %s - $%.2f%n",
                label, item.getName(), item.getPriceInCents() / 100.0);
    }
}