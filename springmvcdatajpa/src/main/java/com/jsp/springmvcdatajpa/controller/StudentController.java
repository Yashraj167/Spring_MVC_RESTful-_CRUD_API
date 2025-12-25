package com.jsp.springmvcdatajpa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import com.jsp.springmvcdatajpa.model.Student;
import com.jsp.springmvcdatajpa.repository.StudentDao;

@Controller
public class StudentController {
	
	@Autowired
	private StudentDao dao;
	
	
	
	@GetMapping("/show")
	public String show()
	{
		return "student";
	}
	
	@GetMapping("/insert")
	public String showInsert()
	{
		return "insert";
	}
	
//	@PostMapping("/insertdata")
//	public ModelAndView insert(@ModelAttribute Student student)
//	{
//		dao.save(student);
//		ModelAndView mv = new ModelAndView();
//		mv.addObject(student);
//		mv.setViewName("insert");
//		
//		return mv;
//	}
	
	@PostMapping("/insertdata")
	public ModelAndView insertData(	@RequestParam String name,@RequestParam int age )
	{
		Student s = new Student(name, age);
		dao.save(s);
		ModelAndView mv = new ModelAndView();
		mv.addObject(s);
		mv.setViewName("student");
		
		return mv;
	}
	
	@GetMapping("/delete")
	public String showDelete()
	{
		return "delete";
	}
	
	@PostMapping("/deletebyid")
	public ModelAndView delete(@RequestParam String id) {
	    dao.deleteById(id); // Delete the student
	    
	    ModelAndView mv = new ModelAndView();
	    mv.addObject(id);
	    mv.setViewName("student"); // return to delete.jsp
	    
	    return mv;
	}
	
	@GetMapping("/update")
	public String showupdate()
	{
		return "update";
	}
	
	@PostMapping("/updatedata")
	public ModelAndView updatedata(@RequestParam String id,@RequestParam String name,@RequestParam int age )
	{
		Student s = new Student(name, age);
		dao.save(s);
		ModelAndView mv = new ModelAndView();
		mv.addObject(s);
		mv.setViewName("student");
		
		return mv;
	}
	
	@GetMapping("/showdata")
	public ModelAndView showData() {
	    List<Student> all = dao.findAll();
	    for (Student s : all) {
	        System.out.println(s);
	    }

	    ModelAndView mv = new ModelAndView();
	    mv.setViewName("show");          
	    mv.addObject("students", all);   
	    return mv;
	}
	
	@GetMapping("/sortby")
	public String sortBy()
	{
		return "sortby";
	}
	
	@PostMapping("/sortbymethod")
	public ModelAndView sortByName(@RequestParam String sortby,@RequestParam String order)
	{
		Sort s1 = Sort.by(sortby);
		ModelAndView mv = new ModelAndView();
		if(order.equals("asc"))
		{
			Sort asc = s1.ascending();
			List<Student> all = dao.findAll(asc);
			for(Student s:all)
				System.out.println(s);
			mv.addObject("sort", all);
			mv.setViewName("sorteddata");
		}
		else if(order.equals("desc")) {
			Sort desc = s1.descending();
			List<Student> all = dao.findAll(desc);
			for(Student s:all)
				System.out.println(s);
			mv.addObject("sort", all);
			mv.setViewName("sorteddata");
			
		}
		else
			mv.setViewName("error");
		
		return mv;
	}
	
	
	@GetMapping("/page")
	public String pagination()
	{	
		return "page";
	}
	
	@GetMapping("/page1")
	public ModelAndView pageOne(@ModelAttribute Student student)
	{
		ModelAndView mv = new ModelAndView();
		PageRequest p1 = PageRequest.of(0, 2);
		Page<Student> all = dao.findAll(p1);
		List<Student> content = all.getContent();
		for(Student d : content)
			System.out.println(d);
		mv.addObject("p1", content);
		mv.setViewName("page1");
		return mv;
	}
	
	@GetMapping("/page2")
	public ModelAndView pageTwo(@ModelAttribute Student student)
	{
		ModelAndView mv = new ModelAndView();
		PageRequest p1 = PageRequest.of(1, 2);
		Page<Student> all = dao.findAll(p1);
		List<Student> content = all.getContent();
		for(Student d : content)
			System.out.println(d);
		mv.addObject("p2", content);
		mv.setViewName("page2");
		return mv;
	}
	
	@GetMapping("/page3")
	public ModelAndView pageThree(@ModelAttribute Student student)
	{
		ModelAndView mv = new ModelAndView();
		PageRequest p1 = PageRequest.of(2, 2);
		Page<Student> all = dao.findAll(p1);
		List<Student> content = all.getContent();
		for(Student d : content)
			System.out.println(d);
		mv.addObject("p3", content);
		mv.setViewName("page3");
		return mv;
	}
	
	
	
	
	

}
