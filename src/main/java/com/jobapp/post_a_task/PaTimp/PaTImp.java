package com.jobapp.post_a_task.PaTimp;


import com.jobapp.post_a_task.Client.CompanyClient;
import com.jobapp.post_a_task.Client.applicantClient;
import com.jobapp.post_a_task.DTO.BoutntyWithAuthorDTO;
import com.jobapp.post_a_task.Mapper.bountyWithauthorMapper;
import com.jobapp.post_a_task.Model.Company;
import com.jobapp.post_a_task.Model.UserDetails;
import com.jobapp.post_a_task.Model.taskAppliedDetails;
import com.jobapp.post_a_task.PaTRepo;
import com.jobapp.post_a_task.PaTService;
import com.jobapp.post_a_task.PostaTask;
import com.jobapp.post_a_task.Repo.taskAppliedDetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PaTImp implements PaTService {


    @Autowired
    private  PaTRepo paTRepo;
    @Autowired
    CompanyClient companyClient;

    @Autowired
    applicantClient applicantClient;
    @Autowired
    taskAppliedDetailsRepo taskAppliedDetailsRepo;
    public PaTImp(PaTRepo paTRepo) {
        this.paTRepo = paTRepo;

    }


    @Override
    public List<BoutntyWithAuthorDTO>  getallPaT() {
        List<PostaTask> allTasks =paTRepo.findAll();
        List<BoutntyWithAuthorDTO> all_bountytask =new ArrayList<>();
        //List<UserDetails> allApplicant =new ArrayList<>();

        if(!allTasks.isEmpty() && allTasks != null){
            for(PostaTask postaTask : allTasks){
                List<UserDetails> allApplicant =new ArrayList<>();
                List<taskAppliedDetails> submissionsForaTask= taskAppliedDetailsRepo.findByTaskId(postaTask.getId());
                if (submissionsForaTask.isEmpty() || submissionsForaTask == null) {
                    submissionsForaTask= new ArrayList<>();
                }
                for (taskAppliedDetails taskAppliedDetails : submissionsForaTask) {
                    try {
                        ResponseEntity<UserDetails> response = applicantClient.getUserById(taskAppliedDetails.getUserId());

                        if (response != null) {
                            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                                allApplicant.add(response.getBody());
                            } else {
                                System.err.println("Failed to fetch user details: " + response.getStatusCode());
                            }
                        } else {
                            System.err.println("Response from user API is null for userId: " + taskAppliedDetails.getUserId());
                        }
                    } catch (Exception e) {
                        System.err.println("Error fetching user details for userId: " + taskAppliedDetails.getUserId());
                        e.printStackTrace();  // Print the actual error stack trace
                    }
                }
              Company company= companyClient.getCompany(postaTask.getAuthorId());
                BoutntyWithAuthorDTO bountyTask= bountyWithauthorMapper.mapbountyWithauthor(postaTask,company,allApplicant);
                all_bountytask.add(bountyTask);
            }




         }


        return  all_bountytask!= null ? all_bountytask : new ArrayList<>();
    }

    @Override
    public PostaTask getPostaTask(Long id){
        try{
            return paTRepo.findById(id).get();
        }catch(Exception e){
            return null;
        }






    }

    @Override
    public String createPostaTask(PostaTask postaTask) {

         paTRepo.save(postaTask);
         return "Task created";

    }

    @Override
    public String updatePostaTask(PostaTask postaTask,Long id) {
        if (postaTask == null || postaTask.getId() == null) {
            return "Posted Task or Task ID Not Found";
        }

        // Check if the task exists in the repository
        Optional<PostaTask> existingTask = paTRepo.findById(postaTask.getId());
        if (existingTask.isPresent()) {
            paTRepo.save(postaTask); // Save the updated task
            return "Task updated successfully";
        }

        return "Posted Task Not Found";

    }

    @Override
    public String deletePostaTask(Long id) {
        if(paTRepo.existsById(id)){
            paTRepo.deleteById(id);
            return "Task deleted successfully";

        }
        return "Posted Task Not Found";

    }

    @Override
    public String applyforTask(taskAppliedDetails taskAppliedDetails){

        if(paTRepo.existsById(taskAppliedDetails.getTaskId())){

          taskAppliedDetailsRepo.save(taskAppliedDetails);
          return "applied successfully";
        }
         return "can't apply some error occured";
    }

    @Override
   public String submitResponse(Long id,taskAppliedDetails taskAppliedDetails){

        if(taskAppliedDetailsRepo.existsById(id)){

           if( taskAppliedDetails.getSubmissionURL() !=null && taskAppliedDetails.getSubmissionDescription().length()>0){
            taskAppliedDetailsRepo.save(taskAppliedDetails);
            return "submit successfully";
        }
        }
        return "can't submit some error occured";
    }

    @Override
    public List<taskAppliedDetails> getTaskSubmissionByCompanyId(Long companyid){

       List<taskAppliedDetails> taskBycompanyId= taskAppliedDetailsRepo.findByAuthorId(companyid);

       if(taskBycompanyId.isEmpty() || taskBycompanyId ==null){
           return new ArrayList<>();
       }
       return taskBycompanyId;


    }

   public List<PostaTask> getTaskByCompanyId(Long CompanyId){
      try {


          List<PostaTask> tasks = paTRepo.findByAuthorId(CompanyId);
          if (tasks.isEmpty() || tasks == null) {
              return new ArrayList<>();
          }
          return tasks;
      }
      catch (Exception e) {
          return new ArrayList<>();
      }
    }

    @Override
    public List<taskAppliedDetails> getTaskSubmissionByTaskId(Long taskId) {

        try {
          List<taskAppliedDetails> submissionsForaTask= taskAppliedDetailsRepo.findByTaskId(taskId);
          if (submissionsForaTask.isEmpty() || submissionsForaTask == null) {
              return new ArrayList<>();
          }
          return submissionsForaTask;
        }
        catch (Exception e) {
            return new ArrayList<>();
        }
    }

    @Override
    public List<UserDetails> getApplicantsByTaskId(Long taskId){
        List<UserDetails> allApplicant =new ArrayList<>();
        try {
            List<taskAppliedDetails> submissionsForaTask= taskAppliedDetailsRepo.findByTaskId(taskId);
            if (submissionsForaTask.isEmpty() || submissionsForaTask == null) {
                return new ArrayList<>();
            }
            for(taskAppliedDetails taskAppliedDetails: submissionsForaTask){
                UserDetails applicant = applicantClient.getUserById( taskAppliedDetails.getUserId()).getBody();
                allApplicant.add(applicant);

            }



            return allApplicant;
        }
        catch (Exception e) {
            return new ArrayList<>();
        }
    }



}
