package com.me.hr_notification.config;

import com.me.hr_notification.model.Employee;
import com.me.hr_notification.model.MailModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class RabbitMQReceiver {

    private static final Logger logger = LoggerFactory.getLogger(RabbitMQReceiver.class);

    // Properties for Employee Creation messages
    @Value("${rabbitmq.queue.employee.name}")
    private String employeeQueueName;
    @Value("${rabbitmq.exchange.employee.name}")
    private String employeeExchangeName;
    @Value("${rabbitmq.routing.employee.created.key}")
    private String employeeCreatedRoutingKey;

    // Properties for Department Update messages
    @Value("${rabbitmq.queue.department.name}")
    private String departmentQueueName;
    @Value("${rabbitmq.exchange.department.name}")
    private String departmentExchangeName;
    @Value("${rabbitmq.routing.department.updated.key}")
    private String departmentUpdatedRoutingKey;

    // Properties for Candileasing Emails
    @Value("${rabbitmq.queue.candileasing.name}")
    private String candileasingQueueName;
    @Value("${rabbitmq.exchange.candileasing.name}")
    private String candileasingExchangeName;
    @Value("${rabbitmq.routing.candileasing.email.key}") // This must match the producer's routing key
    private String candileasingEmailRoutingKey;

    /**
     * Defines the Queue bean for employee creation messages.
     */
    @Bean
    public Queue employeeQueue() {
        return new Queue(employeeQueueName, true);
    }

    /**
     * Defines the Queue bean for department update messages.
     */
    @Bean
    public Queue departmentQueue() {
        return new Queue(departmentQueueName, true);
    }

    /**
     * Defines the Queue bean for candileasing email messages.
     */
    @Bean
    public Queue candileasingQueue() {
        return new Queue(candileasingQueueName, true);
    }

    /**
     * Defines the Topic Exchange bean for employee messages.
     */
    @Bean
    public TopicExchange employeeExchange() {
        return new TopicExchange(employeeExchangeName, true, false);
    }

    /**
     * Defines the Topic Exchange bean for department messages.
     */
    @Bean
    public TopicExchange departmentExchange() {
        return new TopicExchange(departmentExchangeName, true, false);
    }

//    /**
//     * Defines the Topic Exchange bean for candileasing email messages.
//     */
//    @Bean
//    public TopicExchange candileasingEmailExchange() {
//        return new TopicExchange(candileasingExchangeName, true, false);
//    }

    /**
     * Defines the Direct Exchange bean for candileasing email messages.
     * Changed from TopicExchange to DirectExchange.
     *
     * @return A DirectExchange instance for candileasing email messages.
     */
    @Bean
    public DirectExchange candileasingEmailExchange() { // Changed to DirectExchange
        return new DirectExchange(candileasingExchangeName, true, false);
    }

    /**
     * Binds the Employee Queue to the Employee Exchange with the employee created routing key.
     */
    @Bean
    public Binding employeeBinding(Queue employeeQueue, TopicExchange employeeExchange) {
        return BindingBuilder.bind(employeeQueue).to(employeeExchange).with(employeeCreatedRoutingKey);
    }

    /**
     * Binds the Department Queue to the Department Exchange with the department updated routing key.
     */
    @Bean
    public Binding departmentBinding(Queue departmentQueue, TopicExchange departmentExchange) {
        return BindingBuilder.bind(departmentQueue).to(departmentExchange).with(departmentUpdatedRoutingKey);
    }

    /**
     * Binds the Candileasing Queue to the Candileasing Email Exchange with the candileasing email routing key.
     */
    @Bean
    public Binding candileasingBinding(Queue candileasingQueue, DirectExchange candileasingEmailExchange) {
        return BindingBuilder.bind(candileasingQueue).to(candileasingEmailExchange).with(candileasingEmailRoutingKey);
    }

    /**
     * Configures a Jackson2JsonMessageConverter to handle JSON serialization/deserialization.
     */
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    /**
     * Listener for employee creation messages.
     */
    @RabbitListener(queues = "${rabbitmq.queue.employee.name}")
    public void receiveEmployeeMessage(Employee employee) {
        logger.info(" [x] Received Employee Creation message: '{}'", employee.toString());
        System.out.println("--- Processing Employee Creation Notification ---");
        System.out.println("Employee ID: " + employee.getId());
        System.out.println("Employee Name: " + employee.getFirstName() + " " + employee.getLastName());
        System.out.println("Employee Email: " + employee.getEmail());
        System.out.println("Department: " + employee.getDepartment());
        System.out.println("Hire Date: " + employee.getHireDate());
        System.out.println("--------------------------------------");
    }

    /**
     * Listener for department update messages.
     */
    @RabbitListener(queues = "${rabbitmq.queue.department.name}")
    public void receiveDepartmentUpdateMessage(String message) {
        logger.info(" [x] Received Department Update message: '{}'", message);
        System.out.println("--- Processing Department Update Notification ---");
        System.out.println("Raw Department Update Payload: " + message);
        System.out.println("--------------------------------------");
    }

    /**
     * Listener for candileasing email messages.
     */
    @RabbitListener(queues = "${rabbitmq.queue.candileasing.name}")
    public void receiveCandileasingEmailMessage(MailModel mailModel) {
        logger.info(" [x] Received Candileasing Email message: '{}'", mailModel.toString());
        System.out.println("--- Processing Candileasing Email Notification ---");
        System.out.println("To: " + Arrays.toString(mailModel.getTo()));
        System.out.println("Subject: " + mailModel.getSubject());
        System.out.println("Body: " + mailModel.getMessage()); // Using getMessage for body
        System.out.println("From: " + mailModel.getFrom());
        System.out.println("--------------------------------------");
    }
}