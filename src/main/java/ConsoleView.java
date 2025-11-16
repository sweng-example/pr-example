import java.util.Scanner;

public final class ConsoleView implements View {
    private final Scanner scanner = new Scanner(System.in);

    public void show(String text) {
        // Prints `text` on the console
        System.out.println(text);
    }

    public void run(Presenter presenter, String prompt) {
        while (true) {
            System.out.print(prompt);
            String command = scanner.nextLine();
            presenter.onInput(command);
        }
    }
}
