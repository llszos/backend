package com.likelion14.PBL_Spring.member.domain.policy;


public class StaffSubmissionPolicy implements SubmissionPolicy {

    @Override
    public boolean canSubmit() {
        return false;
    }

    @Override
    public boolean isGenerationEligible(int generation, int minGeneration) {
        return generation >= minGeneration;
    }
}
