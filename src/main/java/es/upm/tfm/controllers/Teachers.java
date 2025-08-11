package es.upm.tfm.controllers;

import es.upm.tfm.exceptions.TeacherNotFoundException;
import es.upm.tfm.models.dto.TeachersDTO;
import es.upm.tfm.service.TeachersService;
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

import static es.upm.tfm.config.ApiConfig.TEACHERS_BASE_URL;

@RestController
@Validated
@RequestMapping(TEACHERS_BASE_URL)
public class Teachers {

    private final TeachersService teachersService;

    @Autowired
    public Teachers(TeachersService teachersService) {
        this.teachersService = teachersService;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    @Operation(summary = "Get all Teachers")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "500", description = "Server Error")})
    public ResponseEntity<Page<TeachersDTO>> getAllTeachers(@PageableDefault(size = 50) Pageable page){

        Page<TeachersDTO> teachersDTOs = teachersService.getAllTeachers(page);
        return ResponseEntity.ok(teachersDTOs);
    }

    @GetMapping(value = "/{teacherId}",produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    @Operation(summary = "Get Teacher by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "500", description = "Server Error")})
    public ResponseEntity<TeachersDTO> getTeacherById(@PathVariable Long teacherId){

        Optional<TeachersDTO> teachersDTO = teachersService.getTeacherById(teacherId);
        return teachersDTO.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create one Teacher")
    ResponseEntity<Void> createTeacher(@RequestBody TeachersDTO teachersDTO, UriComponentsBuilder uriComponentsBuilder){

        TeachersDTO savedTeacherDTO = teachersService.createTeacher(teachersDTO);
        URI locationOfNewTeacher = uriComponentsBuilder
                .path(TEACHERS_BASE_URL + "/{teacherId}")
                .buildAndExpand(savedTeacherDTO.getId())
                .toUri();
        return ResponseEntity
                .created(locationOfNewTeacher)
                .build();
    }

    @PutMapping
    @Operation(summary = "Update one Teacher")
    ResponseEntity<Void> updateTeacher(@RequestBody TeachersDTO teachersDTO, UriComponentsBuilder uriComponentsBuilder){

        TeachersDTO savedTeacherDTO = null;
        try {
            savedTeacherDTO = teachersService.updateTeacherDetails(teachersDTO);
        } catch (TeacherNotFoundException e) {
            throw new RuntimeException(e);
        }
        URI locationOfExistingTeacher = uriComponentsBuilder
                .path(TEACHERS_BASE_URL + "/teacherId")
                .buildAndExpand(savedTeacherDTO.getId())
                .toUri();
        return ResponseEntity
                .created(locationOfExistingTeacher)
                .build();
    }

    @DeleteMapping("/{teacherId}")
    @Operation(summary = "Delete Teacher by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "500", description = "Server Error")})
    ResponseEntity<Void> deleteTeacherById(@PathVariable Long teacherId){

        teachersService.deleteTeacherById(teacherId);
        return ResponseEntity.ok().build();
    }
}
