package com.jobapp.post_a_task;

import org.springframework.boot.autoconfigure.batch.BatchProperties;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaTRepo extends JpaRepository<PostaTask, Long> {
    List<PostaTask> findByAuthorId ( Long authorId );

}
