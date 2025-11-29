package com.springrest.springrest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springrest.springrest.entity.Courses;
import com.springrest.springrest.services.CourseService;

import java.util.List;


@RestController
public class MyController {
	
	@Autowired
	private CourseService courseservice;
	
	//@GetMapping("/home")
	//public String home() {
		
	//	return "this is home page";
	//}
	
	
	//get the courses
	
	@GetMapping("/courses")
	public List<Courses> getCourses()
	{
		return this.courseservice.getCourses();
	}
	
	@GetMapping("/courses/{courseId}")
	public Courses getCourse(@PathVariable String courseId)
	{
		return this.courseservice.getCourse(Long.parseLong(courseId));
	}
	
	@PostMapping("/courses")
	public Courses addCourse(@RequestBody Courses course)
	{
		return this.courseservice.addCourse(course);
	}

}
