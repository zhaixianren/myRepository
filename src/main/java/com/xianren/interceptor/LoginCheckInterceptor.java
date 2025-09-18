package com.xianren.interceptor;

import com.alibaba.fastjson.JSONObject;
import com.xianren.pojo.Result;
import com.xianren.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Component
public class LoginCheckInterceptor implements HandlerInterceptor {
    //拦截操作
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //获得请求的url
        String url = request.getRequestURL().toString();
        log.info("请求的url为{}",url);

        //登录操作
        if(url.contains("login"))
            return true;

        //获取请求头中的令牌，根据接口文档来填写参数
        String jwt = request.getHeader("token");

        //判断令牌是否存在，若不存在返回错误结果
        if(!StringUtils.hasLength(jwt)){
            log.info("请求头为空，返回未登录的信息");
            Result error = Result.error("NOT_LOGIN");
            //手动转换对象 JSON
            String notLogin = JSONObject.toJSONString(error);
            response.getWriter().write(notLogin);

            return false;

        }

        //解析jwt令牌

        try {
            JwtUtils.parseJWT(jwt);
        } catch (Exception e) {
            e.printStackTrace();;
            log.info("解析失败");
            Result error = Result.error("NOT_LOGIN");
            String notLogin = JSONObject.toJSONString(error);
            response.getWriter().write(notLogin);
            return  false;
        }

        //令牌合法，放行
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}
