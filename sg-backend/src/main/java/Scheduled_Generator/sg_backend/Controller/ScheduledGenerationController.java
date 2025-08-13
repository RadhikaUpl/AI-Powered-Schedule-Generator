package Scheduled_Generator.sg_backend.Controller;

import Scheduled_Generator.sg_backend.DTO.GenerateScheduled;
import Scheduled_Generator.sg_backend.Entity.ScheduledSummary;
import Scheduled_Generator.sg_backend.Entity.UserDetails;
import Scheduled_Generator.sg_backend.Service.ScheduledGenerationService;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin("*")
@RestController
@RequestMapping("/gemini")
public class ScheduledGenerationController
{
    @Autowired
    ScheduledGenerationService geminiAPIService;

    @GetMapping("/prompt")
    public String TaskScheduler(@RequestBody GenerateScheduled generateScheduled, @RequestParam int userId) throws JsonProcessingException {
        Map<String, String> subjectsWithPriority = generateScheduled.getSubjectsWithPriority();
        int totalStudyHrsPerDay = generateScheduled.getTotalStudyHrsPerDay();
        int breakDuration = generateScheduled.getBreakDuration();
        int sessionLength = generateScheduled.getSessionLength();
        String preferredStartTime = generateScheduled.getPreferredStartTime();

        return geminiAPIService.askGemini(subjectsWithPriority,totalStudyHrsPerDay,breakDuration,sessionLength,preferredStartTime,userId);
    }


}

