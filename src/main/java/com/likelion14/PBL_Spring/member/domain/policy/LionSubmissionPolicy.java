package com.likelion14.PBL_Spring.member.domain.policy;

public class LionSubmissionPolicy implements SubmissionPolicy {

    @Override
    public boolean canSubmit() {
        return true;
    }

    @Override
    public boolean isGenerationEligible(int generation, int minGeneration) {
        return generation >= minGeneration;
    }
}
