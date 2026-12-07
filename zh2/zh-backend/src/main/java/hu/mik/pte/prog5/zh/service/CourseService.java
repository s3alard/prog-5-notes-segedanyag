package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.exception.NotFoundException;
import hu.mik.pte.prog5.zh.repository.CourseRepository;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Transactional(readOnly = true)
    public List<CourseDTO> listAllCourses() {
        return courseRepository.findAllByArchivedFalse().stream()
                .map(course -> modelMapper.map(course, CourseDTO.class))
                .toList();
    }

    @Transactional(readOnly = true)
    public CourseDTO loadCourse(Long id) {
        return modelMapper.map(findCourse(id), CourseDTO.class);
    }

    @Transactional
    public CourseDTO createCourse(SaveCourseDTO dto) {
        Course course = modelMapper.map(dto, Course.class);
        course.setId(null);
        if (course.getArchived() == null) {
            course.setArchived(false);
        }
        return modelMapper.map(courseRepository.save(course), CourseDTO.class);
    }

    @Transactional
    public CourseDTO updateCourse(Long id, SaveCourseDTO dto) {
        Course course = findCourse(id);
        modelMapper.map(dto, course);
        course.setId(id);
        if (course.getArchived() == null) {
            course.setArchived(false);
        }
        return modelMapper.map(courseRepository.save(course), CourseDTO.class);
    }

    @Transactional
    public void deleteCourse(Long id) {
        Course course = findCourse(id);
        course.setArchived(true);
        courseRepository.save(course);
    }
    @Transactional(readOnly = true)
    public List<StudentDTO> listEnrolledStudents(Long courseId) {
        return findCourse(courseId).getStudents().stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .toList();
    }

    @Transactional
    public void enrollStudent(Long studentId, Long courseId) {
        Course course = findCourse(courseId);
        Student student = findStudent(studentId);
        course.getStudents().add(student);
        courseRepository.save(course);
    }

    @Transactional
    public void dropStudent(Long studentId, Long courseId) {
        Course course = findCourse(courseId);
        Student student = findStudent(studentId);
        course.getStudents().remove(student);
        courseRepository.save(course);
    }


    private Course findCourse(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("A kurzus nem található: " + id));
    }

    private Student findStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("A hallgató nem található: " + id));
    }

}
