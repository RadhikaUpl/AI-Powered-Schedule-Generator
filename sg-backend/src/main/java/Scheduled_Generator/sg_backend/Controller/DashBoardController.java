package Scheduled_Generator.sg_backend.Controller;
import Scheduled_Generator.sg_backend.Service.DashBoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@CrossOrigin("*")
@RestController
@RequestMapping("/dashboard")
public class DashBoardController
{
    @Autowired
    DashBoardService dashBoardService;

    @GetMapping("/today'sTask")
    public ResponseEntity<?> findTodaysTask(@RequestParam int userId)
    {
        return dashBoardService.findTodaysTask(userId);
    }

    @GetMapping("/past7DaysTask")
    public ResponseEntity<?> findPast7DaysTask(@RequestParam int userId)
    {
        return dashBoardService.findpast7DaysTask(userId);
    }

    @GetMapping("/TotalTaskscount")
    public ResponseEntity<?> findTotalTaskOfPast7Days(@RequestParam int userId)
    {
        return dashBoardService.findTotalTaskOfPast7Days(userId);
    }

    @GetMapping("/studyHours")
    public ResponseEntity<?> findTotalStudyHrsForPast7Days(@RequestParam int userId)
    {
        return dashBoardService.findTotalStudyHrsForPast7Days(userId);
    }

    @GetMapping("/avgStudyTime")
    public ResponseEntity<?> findAvgStudyHrsPerWeek(@RequestParam int userId)
    {
        return dashBoardService.findAvgStudyHrsPerWeek(userId);
    }

    @GetMapping("/totalStudiesDaysPerWeek")
    public ResponseEntity<?> findTotalStudiedDaysPerWeek(@RequestParam int userId)
    {
        return dashBoardService.findTotalStudiedDaysPerWeek(userId);
    }

    //get current task
    @GetMapping("/currTask")
    public ResponseEntity<?> getCurrentTask(@RequestParam int userId)
    {
        return dashBoardService.getCurrentTask(userId);
    }

    //delete curr task
    @GetMapping("/delete")
    public ResponseEntity<?> deleteCurrTask(@RequestParam int userId)
    {
        return dashBoardService.deleteCurrTask(userId);
    }


    @GetMapping("/setTaskCompletedTrue")
    public ResponseEntity<?> setTaskCompletedTrue(@RequestParam int itemId)
    {
        return dashBoardService.setTaskCompletedTrue(itemId);
    }

    @GetMapping("/setTaskCompletedFalse")
    public ResponseEntity<?> setTaskCompletedFalse(@RequestParam int itemId)
    {
        return dashBoardService.setTaskCompletedFalse(itemId);
    }


}
