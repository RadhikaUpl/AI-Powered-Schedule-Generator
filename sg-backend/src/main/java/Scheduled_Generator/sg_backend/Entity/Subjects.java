package Scheduled_Generator.sg_backend.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Subjects
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int subjectId;
    private String subjectName;

    public Subjects() {
    }

    public Subjects(String subjectName, ScheduledSummary scheduledSummary) {
        this.subjectName = subjectName;
        this.scheduledSummary = scheduledSummary;
    }

    public int getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(int subjectId) {
        this.subjectId = subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }


    @ManyToOne
    @JsonBackReference("ScheduledSummary")
    @JoinColumn(name = "ScheduledSummaryId")
    private ScheduledSummary scheduledSummary;


    public ScheduledSummary getScheduledSummary() {
        return scheduledSummary;
    }

    public void setScheduledSummary(ScheduledSummary scheduledSummary) {
        this.scheduledSummary = scheduledSummary;
    }




}
