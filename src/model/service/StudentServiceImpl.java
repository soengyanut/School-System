package model.service;

import mapper.StudentMapper;
import model.dto.StudentCreateDto;
import model.dto.StudentResponseDto;
import model.dto.StudentUpdateDto;
import model.entities.Student;
import model.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

public class StudentServiceImpl
        implements StudentService{
    private final StudentRepository studentRepository
            = new StudentRepository();
    private StudentMapper studentMapper = new StudentMapper();
    @Override
    public StudentResponseDto createStudent(StudentCreateDto studentCreateDto) {
        Student student = studentMapper.mapFromStudentCreateDtoToStudent(
                studentCreateDto
        );
        studentRepository.save(student);
        return studentMapper.mapFromStudentToStudentResponseDto(
                student
        );
    }

    @Override
    public void deleteStudentByUuid(String uuid) {
        Optional<Student> student = studentRepository
                .findAll().stream()
                .filter(s->s.getUuid().equals(uuid))
                .findFirst();
        if(studentRepository.deleteByUuid(student.get().getUuid())){
        }
    }

    @Override
    public StudentResponseDto updateStudentByUuid(String uuid, StudentUpdateDto studentUpdateDto) {
        Student student= studentRepository
                .findAll().stream()
                .filter(s->s.getUuid().equals(uuid))
                .findFirst().get();
        student.setProfile(studentUpdateDto.profile());
        student.setUserName(studentUpdateDto.userName());
        student.setEmail(studentUpdateDto.email());
        student.setBirthOfDate(studentUpdateDto.dateOfBirth());
        student.setCardId(studentUpdateDto.cardId().toString());
        studentRepository.updateByUuid(student);
        return studentMapper.mapFromStudentToStudentResponseDto(student);
    }

    @Override
    public StudentResponseDto searchByUuid(String uuid) {
         Optional<Student> student = studentRepository
                .findAll().stream()
                .filter(s->s.getUuid().equals(uuid))
                .findFirst();

        return studentMapper.mapFromStudentToStudentResponseDto(
                studentRepository.findByUuid(uuid)
        );
    }

    @Override
    public List<StudentResponseDto> searchStudentByName(String name) {
        return List.of();
    }

    @Override
    public List<StudentResponseDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::mapFromStudentToStudentResponseDto)
                .toList();
    }
}