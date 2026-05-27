package com.session12ex02.service;

import com.session12ex02.exception.CourseNotFoundException;
import com.session12ex02.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CourseService {

    private static final Logger logger = LoggerFactory.getLogger(CourseService.class);

    private final List<Course> courses = new ArrayList<>();
    private final AtomicLong currentId = new AtomicLong(0);

    public CourseService() {
        courses.add(new Course(currentId.incrementAndGet(), "Java Web Service", "Nguyen Van A", 40, 3000000.0));
        courses.add(new Course(currentId.incrementAndGet(), "Spring Boot RESTful API", "Tran Van B", 35, 2500000.0));
        courses.add(new Course(currentId.incrementAndGet(), "Spring Security JWT", "Le Van C", 30, 2800000.0));
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course getCourseById(Long id) {
        return courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    logger.warn("Không tìm thấy Course với id = {}", id);
                    return new CourseNotFoundException("Không tìm thấy khóa học có id = " + id);
                });
    }

    public Course createCourse(Course course) {
        course.setId(currentId.incrementAndGet());
        courses.add(course);

        logger.info("Tạo mới khóa học thành công: {}", course);

        return course;
    }

    public Course updateCourse(Long id, Course newCourse) {
        Course oldCourse = getCourseById(id);

        oldCourse.setCourseName(newCourse.getCourseName());
        oldCourse.setInstructor(newCourse.getInstructor());
        oldCourse.setDurationHours(newCourse.getDurationHours());
        oldCourse.setFee(newCourse.getFee());

        logger.info("Cập nhật khóa học thành công với id = {}: {}", id, oldCourse);

        return oldCourse;
    }

    public void deleteCourse(Long id) {
        Course course = getCourseById(id);
        courses.remove(course);
    }
}
