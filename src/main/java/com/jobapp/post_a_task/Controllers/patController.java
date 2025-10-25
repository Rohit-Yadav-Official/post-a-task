package com.jobapp.post_a_task.Controllers;


import com.jobapp.post_a_task.DTO.BoutntyWithAuthorDTO;
import com.jobapp.post_a_task.Model.UserDetails;
import com.jobapp.post_a_task.Model.taskAppliedDetails;
import com.jobapp.post_a_task.PaTService;
import com.jobapp.post_a_task.PostaTask;
import com.jobapp.post_a_task.external.CycleBrakerClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/taskManagement")
@CrossOrigin(origins = "http://localhost:5173") // Allow only this frontend

public class patController {


    @Autowired
    PaTService paTService;

    @Autowired
    CycleBrakerClient cycleBrakerClient;


    @GetMapping
    public ResponseEntity<List<BoutntyWithAuthorDTO> > getAllTasks() {


        try{
        return new ResponseEntity<>(paTService.getallPaT(),HttpStatus.OK);}
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }



    @PostMapping()

    public ResponseEntity<String> PostATask(@RequestBody PostaTask task, @RequestHeader("Authorization") String authHeader) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
        }

        String token = authHeader.substring(7);
     Long companyIdformToken=  cycleBrakerClient.getIdByToken(token);
     if(companyIdformToken!= task.getAuthorId()){
         return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
     }

        try{
       return new ResponseEntity<>( paTService.createPostaTask(task),HttpStatus.OK);
        }  catch (Exception e) {
             return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

   @GetMapping("/{id}")
    public ResponseEntity<PostaTask> getTaskById(@PathVariable("id") Long id) {
        try{
        return new ResponseEntity<>(paTService.getPostaTask(id),HttpStatus.OK);}
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
   }

   @PostMapping("/apply-for-task")
    public ResponseEntity<String> ApplyForTask(@RequestBody taskAppliedDetails taskAppliedDetails, @RequestHeader("Authorization") String authHeader) {

        try{

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
            }

            String token = authHeader.substring(7);
            Long companyIdformToken = cycleBrakerClient.getIdByToken(token);
            if (companyIdformToken != taskAppliedDetails.getUserId()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
            }

            return new ResponseEntity<>(paTService.applyforTask(taskAppliedDetails), HttpStatus.OK);
        //  return new ResponseEntity<>("some error occured",HttpStatus.INTERNAL_SERVER_ERROR);
        }
        catch(Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
   }

   @PutMapping("/submitResponse-for-task")
   public ResponseEntity<String> submitResponseForTask(  @RequestParam Long TaskResponseid,@RequestBody taskAppliedDetails taskAppliedDetails, @RequestHeader("Authorization") String authHeader) {

       try{

           if (authHeader == null || !authHeader.startsWith("Bearer ")) {
               return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
           }

           String token = authHeader.substring(7);
           Long companyIdformToken = cycleBrakerClient.getIdByToken(token);
           if (companyIdformToken != taskAppliedDetails.getUserId()) {
               return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
           }

           return new ResponseEntity<>(paTService.submitResponse(TaskResponseid,taskAppliedDetails), HttpStatus.OK);
           //  return new ResponseEntity<>("some error occured",HttpStatus.INTERNAL_SERVER_ERROR);
       }
       catch(Exception e){
           return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
       }


   }



       @PutMapping("/{id}")
    public ResponseEntity<String> UpdateTask(@PathVariable("id") Long id, @RequestBody PostaTask task,@RequestHeader("Authorization") String authHeader) {

     try {
         if (authHeader == null || !authHeader.startsWith("Bearer ")) {
             return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
         }

         String token = authHeader.substring(7);
         Long companyIdformToken = cycleBrakerClient.getIdByToken(token);
         if (companyIdformToken != id) {
             return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
         }

         return new ResponseEntity<>(paTService.updatePostaTask(task, id), HttpStatus.OK);

     }
     catch (Exception e) {
         return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
     }


   }

   @DeleteMapping("/{id}")
    public ResponseEntity<String> DeleteTask(@PathVariable("id") Long id ,@RequestHeader("Authorization") String authHeader) {

        try {


            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
            }

            String token = authHeader.substring(7);
            Long companyIdformToken = cycleBrakerClient.getIdByToken(token);
            if (companyIdformToken != id) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
            }


            return new ResponseEntity<>(paTService.deletePostaTask(id), HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
   }


   @GetMapping("/get-Applications-By-CompanyID/{id}")
   public ResponseEntity<List<taskAppliedDetails>> getApplicationByID(@PathVariable("id") Long companyid, @RequestHeader("Authorization") String authHeader) {

        try {
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);

            }
            String token = authHeader.substring(7);
            Long companyIdformToken = cycleBrakerClient.getIdByToken(token);

            if (companyIdformToken != companyid) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
            }

            return new ResponseEntity<>(paTService.getTaskSubmissionByCompanyId(companyid), HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }


      // return new ResponseEntity<>( HttpStatus.NOT_FOUND);


   }


   @GetMapping("/{id}/TaskByCompanyId")

    public ResponseEntity<List<PostaTask>> getTaskByCompanyId(@PathVariable("id") Long companyid, @RequestHeader("Authorization") String authHeader) {

        try{

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);

            }
            String token = authHeader.substring(7);
            Long companyIdformToken = cycleBrakerClient.getIdByToken(token);

            if (companyIdformToken != companyid) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
            }

          return new ResponseEntity<>(  paTService.getTaskByCompanyId(companyid), HttpStatus.OK);



        }
        catch(Exception e){
           return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }






   }

    @GetMapping("/get-Applicants-By-TaskID/{id}")
   public ResponseEntity<List<UserDetails>> getApplicantDetails(@PathVariable("id") Long Taskid) {

        try{
            return new ResponseEntity<>(paTService.getApplicantsByTaskId(Taskid),HttpStatus.OK);
        }
        catch(Exception e){
            return  new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }


    @GetMapping("/get-Applications-By-TaskID/{id}")
    public ResponseEntity<List<taskAppliedDetails>> getApplicationByTaskID(@RequestParam ("companyId") Long companyId  ,@PathVariable("id") Long Taskid, @RequestHeader("Authorization") String authHeader) {

      try{

          if (authHeader == null || !authHeader.startsWith("Bearer ")) {
              return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
          }
          String token = authHeader.substring(7);
          Long companyIdformToken = cycleBrakerClient.getIdByToken(token);
          if (companyIdformToken != companyId) {
              return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
          }


        return new ResponseEntity<>(paTService.getTaskSubmissionByTaskId(Taskid), HttpStatus.OK);


      }
      catch(Exception e){
          return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
      }

    }



















}
