package es.upm.tfm.service.impl;

import es.upm.tfm.config.TestConfig;
import es.upm.tfm.models.dto.TeachersDTO;
import es.upm.tfm.models.model.TeachersEntity;
import es.upm.tfm.service.TeachersService;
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
@WebMvcTest(TeachersService.class)
@ContextConfiguration(classes = TestConfig.class)
public class TeachersServiceImplTest {

    @Autowired
    private es.upm.tfm.service.TeachersService TeachersService;

    @MockBean
    private es.upm.tfm.repository.TeachersRepository TeachersRepository;

    @Test
    void shouldReturnTeacherById() {

        Long TeacherId = 1L;
        TeachersEntity mockEntity = new TeachersEntity();
        mockEntity.setId(TeacherId);
        when(TeachersRepository.findById(TeacherId)).thenReturn(Optional.of(mockEntity));
        Optional<TeachersDTO> result = TeachersService.getTeacherById(TeacherId);

        assertNotNull(result, "Teacher should not be null");
        assertEquals(TeacherId, result.get().getId(), "TeacherId should match");
    }

    @Test
    void shouldReturnNoTeacherById() {
        Long TeacherId = 2L;

        Optional<TeachersDTO> result = TeachersService.getTeacherById(TeacherId);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldCreateTeacher() {
        TeachersEntity mockEntity = TestDataProvider.prepareTeachersEntity();
        when(TeachersRepository.save(any(TeachersEntity.class))).thenReturn(mockEntity);

        TeachersDTO savedTeachers = TeachersService.createTeacher(mock(TeachersDTO.class));

        assertNotNull(savedTeachers, "Teachers should not be null");
    }

    @Test
    void shouldReturnAllTeachers() {
        Pageable pageable = mock(Pageable.class);
        Page<TeachersEntity> mockPage = new PageImpl<>(Collections.singletonList(TestDataProvider.prepareTeachersEntity()));
        when(TeachersRepository.findAll(pageable)).thenReturn(mockPage);

        Page<TeachersDTO> resultPage = TeachersService.getAllTeachers(pageable);

        assertNotNull(resultPage, "Teachers should not be null");
        assertFalse(resultPage.getContent().isEmpty(), "Teachers should not be empty");
    }
}
