package es.upm.tfm.controllers;

import es.upm.tfm.exceptions.StudentNotFoundException;
import es.upm.tfm.models.dto.StudentsDTO;
import es.upm.tfm.service.StudentsService;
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

import static es.upm.tfm.config.ApiConfig.STUDENTS_BASE_URL;

@RestController
@Validated
@RequestMapping(STUDENTS_BASE_URL)
public class Students {

    private final StudentsService studentsService;

    @Autowired
    public Students(StudentsService studentsService) {
        this.studentsService = studentsService;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    @Operation(summary = "Get all Students")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "500", description = "Server Error")})
    public ResponseEntity<Page<StudentsDTO>> getAllStudents(@PageableDefault(size = 50) Pageable page){

        Page<StudentsDTO> studentsDTOs = studentsService.getAllStudents(page);
        return ResponseEntity.ok(studentsDTOs);
    }

    @GetMapping(value = "/{studentId}",produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    @Operation(summary = "Get Student by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "500", description = "Server Error")})
    public ResponseEntity<StudentsDTO> getStudentById(@PathVariable Long studentId){

        Optional<StudentsDTO> studentsDTO = studentsService.getStudentById(studentId);
        return studentsDTO.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create one Student")
    ResponseEntity<Void> createStudent(@RequestBody StudentsDTO studentsDTO, UriComponentsBuilder uriComponentsBuilder){

        StudentsDTO savedStudentDTO = studentsService.createStudent(studentsDTO);
        URI locationOfNewStudent = uriComponentsBuilder
                .path(STUDENTS_BASE_URL + "/{studentId}")
                .buildAndExpand(savedStudentDTO.getId())
                .toUri();
        return ResponseEntity
                .created(locationOfNewStudent)
                .build();
    }

    @PutMapping
    @Operation(summary = "Update one Student")
    ResponseEntity<Void> updateStudent(@RequestBody StudentsDTO studentsDTO, UriComponentsBuilder uriComponentsBuilder){

        StudentsDTO savedStudentDTO = null;
        try {
            savedStudentDTO = studentsService.updateStudentDetails(studentsDTO);
        } catch (StudentNotFoundException e) {
            throw new RuntimeException(e);
        }
        URI locationOfExistingStudent = uriComponentsBuilder
                .path(STUDENTS_BASE_URL + "/studentId")
                .buildAndExpand(savedStudentDTO.getId())
                .toUri();
        return ResponseEntity
                .created(locationOfExistingStudent)
                .build();
    }

    @DeleteMapping("/{studentId}")
    @Operation(summary = "Delete Student by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "500", description = "Server Error")})
    ResponseEntity<Void> deleteStudentById(@PathVariable Long studentId){

        studentsService.deleteStudentById(studentId);
        return ResponseEntity.ok().build();
    }
}
