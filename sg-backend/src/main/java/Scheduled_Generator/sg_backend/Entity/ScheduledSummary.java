package Scheduled_Generator.sg_backend.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Entity
public class ScheduledSummary
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int scheduledId;
    private int totalStudyHrs;
    private int breakDuration;
    private String startTime;
    private LocalDateTime endTime;
    private LocalDateTime createdAt;

    public ScheduledSummary() {
    }

    public ScheduledSummary(int totalStudyHrs, int breakDuration, String startTime, LocalDateTime endTime, LocalDateTime createdAt, List<Subjects> subjects, UserDetails userDetails, List<ScheduledItems> scheduledItems) {
        this.totalStudyHrs = totalStudyHrs;
        this.breakDuration = breakDuration;
        this.startTime = startTime;
        this.endTime = endTime;
        this.createdAt = createdAt;
        this.subjects = subjects;
        this.userDetails = userDetails;
        this.scheduledItems = scheduledItems;
    }

    public int getScheduledId() {
        return scheduledId;
    }

    public void setScheduledId(int scheduledId) {
        this.scheduledId = scheduledId;
    }

    public int getTotalStudyHrs() {
        return totalStudyHrs;
    }

    public void setTotalStudyHrs(int totalStudyHrs) {
        this.totalStudyHrs = totalStudyHrs;
    }

    public int getBreakDuration() {
        return breakDuration;
    }

    public void setBreakDuration(int breakDuration) {
        this.breakDuration = breakDuration;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    @OneToMany(mappedBy = "scheduledSummary",cascade = CascadeType.ALL)
    @JsonManagedReference("ScheduledSummary")
    private List<Subjects> subjects;

    public List<Subjects> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subjects> subjects) {
        this.subjects = subjects;
    }

    @ManyToOne
    @JsonBackReference("user")
    @JoinColumn(name = "user_id")
    private UserDetails userDetails;

    public UserDetails getUserDetails() {
        return userDetails;
    }

    public void setUserDetails(UserDetails userDetails) {
        this.userDetails = userDetails;
    }

    @OneToMany(mappedBy = "scheduledSummary",cascade = CascadeType.ALL)
    @JsonManagedReference("list")
    private List<ScheduledItems> scheduledItems;

    public List<ScheduledItems> getScheduledItems() {
        return scheduledItems;
    }

    public void setScheduledItems(List<ScheduledItems> scheduledItems) {
        this.scheduledItems = scheduledItems;
    }
}
