package com.jobapp.post_a_task.Repo;

import com.jobapp.post_a_task.Model.taskAppliedDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface taskAppliedDetailsRepo extends JpaRepository<taskAppliedDetails, Long> {
    List<taskAppliedDetails> findByAuthorId(Long id);
    List<taskAppliedDetails> findByTaskId(Long task_id);

}
