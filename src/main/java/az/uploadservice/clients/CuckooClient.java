package az.uploadservice.clients;

import org.springframework.stereotype.Component;

import java.nio.file.Path;

@Component
public class CuckooClient {
    public String run(Path path) {
        return "{\"behavior\": \"spawn_process\", \"status\": \"ok\"}";
    }
}
