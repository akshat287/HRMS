package com.peoplefirst.hrms.module.core.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
// 🚨 This tells Spring to use the Auditor Bouncer we just created!
@EnableJpaAuditing(auditorAwareRef = "auditorProvider") 
public class AuditConfig {
}