
package com.devtrack.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devtrack.dto.request.NoteRequest;
import com.devtrack.dto.response.NoteResponse;
import com.devtrack.service.NoteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users/{userId}/notes")
@RequiredArgsConstructor
@Validated
@Tag(
    name = "Notes",
    description = "APIs for creating, retrieving, updating, deleting and searching user notes"
)
public class NoteController {

    private final NoteService noteService;

    @PostMapping
    @Operation(
        summary = "Create a note",
        description = "Creates a new note for the specified user."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Note created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid note request")
    })
    public ResponseEntity<NoteResponse> createNote(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Valid
            @RequestBody NoteRequest request) {

        NoteResponse response = noteService.createNote(userId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/search")
    @Operation(
        summary = "Search user notes",
        description = "Searches the specified user's notes using a keyword and returns paginated results."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Matching notes retrieved successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid search or pagination parameters")
    })
    public ResponseEntity<Page<NoteResponse>> searchNotes(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Keyword to search in notes", example = "Java")
            @RequestParam String keyword,

            @Parameter(description = "Page number, starting from 0", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Number of notes per page", example = "10")
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<NoteResponse> response =
                noteService.searchNotes(userId, keyword, pageable);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(
        summary = "Get all user notes",
        description = "Retrieves paginated notes belonging to the specified user."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Notes retrieved successfully")
    })
    public ResponseEntity<Page<NoteResponse>> getAllNotes(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Page number, starting from 0", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Number of notes per page", example = "10")
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<NoteResponse> response =
                noteService.getAllNotes(userId, pageable);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{noteId}")
    @Operation(
        summary = "Get note by ID",
        description = "Retrieves a specific note belonging to the specified user."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Note retrieved successfully"),
        @ApiResponse(responseCode = "404", description = "Note not found")
    })
    public ResponseEntity<NoteResponse> getNoteById(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Note identifier", example = "10")
            @PathVariable Long noteId) {

        NoteResponse response = noteService.getNoteById(userId, noteId);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{noteId}")
    @Operation(
        summary = "Update a note",
        description = "Updates an existing note belonging to the specified user."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Note updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid note request"),
        @ApiResponse(responseCode = "404", description = "Note not found")
    })
    public ResponseEntity<NoteResponse> updateNote(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Note identifier", example = "10")
            @PathVariable Long noteId,

            @Valid
            @RequestBody NoteRequest request) {

        NoteResponse response = noteService.updateNote(userId, noteId, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{noteId}")
    @Operation(
        summary = "Delete a note",
        description = "Permanently deletes the specified note belonging to the user."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Note deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Note not found")
    })
    public ResponseEntity<Void> deleteNote(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Note identifier", example = "10")
            @PathVariable Long noteId) {

        noteService.deleteNote(userId, noteId);

        return ResponseEntity.noContent().build();
    }
}
