
package com.devtrack.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.devtrack.dto.request.ProjectRequest;
import com.devtrack.dto.response.ProjectResponse;
import com.devtrack.enums.ProjectStatus;
import com.devtrack.service.ProjectService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users/{userId}/projects")
@Validated
@Tag(
    name = "Projects",
    description = "APIs for creating, retrieving, updating, deleting and filtering user projects"
)
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // 1. CREATE PROJECT
    @PostMapping
    @Operation(
        summary = "Create a project",
        description = "Creates a new project for the specified user."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Project created successfully",
            content = @Content(
                schema = @Schema(implementation = ProjectResponse.class)
            )
        ),
        @ApiResponse(responseCode = "400", description = "Invalid project request"),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ProjectResponse createProject(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Project creation details")
            @Valid @RequestBody ProjectRequest request) {

        return projectService.createProject(userId, request);
    }

    // 2. GET ALL PROJECTS
    @GetMapping
    @Operation(
        summary = "Get all projects",
        description = "Retrieves all projects belonging to the specified user."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Projects retrieved successfully",
            content = @Content(
                array = @ArraySchema(
                    schema = @Schema(implementation = ProjectResponse.class)
                )
            )
        ),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    public List<ProjectResponse> getAllProjects(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId) {

        return projectService.getAllProjects(userId);
    }

    // 3. GET PROJECT BY ID
    @GetMapping("/{projectId}")
    @Operation(
        summary = "Get project by ID",
        description = "Retrieves a specific project belonging to the specified user."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Project retrieved successfully",
            content = @Content(
                schema = @Schema(implementation = ProjectResponse.class)
            )
        ),
        @ApiResponse(responseCode = "404", description = "Project not found")
    })
    public ProjectResponse getProjectById(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Project identifier", example = "10")
            @PathVariable Long projectId) {

        return projectService.getProjectById(userId, projectId);
    }

    // 4. UPDATE PROJECT
    @PutMapping("/{projectId}")
    @Operation(
        summary = "Update a project",
        description = "Updates an existing project belonging to the specified user."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Project updated successfully",
            content = @Content(
                schema = @Schema(implementation = ProjectResponse.class)
            )
        ),
        @ApiResponse(responseCode = "400", description = "Invalid project request"),
        @ApiResponse(responseCode = "404", description = "Project not found")
    })
    public ProjectResponse updateProject(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Project identifier", example = "10")
            @PathVariable Long projectId,

            @Parameter(description = "Updated project details")
            @Valid @RequestBody ProjectRequest request) {

        return projectService.updateProject(userId, projectId, request);
    }

    // 5. DELETE PROJECT
    @DeleteMapping("/{projectId}")
    @Operation(
        summary = "Delete a project",
        description = "Deletes a project belonging to the specified user."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Project deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Project not found")
    })
    public String deleteProject(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Project identifier", example = "10")
            @PathVariable Long projectId) {

        projectService.deleteProject(userId, projectId);

        return "Project deleted successfully";
    }

    // 6. FILTER PROJECTS BY STATUS
    @GetMapping("/status/{status}")
    @Operation(
        summary = "Filter projects by status",
        description = "Retrieves projects belonging to a user filtered by project status."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Filtered projects retrieved successfully",
            content = @Content(
                array = @ArraySchema(
                    schema = @Schema(implementation = ProjectResponse.class)
                )
            )
        ),
        @ApiResponse(responseCode = "400", description = "Invalid project status")
    })
    public List<ProjectResponse> getProjectsByStatus(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Project status filter", example = "IN_PROGRESS")
            @PathVariable ProjectStatus status) {

        return projectService.getProjectsByStatus(userId, status);
    }
}
