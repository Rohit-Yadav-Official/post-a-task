package com.jobapp.post_a_task.Mapper;

import com.jobapp.post_a_task.DTO.BoutntyWithAuthorDTO;
import com.jobapp.post_a_task.Model.Company;
import com.jobapp.post_a_task.Model.UserDetails;
import com.jobapp.post_a_task.PostaTask;

import java.util.List;

public class bountyWithauthorMapper {

    public static BoutntyWithAuthorDTO mapbountyWithauthor(
            PostaTask postaTask,
            Company company,
            List<UserDetails> applicants
    ) {

        BoutntyWithAuthorDTO boutntyWithAuthorDTO = new BoutntyWithAuthorDTO();
          boutntyWithAuthorDTO.setId(postaTask.getId());
          boutntyWithAuthorDTO.setTitle(postaTask.getTitle());
          boutntyWithAuthorDTO.setDescription(postaTask.getDescription());
          boutntyWithAuthorDTO.setBounty(postaTask.getBounty());
          boutntyWithAuthorDTO.setAuthor(postaTask.getAuthor());
          boutntyWithAuthorDTO.setAuthorLogo(company.getLogo());
          boutntyWithAuthorDTO.setAuthorusername(company.getUsername());
          boutntyWithAuthorDTO.setAuthoremail(company.getEmail());
          boutntyWithAuthorDTO.setKeyWords(postaTask.getKeyWords());
          boutntyWithAuthorDTO.setStatus(postaTask.getStatus());
          boutntyWithAuthorDTO.setCreatedAt(postaTask.getCreatedAt());
          boutntyWithAuthorDTO.setLink(postaTask.getLink());
          boutntyWithAuthorDTO.setAuthorId(postaTask.getAuthorId());
          boutntyWithAuthorDTO.setApplicants(applicants);
          return boutntyWithAuthorDTO;
    }


}
