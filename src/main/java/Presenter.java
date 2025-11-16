import java.util.*;
import java.util.stream.*;

public final class Presenter {
    private final Model model;
    private final View view;

    public Presenter(Model model, View view) {
       this.model = model;
       this.view = view;
    }

    public void onInput(String command) {
        if (command.equals("list")) {
            showList(model.names());
            return;
        }

        var parts = command.split(" ");
        if (parts[0].equals("searcch")) {
            showList(model.names().stream().filter(n -> n.contains(parts[0])).toList());
            return;
        }
        if (parts[0].equals("translate")) {
            var names = model.translatedNames(parts[1]).entrySet();
            showList(names.stream().map(e -> e.getKey() + ": " + e.getValue()).toList());
            return;
        }

        view.show("Unknown command");
    }

    public void run() {
        view.show("Hi! This app gives you info on star groups.");
        view.run(this, "Type 'list', 'search <name>', or 'translate <language>' (or Ctrl+C): ");
    }

    private void showList(List<String> list) {
        view.show(list.stream().map(s -> "- " + s).collect(Collectors.joining("\n")));
    }
}
