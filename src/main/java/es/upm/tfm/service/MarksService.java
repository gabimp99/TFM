package es.upm.tfm.service;

import es.upm.tfm.exceptions.MarkNotFoundException;
import es.upm.tfm.models.dto.MarksDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface MarksService {

    Page<MarksDTO> getAllMarks(Long subjectId, Long studentId, Pageable page);

    Optional<MarksDTO> getMarkById(Long id);

    MarksDTO createMark(MarksDTO marksDTO);

    void deleteMarkById(Long id);

    MarksDTO updateMarkDetails(MarksDTO marksDTO) throws MarkNotFoundException;
}
