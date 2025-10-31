package org.example.kunuz1.service;

import org.example.kunuz1.dto.EmailHistoryDto;
import org.example.kunuz1.model.EmailHistory;
import org.example.kunuz1.repository.EmailHistoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.xml.transform.Result;
import java.util.Optional;

@Service

public class EmailHistoryService {

    @Autowired
    EmailHistoryRepo emailHistoryRepo;

    public EmailHistoryRepo getall() {
        return emailHistoryRepo;
    }


        // get by id
        public EmailHistory getByIdEmail(Integer id) {
            Optional<EmailHistory> historyOptional = emailHistoryRepo.findById(id);
            if (historyOptional.isPresent()) {
                return historyOptional.get();
            }
            return null;
        }

        // create
        public Result create(EmailHistoryDto emailHistoryDto) {
            EmailHistory emailHistory = new EmailHistory();
            emailHistory.setMessange(emailHistoryDto.getMessange());
            emailHistory.setEmail(emailHistoryDto.getEmail());
            emailHistoryRepo.save(emailHistory);
            return new Result(true, "Saqlandi");
        }
    // update
    public Result update(Integer id, EmailHistoryDto emailHistoryDto) {
        Optional<EmailHistory> emailHistoryOptional = emailHistoryRepo.findById(id);
        if (emailHistoryOptional.isPresent()) {
            EmailHistory emailHistory = emailHistoryOptional.get();
            emailHistory.setMessange(emailHistoryDto.getMessage());
            emailHistory.setEmail(emailHistoryDto.getEmail());
            emailHistoryRepo.save(emailHistory);
            return new Result(true, "O'zgartirildi");
        }
        return new Result(false, "Not found");
    }

    // delete
    public Result delete(Integer id) {
        emailHistoryRepo.deleteById(id);
        return new Result(true, "Deleted");
    }

}


