package Scheduled_Generator.sg_backend.Repo;

import Scheduled_Generator.sg_backend.Entity.ScheduledItems;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ScheduledItemsRepo extends JpaRepository<ScheduledItems,Integer>
{
    @Modifying
    @Transactional
    @Query(value = "update scheduled_items set is_completed=true where " +
            "items_id=:itemId  ",nativeQuery = true)
    void setIsCompletedTrue(@Param("itemId") int itemId);


    @Modifying
    @Transactional
    @Query(value = "update scheduled_items set is_completed=false where " +
            "items_id=:itemId  ",nativeQuery = true)
    void setIsCompletedFalse(@Param("itemId") int itemId);

    @Query(value = "SELECT sum(duration)/60 FROM scheduled_items as s1 " +
            "INNER JOIN scheduled_summary as s2 " +
            "on s1.scheduled_summary_id=s2.scheduled_id " +
            "inner join user_details as u " +
            "on s2.user_id=u.id " +
            "where u.id=:userId and subject!='Break' and is_completed=1 and " +
            "created_at BETWEEN :startDateTime AND :endDateTime",nativeQuery = true)
    Double findTotalStudyHrsForPast7Days(@Param("userId") int userId,
                                       @Param("startDateTime") LocalDateTime startDateTime,
                                       @Param("endDateTime") LocalDateTime endDateTime);

}
