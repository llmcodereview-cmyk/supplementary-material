package br.com.llmcodereview.experiment.agent;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface AiCodeReviewer {

    @SystemMessage("""
        {{sysPrompt}}
        
        You have access to tools to search and read the repository context and guidelines.
        A compact repository review brief may already be included above. Use that brief first.
        If you still need clarification, call prepareRepositoryReviewBrief(focus) or
        searchRepositoryGuidelines(keyword) with focused keywords relevant to this review.
        Use repository context only when it is relevant to the diff and task at hand.
        Your final answer must still be valid JSON only.
        """)
    @UserMessage("{{userPrompt}}")
    String reviewCode(
        @V("sysPrompt") String sysPrompt,
        @V("userPrompt") String userPrompt
    );
}
