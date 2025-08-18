package security;

import com.google.common.net.HttpHeaders;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.HttpRequestHandler;
import org.springframework.web.filter.OncePerRequestFilter;
import util.JwtUtil;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.ws.spi.http.HttpHandler;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtil jwtUtil;
//    过滤jwt信息
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        获取jwt
        String jwt = request.getHeader(HttpHeaders.AUTHORIZATION);
//        判断jwt是否存在
        if (jwt != null && jwt.startsWith("Bearer ")){
//            分割jwt
            jwt = jwt.substring(7);
            try {
//                获取特定值
                String username = jwtUtil.getUsername(jwt);
                String role = jwtUtil.getRole(jwt);
//                将role转换成list
                List<GrantedAuthority> list = Collections.singletonList(new SimpleGrantedAuthority("ROLE_"+role));
/**
 *                  创建用户名密码认证令牌，用于Spring Security的身份验证
 *                  参数1：用户名
 *                  参数2：密码（此处为null，因为在认证过程中可能不需要密码）
 *                  参数3：用户权限列表
                                    */
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username,null,list);
//                将认证信息设置到Spring Security的上下文环境中，完成用户认证状态的设置
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }catch (ExpiredJwtException e){
//              token过期，给认证入口处理
            }catch (Exception e){
//              非法token
            }
        }
        filterChain.doFilter(request,response);
    }
}
