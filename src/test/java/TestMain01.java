
import com.ssmp.controller.TestController;
import com.ssmp.mapper.EmployeesMapper;
import com.ssmp.poji.Employees;
import com.ssmp.poji.EmployeesExample;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration("classpath:applicationContext.xml")
public class TestMain01
{
    @Autowired
    private TestController testController;
    @Test
    public void test01()
    {

    }
}
