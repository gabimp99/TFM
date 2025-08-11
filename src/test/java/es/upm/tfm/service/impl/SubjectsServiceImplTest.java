package es.upm.tfm.service.impl;

import es.upm.tfm.config.TestConfig;
import es.upm.tfm.models.dto.SubjectsDTO;
import es.upm.tfm.models.model.SubjectsEntity;
import es.upm.tfm.repository.SubjectsRepository;
import es.upm.tfm.service.SubjectsService;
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
@WebMvcTest(SubjectsService.class)
@ContextConfiguration(classes = TestConfig.class)
public class SubjectsServiceImplTest {

    @Autowired
    private SubjectsService subjectsService;

    @MockBean
    private SubjectsRepository subjectsRepository;

    @Test
    void shouldReturnSubjectById() {

        Long subjectId = 1L;
        SubjectsEntity subjectsEntity = new SubjectsEntity();
        subjectsEntity.setId(subjectId);
        when(subjectsRepository.findById(subjectId)).thenReturn(Optional.of(subjectsEntity));
        Optional<SubjectsDTO> result = subjectsService.getSubjectById(subjectId);

        assertNotNull(result, "Subject should not be null");
        assertEquals(subjectId, result.get().getId(), "SubjectId should match");
    }

    @Test
    void shouldReturnNoSubjectById() {
        Long subjectId = 2L;

        Optional<SubjectsDTO> result = subjectsService.getSubjectById(subjectId);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldCreateSubject() {
        SubjectsEntity mockEntity = TestDataProvider.prepareSubjectsEntity();
        when(subjectsRepository.save(any(SubjectsEntity.class))).thenReturn(mockEntity);

        SubjectsDTO savedSubjects = subjectsService.createSubject(mock(SubjectsDTO.class));

        assertNotNull(savedSubjects, "Subjects should not be null");
    }

    @Test
    void shouldReturnAllSubjects() {
        Pageable pageable = mock(Pageable.class);
        Page<SubjectsEntity> mockPage = new PageImpl<>(Collections.singletonList(TestDataProvider.prepareSubjectsEntity()));
        when(subjectsRepository.findAll(pageable)).thenReturn(mockPage);

        Page<SubjectsDTO> resultPage = subjectsService.getAllSubjects(null, pageable);

        assertNotNull(resultPage, "Subjects should not be null");
        assertFalse(resultPage.getContent().isEmpty(), "Subjects should not be empty");
    }

    @Test
    void shouldReturnAllSubjectsByStudentId() {
        Pageable pageable = mock(Pageable.class);
        Page<SubjectsEntity> mockPage = new PageImpl<>(Collections.singletonList(TestDataProvider.prepareSubjectsEntity()));
        when(subjectsRepository.findByTeacherId(1L, pageable)).thenReturn(mockPage);

        Page<SubjectsDTO> resultPage = subjectsService.getAllSubjects(1L, pageable);

        assertNotNull(resultPage, "Subjects should not be null");
        assertFalse(resultPage.getContent().isEmpty(), "Subjects should not be empty");
    }
}
