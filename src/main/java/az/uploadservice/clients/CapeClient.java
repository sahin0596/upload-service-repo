package az.uploadservice.clients;

import org.springframework.stereotype.Component;

import java.nio.file.Path;

@Component
public class CapeClient {
    public String run(Path path) {
        return "{\"analysis\": \"vba_macro_detected\"}";
    }
}
