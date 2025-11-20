package io.bootify.safe_ctg.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;


@Configuration
@EntityScan("io.bootify.safe_ctg.domain")
@EnableJpaRepositories("io.bootify.safe_ctg.repos")
@EnableTransactionManagement
public class DomainConfig {
}
