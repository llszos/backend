package com.likelion14.PBL_Spring.member.domain.policy;

public interface SubmissionPolicy {
    boolean canSubmit();
    boolean isGenerationEligible(int generation, int minGeneration);
}

