package com.hancu.student.learning.rest.config;

import org.apache.shiro.mgt.DefaultSessionStorageEvaluator;
import org.apache.shiro.mgt.DefaultSubjectDAO;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.EnumerablePropertySource;
import org.springframework.core.env.PropertySource;

import javax.servlet.Filter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@Configuration
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class ShiroConfig {

    @Autowired
    private ConfigurableEnvironment env;

    @Bean
    public UserRealm userRealm() {
        return new UserRealm();
    }

    @Bean
    public DefaultWebSecurityManager securityManager(UserRealm userRealm) {
        DefaultWebSecurityManager securityManager = new DefaultWebSecurityManager();
        securityManager.setRealm(userRealm);
        
        // 关闭Shiro自带的session
        DefaultSubjectDAO subjectDAO = new DefaultSubjectDAO();
        DefaultSessionStorageEvaluator defaultSessionStorageEvaluator = new DefaultSessionStorageEvaluator();
        defaultSessionStorageEvaluator.setSessionStorageEnabled(false);
        subjectDAO.setSessionStorageEvaluator(defaultSessionStorageEvaluator);
        securityManager.setSubjectDAO(subjectDAO);
        
        return securityManager;
    }

    @Bean
    public ShiroFilterFactoryBean shiroFilterFactoryBean(DefaultWebSecurityManager securityManager, JwtFilter jwtFilter) {
        ShiroFilterFactoryBean shiroFilterFactoryBean = new ShiroFilterFactoryBean();
        shiroFilterFactoryBean.setSecurityManager(securityManager);
        
        // 添加自定义过滤器
        Map<String, Filter> filterMap = new HashMap<>();
        filterMap.put("jwt", jwtFilter);
        shiroFilterFactoryBean.setFilters(filterMap);
        
        // 使用配置文件中的拦截规则
        shiroFilterFactoryBean.setFilterChainDefinitionMap(getFilterChainDefinitions());
        return shiroFilterFactoryBean;
    }
    
    /**
     * 从配置文件读取拦截规则
     */
    private Map<String, String> getFilterChainDefinitions() {
        Map<String, String> filterMap = new LinkedHashMap<>();
        
        // 默认配置
//        filterMap.put("/auth/login", "anon");
//        filterMap.put("/auth/register", "anon");
//        filterMap.put("/swagger-ui/**", "anon");
//        filterMap.put("/swagger-ui.html", "anon");
//        filterMap.put("/swagger-resources/**", "anon");
//        filterMap.put("/v2/api-docs", "anon");
//        filterMap.put("/v3/api-docs/**", "anon");
//        filterMap.put("/webjars/**", "anon");
//        filterMap.put("/**", "jwt");
        
        // 从配置文件读取自定义规则
        String prefix = "shiro.filter.chain.definitions[";
        for (PropertySource<?> propertySource : env.getPropertySources()) {
            if (propertySource instanceof EnumerablePropertySource) {
                for (String key : ((EnumerablePropertySource<?>) propertySource).getPropertyNames()) {
                    if (key.startsWith(prefix) && key.endsWith("]")) {
                        String value = env.getProperty(key);
                        if (value != null) {
                            String path = key.substring(prefix.length(), key.length() - 1);
                            filterMap.put(path, value);
                        }
                    }
                }
            }
        }
        
        return filterMap;
    }
}
