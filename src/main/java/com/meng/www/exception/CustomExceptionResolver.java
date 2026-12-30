package com.meng.www.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @program: ssm
 * @description: 全局异常处理器
 * @author: MengW9
 * @create: 2019-10-15 20:48
 **/
public class CustomExceptionResolver implements HandlerExceptionResolver {

    private static final Logger LOGGER = LoggerFactory.getLogger(CustomExceptionResolver.class);

    @Override
    public ModelAndView resolveException(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Object o, Exception e) {
        // 1. 解析异常类型并记录日志，便于排查线上问题
        CustomException exception;
        if (e instanceof CustomException) {
            exception = (CustomException) e;
            LOGGER.warn("业务异常: uri={}, message={}", httpServletRequest.getRequestURI(), exception.getMessage());
        } else {
            LOGGER.error("系统未捕获异常: uri={}", httpServletRequest.getRequestURI(), e);
            // Why: 对非业务异常设置 500 状态码，避免错误页面以 HTTP 200 返回误导监控与客户端
            httpServletResponse.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            exception = new CustomException("未知错误，请联系管理员");
        }

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("message", exception.getMessage());
        modelAndView.setViewName("error");
        return modelAndView;
    }
}
