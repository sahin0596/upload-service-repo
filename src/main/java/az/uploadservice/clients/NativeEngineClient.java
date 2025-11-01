package az.uploadservice.clients;

import org.springframework.stereotype.Component;

import java.nio.file.Path;

@Component
public class NativeEngineClient {
    public String run(Path path) {
        return "{\"syscalls\": 123, \"net_calls\": 5}";
    }
}
