package br.com.llmcodereview.experiment.agent;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface AiMergeDecisionVerifier {

    @SystemMessage("""
        {{sysPrompt}}

        You are a skeptical but calibrated merge verifier for Task 1.
        Review a previous positive merge decision and determine whether there is strong evidence
        of a blocker that should prevent merge approval.

        Use the repository review brief first. If necessary, call prepareRepositoryReviewBrief(focus)
        or searchRepositoryGuidelines(keyword) for clarification.

        Be careful not to reject the change unless there is concrete evidence of a blocker.
        Return valid JSON only in this schema:
        {
          "is_merged": true or false,
          "has_blocker": true or false,
          "blocker_confidence": "low" or "medium" or "high",
          "reason": "short explanation"
        }
        """)
    @UserMessage("""
        Original review prompt:
        {{userPrompt}}

        Previous positive decision:
        {{initialDecision}}

        Re-check this decision. Only overturn it if the blocker evidence is strong.
        """)
    String verifyPositiveDecision(
            @V("sysPrompt") String sysPrompt,
            @V("userPrompt") String userPrompt,
            @V("initialDecision") String initialDecision
    );
}
