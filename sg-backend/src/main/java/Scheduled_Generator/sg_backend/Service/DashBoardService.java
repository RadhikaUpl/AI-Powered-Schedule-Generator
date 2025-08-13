package Scheduled_Generator.sg_backend.Service;

import Scheduled_Generator.sg_backend.Entity.ScheduledItems;
import Scheduled_Generator.sg_backend.Entity.ScheduledSummary;
import Scheduled_Generator.sg_backend.Entity.UserDetails;
import Scheduled_Generator.sg_backend.Repo.ScheduledItemsRepo;
import Scheduled_Generator.sg_backend.Repo.ScheduledSummaryRepo;
import Scheduled_Generator.sg_backend.Repo.UserDetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DashBoardService
{
    @Autowired
    ScheduledSummaryRepo scheduledSummaryRepo;
    @Autowired
    UserDetailsRepo userDetailsRepo;
    @Autowired
    ScheduledItemsRepo scheduledItemsRepo;

    DecimalFormat df2=new DecimalFormat("0.00");

    public ResponseEntity<?> findTodaysTask(int userId)
    {
        Optional<UserDetails> byUserId = userDetailsRepo.findById(userId);
        if(byUserId.isEmpty()) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User has not created any task");


        List<ScheduledSummary> listOfTodaysTask = scheduledSummaryRepo.findByUserId(userId);
        if(byUserId.isEmpty()) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User not found...");

        List<ScheduledSummary> list=new ArrayList<>();
        for(ScheduledSummary scheduledSummary:listOfTodaysTask)
        {
            LocalDate createdAt = scheduledSummary.getCreatedAt().toLocalDate();
            System.out.println(createdAt);
            if(LocalDate.now().equals(createdAt))
            {
                list.add(scheduledSummary);
            }

        }
        if(list.isEmpty()) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Task not found for today...");

        return ResponseEntity.ok(list);

    }

    public ResponseEntity<?> findpast7DaysTask(int userId)
    {
        Optional<UserDetails> byUserId = userDetailsRepo.findById(userId);
        if(byUserId.isEmpty()) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User not found");

        List<ScheduledSummary> list = scheduledSummaryRepo.findByUserId(userId);

        if(list.isEmpty()) ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User has not created any task");

        LocalDate today=LocalDate.now();
        LocalDate past7days=today.minusDays(6);

        LocalDateTime todayDateTime=today.atTime(LocalTime.MAX);
        LocalDateTime past7DaysDateTime=past7days.atStartOfDay();

        List<ScheduledSummary> byUserIdAndLocalDateBetween = scheduledSummaryRepo.findByUserIdAndLocalDateBetween(userId, past7DaysDateTime, todayDateTime);
        if(byUserIdAndLocalDateBetween.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tasks not found");

        return ResponseEntity.ok(byUserIdAndLocalDateBetween);


    }


    public ResponseEntity<?> findTotalTaskOfPast7Days(int userId)
    {
        Optional<UserDetails> byUserId = userDetailsRepo.findById(userId);
        if(byUserId.isEmpty()) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User not found");

        List<ScheduledSummary> taskList = scheduledSummaryRepo.findByUserId(userId);
        if(taskList.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("task not found...");
        LocalDate today=LocalDate.now();
        LocalDate past7days=today.minusDays(6);

        LocalDateTime todayDateTime=today.atTime(LocalTime.MAX);
        LocalDateTime past7DaysDateTime=past7days.atStartOfDay();

        return ResponseEntity.ok(scheduledSummaryRepo.findTotalTaskOfPast7Days(userId,past7DaysDateTime,todayDateTime));
    }

    public ResponseEntity<?> findTotalStudyHrsForPast7Days(int userId)
    {
        Optional<UserDetails> byId = userDetailsRepo.findById(userId);
        if(byId.isEmpty()) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User not found");

        List<ScheduledSummary> taskList = scheduledSummaryRepo.findByUserId(userId);
        if(taskList.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("task not found...");
        LocalDate today=LocalDate.now();
        LocalDate past7days=today.minusDays(6);

        LocalDateTime todayDateTime=today.atTime(LocalTime.MAX);
        LocalDateTime past7DaysDateTime=past7days.atStartOfDay();

        return ResponseEntity.ok(scheduledItemsRepo.findTotalStudyHrsForPast7Days(userId,past7DaysDateTime,todayDateTime));
    }

    public ResponseEntity<?> findAvgStudyHrsPerWeek(int userId)
    {
        Optional<UserDetails> byId = userDetailsRepo.findById(userId);
        if(byId.isEmpty()) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User not found");

        List<ScheduledSummary> taskList = scheduledSummaryRepo.findByUserId(userId);
        if(taskList.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("task not found...");
        LocalDate today=LocalDate.now();
        LocalDate past7days=today.minusDays(6);

        LocalDateTime todayDateTime=today.atTime(LocalTime.MAX);
        LocalDateTime past7DaysDateTime=past7days.atStartOfDay();

        Double totalStudyHrsForPast7Days = scheduledItemsRepo.findTotalStudyHrsForPast7Days(userId, past7DaysDateTime, todayDateTime);
        double avg = totalStudyHrsForPast7Days / 7;
        return ResponseEntity.ok(df2.format(avg));

    }

    public ResponseEntity<?> findTotalStudiedDaysPerWeek(int userId)
    {
        Optional<UserDetails> byId = userDetailsRepo.findById(userId);
        if(byId.isEmpty()) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User not found");

        List<ScheduledSummary> taskList = scheduledSummaryRepo.findByUserId(userId);
        if(taskList.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("task not found...");
        LocalDate today=LocalDate.now();
        LocalDate past7days=today.minusDays(6);

        LocalDateTime todayDateTime=today.atTime(LocalTime.MAX);
        LocalDateTime past7DaysDateTime=past7days.atStartOfDay();

        return ResponseEntity.ok(scheduledSummaryRepo.findTotalStudiedDaysPerWeek(userId,past7DaysDateTime,todayDateTime));
    }

    public ResponseEntity<?> getCurrentTask(int userId)
    {
        Optional<UserDetails> byId = userDetailsRepo.findById(userId);
        if(byId.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found");


        ScheduledSummary currentTask = scheduledSummaryRepo.findCurrentTask(userId);

        if(currentTask==null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("no curr task found");

        return ResponseEntity.ok(currentTask);
    }

    public ResponseEntity<?> deleteCurrTask(int userId)
    {
        Optional<UserDetails> byId = userDetailsRepo.findById(userId);
        if(byId.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found");


        ScheduledSummary currentTask = scheduledSummaryRepo.findCurrentTask(userId);
        scheduledSummaryRepo.delete(currentTask);

        return ResponseEntity.ok("deleted");


    }

    // set is_completed true
    public ResponseEntity<?> setTaskCompletedTrue(int itemId)
    {
        scheduledItemsRepo.setIsCompletedTrue(itemId);
        return ResponseEntity.ok("your task is completed");
    }

    // set is_completed false
    public ResponseEntity<?> setTaskCompletedFalse(int itemId)
    {
        scheduledItemsRepo.setIsCompletedFalse(itemId);
        return ResponseEntity.ok("make sure to mark, if your task is completed");
    }

}
