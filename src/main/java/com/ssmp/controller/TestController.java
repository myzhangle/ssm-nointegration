package com.ssmp.controller;

import com.ssmp.mapper.EmployeesMapper;
import com.ssmp.poji.Employees;
import com.ssmp.poji.MyParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;


@Controller
public class TestController
{

    @Autowired
    ServletContext servletContext;

    //重定向
    @PostMapping(value = "/test")
    public String test01()
    {
        return "redirect:https://www.baidu.com/";
    }

    //转发
    @PostMapping("/reward")
    public String test02()
    {
        return "forward:/rewardMethod";
    }

    @ResponseBody
    @RequestMapping("/rewardMethod")
    public String rewardMethod()
    {
        return "转发成功！！！";
    }

    //数据共享
    @GetMapping("/test03")
    public String test03()
    {
        servletContext.setAttribute("name", "zhangsan");
        return "forward:/test04";
    }

    @ResponseBody
    @GetMapping("/test04")
    public String test04()
    {
        return servletContext.getAttribute("name").toString();
    }

    //异常测试
    @GetMapping("/test05")
    public void test05()
    {
        throw new RuntimeException("发生异常了！！！");
    }
}
