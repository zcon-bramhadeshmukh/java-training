import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.stream.Collectors;

public class LoadEnv {
    public static Map<String, String> getKeys() throws IOException {
        return Files.lines(Path.of("jdbc/.env"))
                .map(String::trim)
                .filter(line -> !line.startsWith("#") && line.contains("="))
                .map(line -> line.split("=", 2))
                .collect(Collectors.toMap(p -> p[0].trim(), p -> p[1].trim()));
    }

}
