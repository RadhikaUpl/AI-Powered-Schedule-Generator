package Scheduled_Generator.sg_backend.DTO;

import java.util.Map;

public class GenerateScheduled
{
    private Map<String,String> subjectsWithPriority;
    private int totalStudyHrsPerDay;
    private int breakDuration;
    private int sessionLength;
    private String preferredStartTime;

    public GenerateScheduled() {
    }

    public GenerateScheduled(Map<String, String> subjectsWithPriority, int totalStudyHrsPerDay, int breakDuration, int sessionLength, String preferredStartTime) {
        this.subjectsWithPriority = subjectsWithPriority;
        this.totalStudyHrsPerDay = totalStudyHrsPerDay;
        this.breakDuration = breakDuration;
        this.sessionLength = sessionLength;
        this.preferredStartTime = preferredStartTime;
    }

    public Map<String, String> getSubjectsWithPriority() {
        return subjectsWithPriority;
    }

    public void setSubjectsWithPriority(Map<String, String> subjectsWithPriority) {
        this.subjectsWithPriority = subjectsWithPriority;
    }

    public int getTotalStudyHrsPerDay() {
        return totalStudyHrsPerDay;
    }

    public void setTotalStudyHrsPerDay(int totalStudyHrsPerDay) {
        this.totalStudyHrsPerDay = totalStudyHrsPerDay;
    }

    public int getBreakDuration() {
        return breakDuration;
    }

    public void setBreakDuration(int breakDuration) {
        this.breakDuration = breakDuration;
    }

    public int getSessionLength() {
        return sessionLength;
    }

    public void setSessionLength(int sessionLength) {
        this.sessionLength = sessionLength;
    }

    public String getPreferredStartTime() {
        return preferredStartTime;
    }

    public void setPreferredStartTime(String preferredStartTime) {
        this.preferredStartTime = preferredStartTime;
    }
}
