public class App {
    public static void main(String[] args) {
        new Presenter(new LocalDatabaseModel(), new ConsoleView()).run();
    }
}
