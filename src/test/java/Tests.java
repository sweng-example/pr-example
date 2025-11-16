import java.util.*;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

final class ExampleTest {
    @Test
    void namesAreLoaded() {
        var model = new LocalDatabaseModel();
        var names = model.names();
        assertThat(names, hasItems("Sextans Dwarf Spheroidal Galaxy"));
    }

    @Test
    void translatedNamesAreLoaded() {
        var model = new LocalDatabaseModel();
        var names = model.translatedNames("fr");
        assertThat(names, hasEntry(is("Sextans Dwarf Spheroidal Galaxy"), is("Galaxie naine sphéroïdale du Sextant")));
    }

    @Test
    void presenterListTest() {
        var view = new FakeView();
        view.inputs.add("list");
        var pres = new Presenter(new FakeModel(), view);
        assertThat(view.outputs, empty());
        pres.run();
        assertThat(view.outputs, contains("Hi! This app gives you info on star groups.", "- X\n- Y\n- Z"));
    }

    @Test
    void presenterTranslateTest() {
        var view = new FakeView();
        view.inputs.add("translate fr");
        var pres = new Presenter(new FakeModel(), view);
        assertThat(view.outputs.isEmpty(), is(true));
        pres.run();
        assertThat(view.outputs, contains("Hi! This app gives you info on star groups.", "- X: A\n- Y: fr\n- Z: C"));
    }

    private static final class FakeModel implements Model {
        @Override
        public List<String> names() {
            return List.of("X", "Y", "Z");
        }

        @Override
        public Map<String, String> translatedNames(String language) {
            var result = new LinkedHashMap<String, String>();
            result.put("X", "A");
            result.put("Y", language);
            result.put("Z", "C");
            return result;
        }
    }

    private static final class FakeView implements View {
        public List<String> inputs = new ArrayList<>();
        public List<String> outputs = new ArrayList<>();

        @Override
        public void show(String text) {
            outputs.add(text);
        }

        @Override
        public void run(Presenter presenter, String prompt) {
            if (!inputs.isEmpty()) {
                presenter.onInput(inputs.get(0));
                inputs.remove(0);
            }
        }
    }
}
