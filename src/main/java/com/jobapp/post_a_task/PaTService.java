package com.jobapp.post_a_task;

import com.jobapp.post_a_task.DTO.BoutntyWithAuthorDTO;
import com.jobapp.post_a_task.Model.UserDetails;
import com.jobapp.post_a_task.Model.taskAppliedDetails;

import java.util.List;

public interface PaTService  {
    List<BoutntyWithAuthorDTO>  getallPaT();
     PostaTask getPostaTask(Long id);
     String createPostaTask(PostaTask postaTask);
     String updatePostaTask(PostaTask postaTask,Long id);
     String deletePostaTask(Long id);
      String applyforTask(taskAppliedDetails taskAppliedDetails);
      String submitResponse(Long id,taskAppliedDetails taskAppliedDetails);
      List<taskAppliedDetails> getTaskSubmissionByCompanyId(Long id);
      List<PostaTask> getTaskByCompanyId(Long id);
       List<taskAppliedDetails> getTaskSubmissionByTaskId(Long taskid);
       List<UserDetails> getApplicantsByTaskId(Long taskid);
}
