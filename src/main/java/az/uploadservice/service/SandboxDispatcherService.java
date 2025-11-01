package az.uploadservice.service;

import az.uploadservice.clients.CapeClient;
import az.uploadservice.clients.CuckooClient;
import az.uploadservice.clients.NativeEngineClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.file.Path;

@Service
@RequiredArgsConstructor
@Slf4j
public class SandboxDispatcherService {

    private final CuckooClient cuckoo;
    private final CapeClient cape;
    private final NativeEngineClient nativeEngine;

    public String dispatch(java.nio.file.Path path) {
        log.info("Dispatching file to sandbox engines...");
        String strelkaRes = String.valueOf((path));
        String cuckooRes = cuckoo.run(path);
        String capeRes = cape.run(path);
        String nativeRes = nativeEngine.run(path);
        return String.format("{\"strelka\":%s,\"cuckoo\":%s,\"cape\":%s,\"native\":%s}",
                strelkaRes, cuckooRes, capeRes, nativeRes);
    }
}
