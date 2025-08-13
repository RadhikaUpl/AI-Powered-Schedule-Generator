package Scheduled_Generator.sg_backend.Service;

import Scheduled_Generator.sg_backend.Config.GeminiConfig;
import Scheduled_Generator.sg_backend.Entity.ScheduledItems;
import Scheduled_Generator.sg_backend.Entity.ScheduledSummary;
import Scheduled_Generator.sg_backend.Entity.Subjects;
import Scheduled_Generator.sg_backend.Entity.UserDetails;
import Scheduled_Generator.sg_backend.Repo.ScheduledItemsRepo;
import Scheduled_Generator.sg_backend.Repo.ScheduledSummaryRepo;
import Scheduled_Generator.sg_backend.Repo.UserDetailsRepo;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class ScheduledGenerationService
{

    @Autowired
    GeminiConfig geminiConfig;
    @Autowired
    private ScheduledItemsRepo scheduledItemsRepo;
    @Autowired
    private ScheduledSummaryRepo scheduledSummaryRepo;
    @Autowired
    private UserDetailsRepo userDetailsRepo;

    public String askGemini(Map<String,String> subjectWithPriority,int totalhrsPerDay, int breakDuration, int sessionLength, String prefferedTime,int userId) throws JsonProcessingException {

        //findUserId by username
        Optional<UserDetails> byUserId = userDetailsRepo.findById(userId);
        if(byUserId.isEmpty()) return "User not found";

        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);

        List<ScheduledSummary> taskList = scheduledSummaryRepo.findByUserId(userId);

        if(!taskList.isEmpty())
        {
            for(ScheduledSummary scheduledSummary:taskList)
            {
                if(LocalDateTime.now().isBefore(scheduledSummary.getEndTime()))
                {
                    return "Task is not ended yet...";
                }
            }
        }


        String prompt = """
            You are a smart and structured daily study planner.

            Please create a time-blocked study schedule using the following inputs:

            📘 Subjects and Priorities:%s


            🕐 Total Study Time: %d hours  
            ☕ Break Duration: %d minutes  
            ⏳ Session Length: %d minutes 
            🕰 Start Time: %s (12-hour format)
            
            Note: For complex scheduled like:
            {
                                "subjectsWithPriority":{
                                    "English":"Low",
                                    "Marathi":"Medium",
                                    "Hindi":"Medium"
                                },
                                "totalStudyHrsPerDay":2,
                                "breakDuration":15,
                                "sessionLength":60,
                                "preferredStartTime":"09:00 AM"
            }
           Adjust scheduled in such as way that all subjects must cover and also according to their priority
           Also handled the most complex scheduled in an very effective way
                            
                            
        
            - Format output as a JSON array like:
            Strictly do not write any content except this output

                [
                    {
                        "time": "09:00 - 10:00",
                        "subject": "English",
                        "duration": "60 mins"
                    },
                    {
                        "time": "10:00 - 10:15",
                        "subject": "Break",
                        "duration": "15 mins"
                    },
                    ...
                ]

            Now, generate the schedule.
            """
            .formatted(subjectWithPriority.toString(), totalhrsPerDay, breakDuration, sessionLength, prefferedTime);

        GenerateContentResponse response =
                geminiConfig.init().models.generateContent(
                        "gemini-2.5-flash",
                        prompt,
                        null);

        String str= response.text();
        str=str.replaceAll("```json","").replaceAll("```","").trim();



        UserDetails userDetails = byUserId.get();


        //Converting JSON/TEXT to LIST of Objects
        ObjectMapper mapper=new ObjectMapper();
        List<ScheduledItems> scheduledItemsList = mapper.readValue(str, new TypeReference<List<ScheduledItems>>() {
        });

        //stream for getting the totalDuration(including break+studyhrs)
        int totalDuration = scheduledItemsList.stream().mapToInt(items -> {
            String duration = items.getDuration();

            StringBuilder numberPart = new StringBuilder();

            for (char c : duration.toCharArray()) {
                if (Character.isDigit(c)) {
                    numberPart.append(c);
                } else break;
            }

            return !numberPart.isEmpty() ? Integer.parseInt(numberPart.toString()) : 0;
        }).sum();


        //Setting the data into the scheduledSummaryClass and storing it into db
        ScheduledSummary scheduledSummary=new ScheduledSummary();
        scheduledSummary.setTotalStudyHrs(totalhrsPerDay);
        scheduledSummary.setBreakDuration(breakDuration);
        scheduledSummary.setCreatedAt(LocalDateTime.now());

        LocalTime localTime=LocalTime.parse(prefferedTime,formatter);
        String startTime = localTime.format(formatter);
        scheduledSummary.setStartTime(startTime);

        LocalTime parseStartTime = LocalTime.parse(startTime,formatter);
        LocalDate today=LocalDate.now();
        LocalDateTime startDateTime=LocalDateTime.of(today,parseStartTime);

        if(LocalTime.now().isBefore(parseStartTime))
        {
            LocalDateTime endTime = startDateTime.plusMinutes(totalDuration);
            scheduledSummary.setEndTime(endTime);
        }
        else
        {
            LocalDateTime endTime = startDateTime.plusMinutes(totalDuration).plusDays(1);
            scheduledSummary.setEndTime(endTime);
        }


        scheduledSummary.setUserDetails(userDetails);

        //gettingSubjects
        List<String> list=new ArrayList<>();
        list.addAll(subjectWithPriority.keySet());

        Stream<String> stream = list.stream();
        List<Subjects> collect = stream.map((sub) -> {
            Subjects s = new Subjects();
            s.setSubjectName(sub);
            s.setScheduledSummary(scheduledSummary);
            return s;
        }).collect(Collectors.toList());

        scheduledSummary.setSubjects(collect);

        //setting scheduled_itmes
        Stream<ScheduledItems> stream1 = scheduledItemsList.stream();
        List<ScheduledItems> collect1 = stream1.map((item) -> {
            ScheduledItems s = new ScheduledItems();
            s.setTime(item.getTime());
            s.setDuration(item.getDuration());
            s.setSubject(item.getSubject());
            s.setUserDetails(userDetails);
            s.setScheduledSummary(scheduledSummary);
            return s;
        }).collect(Collectors.toList());

        scheduledSummary.setScheduledItems(collect1);

        scheduledSummaryRepo.save(scheduledSummary);

        return str;

    }


}
