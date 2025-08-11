package es.upm.tfm.service.impl;

import es.upm.tfm.config.TestConfig;
import es.upm.tfm.models.dto.StudentsDTO;
import es.upm.tfm.models.model.StudentsEntity;
import es.upm.tfm.repository.StudentsRepository;
import es.upm.tfm.service.StudentsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ActiveProfiles("localtest")
@Import(TestConfig.class)
@ExtendWith(SpringExtension.class)
@WebMvcTest(StudentsService.class)
@ContextConfiguration(classes = TestConfig.class)
public class StudentsServiceImplTest {

    @Autowired
    private StudentsService StudentsService;

    @MockBean
    private StudentsRepository StudentsRepository;

    @Test
    void shouldReturnStudentById() {

        Long StudentId = 1L;
        StudentsEntity mockEntity = new StudentsEntity();
        mockEntity.setId(StudentId);
        when(StudentsRepository.findById(StudentId)).thenReturn(Optional.of(mockEntity));
        Optional<StudentsDTO> result = StudentsService.getStudentById(StudentId);

        assertNotNull(result, "Student should not be null");
        assertEquals(StudentId, result.get().getId(), "StudentId should match");
    }

    @Test
    void shouldReturnNoStudentById() {
        Long StudentId = 2L;

        Optional<StudentsDTO> result = StudentsService.getStudentById(StudentId);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldCreateStudent() {
        StudentsEntity mockEntity = TestDataProvider.prepareStudentsEntity();
        when(StudentsRepository.save(any(StudentsEntity.class))).thenReturn(mockEntity);

        StudentsDTO savedStudents = StudentsService.createStudent(mock(StudentsDTO.class));

        assertNotNull(savedStudents, "Students should not be null");
    }

    @Test
    void shouldReturnAllStudents() {
        Pageable pageable = mock(Pageable.class);
        Page<StudentsEntity> mockPage = new PageImpl<>(Collections.singletonList(TestDataProvider.prepareStudentsEntity()));
        when(StudentsRepository.findAll(pageable)).thenReturn(mockPage);

        Page<StudentsDTO> resultPage = StudentsService.getAllStudents(pageable);

        assertNotNull(resultPage, "Students should not be null");
        assertFalse(resultPage.getContent().isEmpty(), "Students should not be empty");
    }
}
