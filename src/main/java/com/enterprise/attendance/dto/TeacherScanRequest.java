package com.enterprise.attendance.dto;

public class TeacherScanRequest {
    private String studentPayload;
    private Long sessionId;

    public String getStudentPayload() { return studentPayload; }
    public void setStudentPayload(String studentPayload) { this.studentPayload = studentPayload; }
    public Long getSessionId() { return sessionId; }
    public void setSessionId(Long sessionId) { this.sessionId = sessionId; }
}