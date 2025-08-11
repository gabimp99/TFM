package es.upm.tfm.controllers;

import es.upm.tfm.exceptions.MarkNotFoundException;
import es.upm.tfm.models.dto.MarksDTO;
import es.upm.tfm.service.MarksService;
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

import static es.upm.tfm.config.ApiConfig.MARKS_BASE_URL;

@RestController
@Validated
@RequestMapping(MARKS_BASE_URL)
public class Marks {

    private final MarksService marksService;

    @Autowired
    public Marks(MarksService marksService) {
        this.marksService = marksService;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    @Operation(summary = "Get all Marks")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "500", description = "Server Error")})
    public ResponseEntity<Page<MarksDTO>> getAllMarks(@PageableDefault(size = 50) Pageable page, @RequestParam(required = false) Long subjectId, @RequestParam(required = false) Long studentId){

        Page<MarksDTO> marksDTOs = marksService.getAllMarks(subjectId,studentId,page);
        return ResponseEntity.ok(marksDTOs);
    }

    @GetMapping(value = "/{markId}",produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    @Operation(summary = "Get Mark by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "500", description = "Server Error")})
    public ResponseEntity<MarksDTO> getMarkById(@PathVariable Long markId){

        Optional<MarksDTO> marksDTO = marksService.getMarkById(markId);
        return marksDTO.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create one Mark")
    ResponseEntity<Void> createMark(@RequestBody MarksDTO marksDTO, UriComponentsBuilder uriComponentsBuilder){

        MarksDTO savedMarkDTO = marksService.createMark(marksDTO);
        URI locationOfNewMark = uriComponentsBuilder
                .path(MARKS_BASE_URL + "/{markId}")
                .buildAndExpand(savedMarkDTO.getId())
                .toUri();
        return ResponseEntity
                .created(locationOfNewMark)
                .build();
    }

    @PutMapping
    @Operation(summary = "Update one Mark")
    ResponseEntity<Void> updateMark(@RequestBody MarksDTO marksDTO, UriComponentsBuilder uriComponentsBuilder){

        MarksDTO savedMarkDTO = null;
        try {
            savedMarkDTO = marksService.updateMarkDetails(marksDTO);
        } catch (MarkNotFoundException e) {
            throw new RuntimeException(e);
        }
        URI locationOfExistingMark = uriComponentsBuilder
                .path(MARKS_BASE_URL + "/markId")
                .buildAndExpand(savedMarkDTO.getId())
                .toUri();
        return ResponseEntity
                .created(locationOfExistingMark)
                .build();
    }

    @DeleteMapping("/{markId}")
    @Operation(summary = "Delete Mark by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "500", description = "Server Error")})
    ResponseEntity<Void> deleteMarkById(@PathVariable Long markId){

       marksService.deleteMarkById(markId);
        return ResponseEntity.ok().build();
    }
}
