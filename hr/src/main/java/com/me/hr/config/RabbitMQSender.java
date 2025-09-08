package com.me.hr.config;

import com.me.hr.model.Employee;
import com.me.hr.model.MailModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQSender {

    private static final Logger logger = LoggerFactory.getLogger(RabbitMQSender.class);

    private final AmqpTemplate rabbitTemplate;

    // Injected properties for Employee Creation
    @Value("${rabbitmq.exchange.employee.name}")
    private String employeeExchange;
    @Value("${rabbitmq.routing.employee.created.key}")
    private String employeeCreatedRoutingKey;

    // Injected properties for Department Updates
    @Value("${rabbitmq.exchange.department.name}")
    private String departmentExchange;
    @Value("${rabbitmq.routing.department.updated.key}")
    private String departmentUpdatedRoutingKey;

    // Injected properties for Candileasing Emails
    @Value("${rabbitmq.exchange.candileasing.name}")
    private String candileasingExchange;
    @Value("${rabbitmq.routing.candileasing.email.key}")
    private String candileasingEmailRoutingKey;

    // Injected properties for Email
    @Value("${rabbitmq.exchange.email.name}")
    private String emailExchange;
    @Value("${rabbitmq.routing.email.key}")
    private String emailRoutingKey;

    public RabbitMQSender(AmqpTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    /**
     * Sends an Employee object as a JSON message to the employee creation exchange.
     *
     * @param employee The Employee object to send.
     */
    public void sendEmployeeCreated(Employee employee) {
        rabbitTemplate.convertAndSend(employeeExchange, employeeCreatedRoutingKey, employee);
        logger.info(" [x] Sent Employee Created: '{}' to exchange '{}' with routing key '{}'",
                employee, employeeExchange, employeeCreatedRoutingKey);
    }

    /**
     * Sends a message about a department update to the department update exchange.
     *
     * @param employeeId The ID of the employee whose department was updated.
     * @param newDepartment The new department name.
     */
    public void sendDepartmentUpdated(String employeeId, String newDepartment) {
        String message = String.format("{\"employeeId\": \"%s\", \"newDepartment\": \"%s\"}", employeeId, newDepartment);
        rabbitTemplate.convertAndSend(departmentExchange, departmentUpdatedRoutingKey, message);
        logger.info(" [x] Sent Department Updated: '{}' to exchange '{}' with routing key '{}'",
                message, departmentExchange, departmentUpdatedRoutingKey);
    }

    /**
     * Sends a MailModel object as a JSON message to the candileasing email exchange.
     *
     * @param mailModel The MailModel object to send.
     */
    public void sendCandileasingEmail(MailModel mailModel) {
        logger.info(" [x] About to send Candileasing Email message: '{}' to exchange '{}' with routing key '{}'",
                mailModel, candileasingExchange, candileasingEmailRoutingKey);
        rabbitTemplate.convertAndSend(candileasingExchange, candileasingEmailRoutingKey, mailModel);
        logger.info(" [x] Candileasing Email message sent successfully.");
    }

    public void sendEmail(MailModel mailModel) {
        logger.info(" [x] About to send Email message: '{}' to exchange '{}' with routing key '{}'",
                mailModel, emailExchange, emailRoutingKey);
        rabbitTemplate.convertAndSend(emailExchange, emailRoutingKey, mailModel);
        logger.info(" [x] Email message sent successfully.");
    }
}
