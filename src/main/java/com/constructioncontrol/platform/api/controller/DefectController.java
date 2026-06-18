package com.constructioncontrol.platform.api.controller;

import com.constructioncontrol.platform.application.service.DefectService;
import com.constructioncontrol.platform.domain.defect.Defect;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/defects")
@RequiredArgsConstructor
public class DefectController {

    private final DefectService defectService;

    @PostMapping("/stage/{workStageId}")
    public ResponseEntity<Defect> createDefect(
            @PathVariable Long workStageId,
            @RequestParam String description) {
        return ResponseEntity.ok(defectService.createDefect(workStageId, description));
    }

    @PostMapping("/{defectId}/close")
    public ResponseEntity<Defect> closeDefect(@PathVariable Long defectId) {
        return ResponseEntity.ok(defectService.closeDefect(defectId));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleNotFound(IllegalArgumentException ex) {
        return ResponseEntity.status(404).body(ex.getMessage());
    }
}
