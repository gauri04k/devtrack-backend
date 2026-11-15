
package com.devtrack.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devtrack.dto.request.SkillRequest;
import com.devtrack.dto.response.SkillResponse;
import com.devtrack.enums.SkillStatus;
import com.devtrack.service.SkillService;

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
@RequestMapping("/api/users/{userId}/skills")
@Validated
@Tag(
    name = "Skills",
    description = "APIs for creating, retrieving, updating, deleting and filtering user skills"
)
public class SkillController {

    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    // 1. CREATE SKILL
    @PostMapping
    @Operation(
        summary = "Create a skill",
        description = "Adds a new skill to the specified user's skill tracking list."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Skill created successfully",
            content = @Content(
                schema = @Schema(implementation = SkillResponse.class)
            )
        ),
        @ApiResponse(responseCode = "400", description = "Invalid skill request"),
        @ApiResponse(responseCode = "404", description = "User not found"),
        @ApiResponse(responseCode = "409", description = "Skill already exists")
    })
    public SkillResponse createSkill(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Skill creation details")
            @Valid @RequestBody SkillRequest request) {

        return skillService.createSkill(userId, request);
    }

    // 2. GET ALL SKILLS
    @GetMapping
    @Operation(
        summary = "Get all skills",
        description = "Retrieves all skills associated with the specified user."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Skills retrieved successfully",
            content = @Content(
                array = @ArraySchema(
                    schema = @Schema(implementation = SkillResponse.class)
                )
            )
        ),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    public List<SkillResponse> getAllSkills(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId) {

        return skillService.getAllSkills(userId);
    }

    // 3. GET SKILL BY ID
    @GetMapping("/{skillId}")
    @Operation(
        summary = "Get skill by ID",
        description = "Retrieves a specific skill belonging to the specified user."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Skill retrieved successfully",
            content = @Content(
                schema = @Schema(implementation = SkillResponse.class)
            )
        ),
        @ApiResponse(responseCode = "404", description = "Skill not found")
    })
    public SkillResponse getSkillById(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Skill identifier", example = "10")
            @PathVariable Long skillId) {

        return skillService.getSkillById(userId, skillId);
    }

    // 4. UPDATE SKILL
    @PutMapping("/{skillId}")
    @Operation(
        summary = "Update a skill",
        description = "Updates the details of an existing skill belonging to the specified user."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Skill updated successfully",
            content = @Content(
                schema = @Schema(implementation = SkillResponse.class)
            )
        ),
        @ApiResponse(responseCode = "400", description = "Invalid skill request"),
        @ApiResponse(responseCode = "404", description = "Skill not found"),
        @ApiResponse(responseCode = "409", description = "Duplicate skill")
    })
    public SkillResponse updateSkill(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Skill identifier", example = "10")
            @PathVariable Long skillId,

            @Parameter(description = "Updated skill details")
            @Valid @RequestBody SkillRequest request) {

        return skillService.updateSkill(userId, skillId, request);
    }

    // 5. DELETE SKILL
    @DeleteMapping("/{skillId}")
    @Operation(
        summary = "Delete a skill",
        description = "Deletes a specific skill from the user's skill tracking list."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Skill deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Skill not found")
    })
    public String deleteSkill(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(description = "Skill identifier", example = "10")
            @PathVariable Long skillId) {

        skillService.deleteSkill(userId, skillId);

        return "Skill deleted successfully";
    }

    // 6. FILTER SKILLS BY STATUS
    @GetMapping("/status/{status}")
    @Operation(
        summary = "Filter skills by status",
        description = "Retrieves the user's skills filtered by their current skill status."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Filtered skills retrieved successfully",
            content = @Content(
                array = @ArraySchema(
                    schema = @Schema(implementation = SkillResponse.class)
                )
            )
        ),
        @ApiResponse(responseCode = "400", description = "Invalid skill status")
    })
    public List<SkillResponse> getSkillsByStatus(

            @Parameter(description = "User identifier", example = "1")
            @PathVariable Long userId,

            @Parameter(
                description = "Skill status filter",
                example = "LEARNING"
            )
            @PathVariable SkillStatus status) {

        return skillService.getSkillsByStatus(userId, status);
    }
}
