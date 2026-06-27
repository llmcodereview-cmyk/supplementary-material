package br.com.llmcodereview.experiment.service;

import br.com.llmcodereview.experiment.config.ExperimentProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@Service
public class RepositoryContextService {

    private static final Logger log = LoggerFactory.getLogger(RepositoryContextService.class);
    private static final String MISSING_CONTEXT = "No repository guidelines available.";

    private final ExperimentProperties properties;

    public RepositoryContextService(ExperimentProperties properties) {
        this.properties = properties;
    }

    public RepositoryContext findContext(String repoFullName) throws IOException {
        String mdFileName = contextFileName(repoFullName);
        Path baseDir = Path.of(properties.getRepoContexts().getDir()).toAbsolutePath().normalize();
        Path mdPath = baseDir.resolve(mdFileName).normalize();

        if (!mdPath.startsWith(baseDir)) {
            throw new IllegalArgumentException("Resolved repo context path escaped base directory: " + mdPath);
        }

        if (Files.exists(mdPath)) {
            String repoContext = normalize(Files.readString(mdPath));
            log.info("Loaded repository context for {}: {} chars", repoFullName, repoContext.length());
            return new RepositoryContext(
                    repoFullName,
                    mdFileName,
                    mdPath.toString(),
                    true,
                    repoContext,
                    repoContext.length(),
                    sha256(repoContext)
            );
        }

        log.warn("Repo context file not found: {}", mdPath);
        return new RepositoryContext(
                repoFullName,
                mdFileName,
                mdPath.toString(),
                false,
                MISSING_CONTEXT,
                MISSING_CONTEXT.length(),
                sha256(MISSING_CONTEXT)
        );
    }

    private String contextFileName(String repoFullName) {
        return repoFullName.replace("/", "_").replaceAll("[^A-Za-z0-9._-]", "_") + ".md";
    }

    private String normalize(String content) {
        String normalized = content == null ? "" : content;
        normalized = normalized.replace("\uFEFF", "");
        normalized = normalized.replace("\r\n", "\n").replace('\r', '\n');
        normalized = normalized.replaceAll("[ \\t]+\\n", "\n");
        normalized = normalized.replaceAll("\\n{3,}", "\n\n");
        return normalized.trim();
    }

    private String sha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(value.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not available", e);
        }
    }
}
