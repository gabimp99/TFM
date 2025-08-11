package es.upm.tfm.controllers;

import es.upm.tfm.exceptions.SubjectNotFoundException;
import es.upm.tfm.models.dto.SubjectsDTO;
import es.upm.tfm.service.SubjectsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

import static es.upm.tfm.config.ApiConfig.SUBJECTS_BASE_URL;

@RestController
@Validated
@RequestMapping(SUBJECTS_BASE_URL)
public class Subjects {

    private final SubjectsService subjectsService;

    @Autowired
    public Subjects(SubjectsService subjectsService) {
        this.subjectsService = subjectsService;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    @Operation(summary = "Get all Subjects")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "500", description = "Server Error")})
    public ResponseEntity<Page<SubjectsDTO>> getAllSubjects(@PageableDefault(size = 50) Pageable page, @RequestParam(required = false) Long teacherId){

        Page<SubjectsDTO> subjectsDTOs = subjectsService.getAllSubjects(teacherId,page);
        return ResponseEntity.ok(subjectsDTOs);
    }

    @GetMapping(value = "/{subjectId}",produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    @Operation(summary = "Get Subject by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "500", description = "Server Error")})
    public ResponseEntity<SubjectsDTO> getSubjectById(@PathVariable Long subjectId){

        Optional<SubjectsDTO> subjectsDTO = subjectsService.getSubjectById(subjectId);
        return subjectsDTO.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create one Subject")
    ResponseEntity<Void> createSubject(@RequestBody SubjectsDTO subjectsDTO, UriComponentsBuilder uriComponentsBuilder){

        SubjectsDTO savedSubjectDTO = subjectsService.createSubject(subjectsDTO);
        URI locationOfNewSubject = uriComponentsBuilder
                .path(SUBJECTS_BASE_URL + "/{subjectId}")
                .buildAndExpand(savedSubjectDTO.getId())
                .toUri();
        return ResponseEntity
                .created(locationOfNewSubject)
                .build();
    }

    @PutMapping
    @Operation(summary = "Update one Subject")
    ResponseEntity<Void> updateSubject(@RequestBody SubjectsDTO subjectsDTO, UriComponentsBuilder uriComponentsBuilder){

        SubjectsDTO savedSubjectDTO = null;
        try {
            savedSubjectDTO = subjectsService.updateSubjectDetails(subjectsDTO);
        } catch (SubjectNotFoundException e) {
            throw new RuntimeException(e);
        }
        URI locationOfExistingSubject = uriComponentsBuilder
                .path(SUBJECTS_BASE_URL + "/subjectId")
                .buildAndExpand(savedSubjectDTO.getId())
                .toUri();
        return ResponseEntity
                .created(locationOfExistingSubject)
                .build();
    }

    @DeleteMapping("/{subjectId}")
    @Operation(summary = "Delete Subject by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "500", description = "Server Error")})
    ResponseEntity<Void> deleteSubjectById(@PathVariable Long subjectId){

        subjectsService.deleteSubjectById(subjectId);
        return ResponseEntity.ok().build();
    }
}
