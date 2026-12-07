package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Ennek kiegészítése, vagy módosítása szükséges lehet, annak függvényében, hogy mi a választott technológia
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Tag(name= "Kurzusok", description="kurzusok kezelése és hallgatók kurzusokhoz rendelése")

public class CourseController {

    private final CourseService courseService;

    @GetMapping
    @Operation(summary="az összes nem archivált kurzus listázása")
    public List<CourseDTO> listAllCourses(){
    return courseService.listAllCourses();
}
    @GetMapping("/{id}")
@Operation(summary = "Egy kurzus lekérdezése azonosito alpajan")
public CourseDTO loadCourse(@PathVariable Long id){
        return courseService.loadCourse(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary="uj kurzus léterehozása")
    public CourseDTO createCourse(@Valid @RequestBody SaveCourseDTO dto){
        return courseService.createCourse(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Meglévő kurzus módosítása")
    public CourseDTO editCourse(@PathVariable Long id, @Valid @RequestBody SaveCourseDTO dto) {
        return courseService.updateCourse(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Kurzus archiválása (a rekord nem törlődik)")
    public void deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
    }

    @GetMapping("/{courseId}/students")
    @Operation(summary = "Egy kurzusra beiratkozott hallgatók listázása")
    public List<StudentDTO> listEnrolledStudents(@PathVariable Long courseId) {
        return courseService.listEnrolledStudents(courseId);
    }

    @PutMapping("/{courseId}/students/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Hallgató beiratkoztatása a kurzusra")
    public void enrollStudent(@PathVariable Long studentId, @PathVariable Long courseId) {
        courseService.enrollStudent(studentId, courseId);
    }

    @DeleteMapping("/{courseId}/students/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Hallgató leiratkoztatása a kurzusról")
    public void dropStudent(@PathVariable Long studentId, @PathVariable Long courseId) {
        courseService.dropStudent(studentId, courseId);
    }
}
