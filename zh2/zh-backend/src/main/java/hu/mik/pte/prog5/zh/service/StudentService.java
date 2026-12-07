package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.exception.NotFoundException;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Transactional(readOnly = true)
    public List<StudentDTO> listAllStudents() {
        return studentRepository.findAll().stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .toList();
    }

    @Transactional(readOnly = true)
    public StudentDTO loadStudent(Long id) {
        return modelMapper.map(findStudent(id), StudentDTO.class);
    }

    @Transactional
    public StudentDTO createStudent(SaveStudentDTO dto) {
        Student student = modelMapper.map(dto, Student.class);
        student.setId(null);
        return modelMapper.map(studentRepository.save(student), StudentDTO.class);
    }

    @Transactional
    public StudentDTO updateStudent(Long id, SaveStudentDTO dto) {
        Student student = findStudent(id);
        modelMapper.map(dto, student);
        student.setId(id);
        return modelMapper.map(studentRepository.save(student), StudentDTO.class);
    }

    @Transactional
    public void deleteStudent(Long id) {
        studentRepository.delete(findStudent(id));
    }

    private Student findStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("A hallgató nem található: " + id));
    }
}
