package com.ruanxie.filter;

import org.springframework.context.annotation.Configuration;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebFilter(filterName = "CorsFilter ")
@Configuration
public class CorsFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        HttpServletResponse response = (HttpServletResponse) res;
        //将 ServletResponse 强制转换为 HttpServletResponse，以便设置 HTTP 响应头。
        response.setHeader("Access-Control-Allow-Origin","*");
        //允许所有域名的跨域请求。
        response.setHeader("Access-Control-Allow-Credentials", "true");
        //允许跨域请求携带身份凭证（如 Cookie）。
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, PATCH, DELETE, PUT");
        //允许跨域请求的 HTTP 方法。
        response.setHeader("Access-Control-Max-Age", "3600");
        //预检请求的有效期，单位为秒，即在此时间内浏览器不会再发送预检请求。
        response.setHeader("Access-Control-Allow-Headers", "Origin, X-Requested-With, Content-Type, Accept");
        //允许跨域请求携带的请求头信息。
        chain.doFilter(req, res);
        //继续执行过滤器链中的下一个过滤器，如果没有下一个过滤器，则执行目标资源。
    }
}
