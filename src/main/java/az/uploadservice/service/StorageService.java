package az.uploadservice.service;

import az.uploadservice.util.HashUtil;
import az.uploadservice.util.SafePathUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.tika.Tika;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Map;

@Service
@Slf4j
public class StorageService {

    @Value("${storage.root:/tmp/zorbox}")
    private String rootDir;

    private final Tika tika = new Tika();

    public StoredFile storeFile(String jobId, MultipartFile file) throws Exception {
        Path dir = Path.of(rootDir, LocalDate.now().toString(), jobId);
        Files.createDirectories(dir);

        String safeName = SafePathUtil.safeName(file.getOriginalFilename());
        Path path = dir.resolve(safeName);
        file.transferTo(path);

        String mime = tika.detect(path);
        String sha256 = HashUtil.sha256(path);

        log.info("Stored file {} ({})", path, mime);
        return new StoredFile(path, mime, sha256, file.getSize());
    }

    public record StoredFile(Path path, String mime, String sha256, long size) {
        public Map<String, Object> meta() {
            return Map.of("path", path.toString(), "mime", mime, "sha256", sha256, "size", size);
        }
    }
}
