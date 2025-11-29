package com.springrest.springrest.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.springrest.springrest.entity.Courses;

@Service
public class CourseServiceImpl implements CourseService {

	List<Courses> list;
	
	
	public CourseServiceImpl()
	{
		list = new ArrayList<>();
		list.add(new Courses(145, "Java Core Course", "This course contains basics of Java."));
		list.add(new Courses(146, "Python Course", "This course contains basics of Python."));
	}
	
	
	
	@Override
	public List<Courses> getCourses() {
		// TODO Auto-generated method stub
		return list;
	}



	@Override
	public Courses getCourse(long courseId) {
		
		Courses c = null;
		for(Courses course:list)
		{
			if(course.getId()==courseId)
			{
				c=course;
				break;
			}
		}
		return c;
	}



	@Override
	public Courses addCourse(Courses course) {
		
		list.add(course);
		return null;
	}

}
