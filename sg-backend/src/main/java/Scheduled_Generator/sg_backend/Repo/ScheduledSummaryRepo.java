package Scheduled_Generator.sg_backend.Repo;

import Scheduled_Generator.sg_backend.Entity.ScheduledSummary;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ScheduledSummaryRepo extends JpaRepository<ScheduledSummary,Integer>
{

    @Query(value = "SELECT * FROM scheduled_summary WHERE user_id=:userId",nativeQuery = true)
    List<ScheduledSummary> findByUserId(@Param("userId")int userId);

//    List<ScheduledSummary> findScheduledSummariesByLocalDate(LocalDate localDate);

    @Query(value = "SELECT * FROM scheduled_summary WHERE user_id=:userId AND created_at BETWEEN :startDate AND :endDate",nativeQuery = true)
    List<ScheduledSummary> findByUserIdAndLocalDateBetween(@Param("userId")int userId,
                                                           @Param("startDate") LocalDateTime startDateTime,
                                                           @Param("endDate") LocalDateTime EndDateTime);


    @Query(value = "SELECT count(scheduled_id) FROM scheduled_summary as s " +
            "INNER JOIN user_details as u " +
            "ON s.user_id=u.id " +
            "WHERE s.user_id=:userId AND " +
            "created_at BETWEEN :startDateTime AND :endDateTime",nativeQuery = true)
    Long findTotalTaskOfPast7Days(@Param("userId") int userId,
                                                    @Param("startDateTime") LocalDateTime startDateTime,
                                                    @Param("endDateTime") LocalDateTime endDateTime);


//    @Query(value = "SELECT sum(total_study_hrs)/7.0 FROM scheduled_summary as s " +
//            "INNER JOIN user_details as u " +
//            "ON s.user_id=u.id " +
//            "WHERE s.user_id=:userId AND " +
//            "created_at BETWEEN :startDateTime AND :endDateTime",nativeQuery = true)
//    Double findAvgStudyHrsPerWeek(@Param("userId") int userId,
//                                       @Param("startDateTime") LocalDateTime startDateTime,
//                                       @Param("endDateTime") LocalDateTime endDateTime);
//

    @Query(value = "SELECT COUNT(DISTINCT(DATE(created_at))) FROM scheduled_summary as s " +
            "INNER JOIN user_details as u " +
            "ON s.user_id=u.id " +
            "WHERE s.user_id=:userId AND " +
            "created_at BETWEEN :startDateTime AND :endDateTime",nativeQuery = true)
    Long findTotalStudiedDaysPerWeek(@Param("userId") int userId,
                                       @Param("startDateTime") LocalDateTime startDateTime,
                                       @Param("endDateTime") LocalDateTime endDateTime);


    @Query(value = "SELECT s.* from scheduled_summary as s " +
            "inner join user_details as u " +
            "on s.user_id=u.id " +
            "where u.id=:userId and now() between created_at and end_time",nativeQuery = true)
    ScheduledSummary findCurrentTask(@Param("userId") int userId);


}
