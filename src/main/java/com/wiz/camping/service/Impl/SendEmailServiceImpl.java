package com.wiz.camping.service.Impl;

import com.wiz.camping.dto.BudgetResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SendEmailServiceImpl {

    private final EmailServiceImpl emailService;

    public void sendAvailabilityEmail(String name, String email, List<BudgetResponse> budgetResponseList) {
        Context context = new Context();
        context.setVariable("recipientname", name);
        context.setVariable("budgetResponseList", budgetResponseList);

        String emailSubject = "Available date confirmation";
        String templateName = "slot-booking-confirmation";

        emailService.sendEmailWithHtmlTemplate(email, emailSubject, templateName, context);
    }

}
