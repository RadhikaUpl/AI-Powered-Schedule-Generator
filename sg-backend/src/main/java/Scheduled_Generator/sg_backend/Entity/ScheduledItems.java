package Scheduled_Generator.sg_backend.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class ScheduledItems
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int itemsId;
    private String time;
    private String subject;
    private String duration;
    @Column(nullable = false)
    private boolean isCompleted;

    public ScheduledItems() {
    }

    public ScheduledItems(String time, String subject, String duration, boolean isCompleted, ScheduledSummary scheduledSummary, UserDetails userDetails) {
        this.time = time;
        this.subject = subject;
        this.duration = duration;
        this.isCompleted = isCompleted;
        this.scheduledSummary = scheduledSummary;
        this.userDetails = userDetails;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public int getItemsId() {
        return itemsId;
    }

    public void setItemsId(int itemsId) {
        this.itemsId = itemsId;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    @ManyToOne
    @JsonBackReference("scheduledItems")
    @JoinColumn(name = "user_id")
    private UserDetails userDetails;

    public UserDetails getUserDetails() {
        return userDetails;
    }

    public void setUserDetails(UserDetails userDetails) {
        this.userDetails = userDetails;
    }

    @ManyToOne
    @JsonBackReference("list")
    @JoinColumn(name="scheduled_summary_id")
    private ScheduledSummary scheduledSummary;

    public ScheduledSummary getScheduledSummary() {
        return scheduledSummary;
    }

    public void setScheduledSummary(ScheduledSummary scheduledSummary) {
        this.scheduledSummary = scheduledSummary;
    }
}
