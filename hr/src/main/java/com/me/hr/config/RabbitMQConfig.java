package com.me.hr.config;

import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for RabbitMQ components specific to the HR Service.
 * This class declares the exchanges that the HR service publishes messages to.
 */
@Configuration
public class RabbitMQConfig {

    // Properties for Employee Creation Exchange
    @Value("${rabbitmq.exchange.employee.name}")
    private String employeeExchangeName;

    // Properties for Department Update Exchange
    @Value("${rabbitmq.exchange.department.name}")
    private String departmentExchangeName;

    // Properties for Candileasing Email Exchange
    @Value("${rabbitmq.exchange.candileasing.name}")
    private String candileasingExchangeName;

    // Properties for Email Exchange
    @Value("${rabbitmq.exchange.email.name}")
    private String emailExchangeName;

    /**
     * Defines the Topic Exchange bean for employee creation messages.
     * Spring will ensure this exchange exists in RabbitMQ when the HR Service starts.
     *
     * @return A TopicExchange instance for employee messages.
     */
    @Bean
    public TopicExchange employeeExchange() {
        return new TopicExchange(employeeExchangeName, true, false);
    }

    /**
     * Defines the Topic Exchange bean for department update messages.
     *
     * @return A TopicExchange instance for department messages.
     */
    @Bean
    public TopicExchange departmentExchange() {
        return new TopicExchange(departmentExchangeName, true, false);
    }

    /**
     * Defines the Topic Exchange bean for candileasing email messages.
     *
     * @return A TopicExchange instance for candileasing email messages.
     */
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

    @Bean
    public TopicExchange EmailExchange() {
        return new TopicExchange(emailExchangeName, true, false);
    }

    /**
     * Configures a Jackson2JsonMessageConverter to handle JSON serialization/deserialization.
     * This is crucial for sending and receiving complex Java objects (like Employee, MailModel)
     * as JSON messages, avoiding Java's default serialization security issues.
     *
     * @return A MessageConverter bean.
     */
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}