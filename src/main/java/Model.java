import java.util.*;

public interface Model {
    List<String> names();
    Map<String, String> translatedNames(String language);
}
