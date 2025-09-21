package in.org.rebit.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalEntityManagerFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@EnableTransactionManagement
@Configuration
@ComponentScan("in.org.rebit")
public class AuthorApplicationConfiguration {

    @Bean
    public LocalEntityManagerFactoryBean getFactoryBean() {
        LocalEntityManagerFactoryBean entityManagerFactoryBean = new LocalEntityManagerFactoryBean();
        entityManagerFactoryBean.setPersistenceUnitName("authorUnit");
        return entityManagerFactoryBean;
    }


    @Bean
    public JpaTransactionManager getJpaTransactionManager() {
        JpaTransactionManager tx = new JpaTransactionManager();
        tx.setEntityManagerFactory(getFactoryBean().getObject());
        return tx;
    }
}
