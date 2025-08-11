package es.upm.tfm.service.impl;

import es.upm.tfm.config.TestConfig;
import es.upm.tfm.models.dto.MarksDTO;
import es.upm.tfm.models.model.MarksEntity;
import es.upm.tfm.repository.MarksRepository;
import es.upm.tfm.service.MarksService;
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
@WebMvcTest(MarksService.class)
@ContextConfiguration(classes = TestConfig.class)
public class MarksServiceImplTest {

    @Autowired
    private MarksService marksService;

    @MockBean
    private MarksRepository marksRepository;

    @Test
    void shouldReturnMarkById() {

        Long markId = 1L;
        MarksEntity mockEntity = new MarksEntity();
        mockEntity.setId(markId);
        when(marksRepository.findById(markId)).thenReturn(Optional.of(mockEntity));
        Optional<MarksDTO> result = marksService.getMarkById(markId);

        assertNotNull(result, "Mark should not be null");
        assertEquals(markId, result.get().getId(), "MarkId should match");
    }

    @Test
    void shouldReturnNoMarkById() {
        Long markId = 2L;

        Optional<MarksDTO> result = marksService.getMarkById(markId);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldCreateMark() {
        MarksEntity mockEntity = TestDataProvider.prepareMarksEntity();
        when(marksRepository.save(any(MarksEntity.class))).thenReturn(mockEntity);

        MarksDTO savedMarks = marksService.createMark(mock(MarksDTO.class));

        assertNotNull(savedMarks, "Marks should not be null");
    }

    @Test
    void shouldReturnAllMarks() {
        Pageable pageable = mock(Pageable.class);
        Page<MarksEntity> mockPage = new PageImpl<>(Collections.singletonList(TestDataProvider.prepareMarksEntity()));
        when(marksRepository.findAll(pageable)).thenReturn(mockPage);

        Page<MarksDTO> resultPage = marksService.getAllMarks(null, null, pageable);

        assertNotNull(resultPage, "Marks should not be null");
        assertFalse(resultPage.getContent().isEmpty(), "Marks should not be empty");
    }

    @Test
    void shouldReturnAllMarksByStudentId() {
        Pageable pageable = mock(Pageable.class);
        Page<MarksEntity> mockPage = new PageImpl<>(Collections.singletonList(TestDataProvider.prepareMarksEntity()));
        when(marksRepository.findByStudentId(1L, pageable)).thenReturn(mockPage);

        Page<MarksDTO> resultPage = marksService.getAllMarks(null, 1L, pageable);

        assertNotNull(resultPage, "Marks should not be null");
        assertFalse(resultPage.getContent().isEmpty(), "Marks should not be empty");
    }

    @Test
    void shouldReturnAllMarksBySubjectsId() {
        Pageable pageable = mock(Pageable.class);
        Page<MarksEntity> mockPage = new PageImpl<>(Collections.singletonList(TestDataProvider.prepareMarksEntity()));
        when(marksRepository.findBySubjectId(1L, pageable)).thenReturn(mockPage);

        Page<MarksDTO> resultPage = marksService.getAllMarks(1L, null, pageable);

        assertNotNull(resultPage, "Marks should not be null");
        assertFalse(resultPage.getContent().isEmpty(), "Marks should not be empty");
    }
}
