package com.jobapp.post_a_task.Client;


import com.jobapp.post_a_task.Model.UserDetails;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name ="FETCHUSER")
public interface applicantClient {

    @GetMapping("/api/user/{id}")
   ResponseEntity< UserDetails> getUserById(@PathVariable Long id);
}
