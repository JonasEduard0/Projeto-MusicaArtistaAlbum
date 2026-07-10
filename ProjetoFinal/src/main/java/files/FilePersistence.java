package files;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FilePersistence {

    public void salvar(String conteudo, String caminho) throws IOException {
        Path path = Paths.get(caminho);
        Files.write(path, conteudo.getBytes(StandardCharsets.UTF_8));
    }

    public String ler(String caminho) throws IOException {
        Path path = Paths.get(caminho);
        if (!Files.exists(path)) {
            return "";
        }
        byte[] bytes = Files.readAllBytes(path);
        return new String(bytes, StandardCharsets.UTF_8);
    }
}