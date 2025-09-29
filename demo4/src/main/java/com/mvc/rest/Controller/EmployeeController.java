package com.mvc.rest.Controller;

import com.mvc.rest.bean.Employee;
import com.mvc.rest.dao.EmployeeDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.Collection;

/**
 * @author wgd
 * date 2025-09-27 14:36:59
 * describe：
 */
@Controller
public class EmployeeController {

    @Autowired
    private EmployeeDao employeeDao;

    @GetMapping(value="/employees")
    public String geyAll(Model model){
         Collection<Employee> employees = employeeDao.getAll();
         model.addAttribute("employees", employees);
         return "employees";
    }

    @RequestMapping(value="/employee/{id}",method=RequestMethod.DELETE)
    public String delete(@PathVariable("id") Integer id){
        employeeDao.delete(id);
        return "redirect:/employees";

    }@RequestMapping(value="/employee",method=RequestMethod.POST)
    public String save(Employee employee){
        employeeDao.save(employee);
        return "redirect:/employees";

    }@RequestMapping(value="/employee/{id}",method=RequestMethod.GET)
    public String get(@PathVariable("id") Integer id,Model model){
        Employee employee = employeeDao.get(id);
        model.addAttribute("employee", employee);
        return "employee_update";
    }
    @RequestMapping(value="/employee",method=RequestMethod.PUT)
    public String update(Employee employee){
        employeeDao.save(employee);
        return "redirect:/employees";
    }

}
