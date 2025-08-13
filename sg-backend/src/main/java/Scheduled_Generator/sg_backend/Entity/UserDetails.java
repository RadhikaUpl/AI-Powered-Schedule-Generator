package Scheduled_Generator.sg_backend.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import org.checkerframework.checker.units.qual.A;

import java.util.List;


@Entity
public class UserDetails
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Nonnull
    private String userName;
    @Nonnull
    private String password;

    public UserDetails() {
    }

    public UserDetails(@Nonnull String userName, @Nonnull String password) {
        this.userName = userName;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Nonnull
    public String getUserName() {
        return userName;
    }

    public void setUserName(@Nonnull String userName) {
        this.userName = userName;
    }

    @Nonnull
    public String getPassword() {
        return password;
    }

    public void setPassword(@Nonnull String password) {
        this.password = password;
    }

    @OneToMany(mappedBy = "userDetails")
    @JsonManagedReference("user")
    private List<ScheduledSummary> scheduledSummary;

    public List<ScheduledSummary> getScheduledSummary() {
        return scheduledSummary;
    }

    public void setScheduledSummary(List<ScheduledSummary> scheduledSummary) {
        this.scheduledSummary = scheduledSummary;
    }

    @OneToMany(mappedBy = "userDetails")
    @JsonManagedReference("scheduledItems")
    private List<ScheduledItems> scheduledItems;

    public List<ScheduledItems> getScheduledItems() {
        return scheduledItems;
    }

    public void setScheduledItems(List<ScheduledItems> scheduledItems) {
        this.scheduledItems = scheduledItems;
    }
}
