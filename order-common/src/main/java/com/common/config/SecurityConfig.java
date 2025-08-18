package com.common.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import com.common.security.JwtAuthEntryPoint;
import com.common.security.JwtAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthenticationFilter jwtFilter;
    private final JwtAuthEntryPoint authEntryPoint;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        自定义认证（只放行想要的接口）
        /**
         * 配置Spring Security的安全策略
         *
         * @return SecurityFilterChain 安全过滤器链配置
         */
                http
                        .cors() // 配置跨域资源共享(CORS)支持
                        .and()
                        .csrf().disable() // 禁用CSRF防护，适用于无状态REST API
                        .exceptionHandling().authenticationEntryPoint(authEntryPoint) // 配置认证入口点，处理未认证请求
                        .and()
                        .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS) // 设置会话管理策略为无状态，不创建HTTP会话（关闭session）
                        .and()
                        .authorizeRequests() // 开始配置请求授权规则
                        .antMatchers("/auth/**").permitAll() // 允许所有用户访问认证相关接口
                        .antMatchers("/static/**","/favicon.ico").permitAll() // 允许所有用户访问静态资源和网站图标
                        .antMatchers(HttpMethod.OPTIONS,"/api/**").permitAll() // 允许所有用户发送OPTIONS请求到API接口（用于CORS预检）
                        .anyRequest().authenticated(); // 其他所有请求都需要用户认证
                http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class); // 在用户名密码认证过滤器之前添加JWT认证过滤器
                return http.build(); // 构建并返回安全过滤器链
    }


    /**
     * 配置认证管理器Bean
     *
     * @param config 认证配置对象，用于获取认证管理器实例
     * @return AuthenticationManager 认证管理器实例
     * @throws Exception 如果获取认证管理器过程中发生异常
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
