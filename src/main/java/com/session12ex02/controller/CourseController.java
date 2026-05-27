package com.session12ex02.controller;

import com.session12ex02.model.Course;
import com.session12ex02.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private static final Logger logger = LoggerFactory.getLogger(CourseController.class);

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // GET /api/courses
    @GetMapping
    public ResponseEntity<?> getAllCourses() {
        logger.info("Request đến method getAllCourses - endpoint GET /api/courses");

        try {
            return ResponseEntity.ok(courseService.getAllCourses());
        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại getAllCourses: {}", e.getMessage());
            throw e;
        }
    }

    // GET /api/courses/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id) {
        logger.info("Request đến method getCourseById - endpoint GET /api/courses/{}", id);

        try {
            return ResponseEntity.ok(courseService.getCourseById(id));
        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại getCourseById: {}", e.getMessage());
            throw e;
        }
    }

    // POST /api/courses
    @PostMapping
    public ResponseEntity<?> createCourse(@RequestBody Course course) {
        logger.info("Request đến method createCourse - endpoint POST /api/courses");

        try {
            if (course.getCourseName() == null || course.getCourseName().isBlank()
                    || course.getInstructor() == null || course.getInstructor().isBlank()
                    || course.getDurationHours() == null || course.getDurationHours() <= 0
                    || course.getFee() == null || course.getFee() <= 0) {
                return ResponseEntity.badRequest().body("Dữ liệu khóa học không hợp lệ");
            }

            Course createdCourse = courseService.createCourse(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCourse);
        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại createCourse: {}", e.getMessage());
            throw e;
        }
    }

    // PUT /api/courses/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(
            @PathVariable Long id,
            @RequestBody Course course
    ) {
        logger.info("Request đến method updateCourse - endpoint PUT /api/courses/{}", id);

        try {
            Course updatedCourse = courseService.updateCourse(id, course);
            return ResponseEntity.ok(updatedCourse);
        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại updateCourse: {}", e.getMessage());
            throw e;
        }
    }

    // DELETE /api/courses/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        logger.info("Request đến method deleteCourse - endpoint DELETE /api/courses/{}", id);

        try {
            courseService.deleteCourse(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại deleteCourse: {}", e.getMessage());
            throw e;
        }
    }
}
