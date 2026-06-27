package br.com.llmcodereview.experiment.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "experiment")
public class ExperimentProperties {

    private final RepoContexts repoContexts = new RepoContexts();

    public RepoContexts getRepoContexts() {
        return repoContexts;
    }

    public static class RepoContexts {
        private String dir = "repo_contexts";

        public String getDir() {
            return dir;
        }

        public void setDir(String dir) {
            this.dir = dir;
        }
    }
}
