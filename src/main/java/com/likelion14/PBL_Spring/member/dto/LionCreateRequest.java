package com.likelion14.PBL_Spring.member.dto;

public class LionCreateRequest {

    public String name;
    public String major;
    public int generation;
    public String part;
    public String studentId;

    public String getName() { return name; }
    public void setName(String name) { this.name = name;}

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major;}

    public int getGeneration() { return generation; }
    public void generation(int generation) { this.generation = generation;}

    public String getPart() { return part; }
    public void setPart(String part) { this.part = part;}

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId;}

}
