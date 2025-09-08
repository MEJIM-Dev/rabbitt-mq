package com.me.hr.controller;

import com.me.hr.model.Employee;
import com.me.hr.config.RabbitMQSender;
import com.me.hr.model.MailModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/hr")
public class HrController {

    private static final Logger logger = LoggerFactory.getLogger(RabbitMQSender.class);

    private final RabbitMQSender rabbitMQSender;

    public HrController(RabbitMQSender rabbitMQSender) {
        this.rabbitMQSender = rabbitMQSender;
    }

    /**
     * REST endpoint to create a new employee and publish a message to RabbitMQ.
     * This simulates the HR service creating an employee and notifying other services.
     *
     * @param employee The employee data received in the request body.
     * @return A ResponseEntity indicating success or failure.
     */
    @PostMapping("/employees")
    public ResponseEntity<String> createEmployee(@RequestBody Employee employee) {
        // In a real application, you would save the employee to a database here.
        // For this demo, we'll just assign an ID and send it.
        if (employee.getId() == null || employee.getId().isEmpty()) {
            employee.setId(UUID.randomUUID().toString());
        }
        if (employee.getHireDate() == null) {
            employee.setHireDate(LocalDate.now());
        }

        rabbitMQSender.sendEmployeeCreated(employee); // Send the employee object to RabbitMQ

        return new ResponseEntity<>("Employee created and message sent: " + employee.getId(), HttpStatus.CREATED);
    }

    /**
     * Example endpoint to demonstrate sending a predefined employee.
     * Useful for quick testing without sending a full JSON body.
     */
    @GetMapping("/test-employee-creation")
    public ResponseEntity<String> testCreateEmployee() {
        Employee testEmployee = new Employee(
                UUID.randomUUID().toString(),
                "John",
                "Doe",
                "john.doe@example.com",
                "Engineering",
                LocalDate.of(2023, 1, 15)
        );
        rabbitMQSender.sendEmployeeCreated(testEmployee);
        return new ResponseEntity<>("Test Employee message sent: " + testEmployee.getId(), HttpStatus.OK);
    }

    @PostMapping("/employees/{employeeId}/department")
    public ResponseEntity<String> updateEmployeeDepartment(
            @PathVariable String employeeId,
            @RequestParam String newDepartment) {

        // In a real app, you'd update the employee in the DB first.
        // For this demo, we just send the message.
        rabbitMQSender.sendDepartmentUpdated(employeeId, newDepartment);
        return new ResponseEntity<>("Department update message sent for employee " + employeeId + " to " + newDepartment, HttpStatus.OK);
    }

    @PostMapping("/")
    public boolean send(){
        String email = "ekundayorotimi@gmail.com";
        sendVerificationMail(email);
        return true;
    }

    private static final String platform = "CAndILeasing HR";

    private final String sender = "support@hydrogenhr.com";

    private final String baseUrl= "https://hydrogenhr.com";

    public void sendVerificationMail(String email) {

        String url = baseUrl + "/user/" ;
        MailModel model = new MailModel();
        model.setFrom(sender);
        model.setTo(new String[]{email});
        model.setSubject("Verification Mail");
        model.setTemplateName("account_verification");
        model.setType("html");
        model.setUseTemplate(true);

        Map<String, Object> mapper = new HashMap<>();
        mapper.put("url", url);
        mapper.put("platform", platform);
        model.setMessageMap(mapper);

        // This is your logging statement
        logger.info("MailModel prepared: {}", model);

        // simulate sending email
        logger.info("about to send email message for: {}", email);

        try{
            rabbitMQSender.sendCandileasingEmail(model);
            rabbitMQSender.sendEmail(model);
        }catch (Exception e){
            e.printStackTrace();
        }

    }

}