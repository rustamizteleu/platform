package com.constructioncontrol.platform.api.controller;

import com.constructioncontrol.platform.application.service.AvrService;
import com.constructioncontrol.platform.domain.avr.Avr;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/avr")
@RequiredArgsConstructor
public class AvrController {

    private final AvrService avrService;

    @PostMapping("/{id}/sign")
    public ResponseEntity<Avr> signAvr(@PathVariable Long id) {
        Avr signed = avrService.signAvr(id);
        return ResponseEntity.ok(signed);
    }


    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleIllegalState(IllegalStateException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}
