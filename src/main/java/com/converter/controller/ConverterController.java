package com.converter.controller;

import com.converter.service.ConverterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/jasper")
@Tag(name = "Jasper Converter", description = "Endpoints for converting Jasper files")
public class ConverterController {

    private final ConverterService converterService;

    public ConverterController(ConverterService converterService) {
        this.converterService = converterService;
    }

    @PostMapping(value = "/convert-to-jrxml", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(
            summary = "Convert .jasper to .jrxml",
            description = "Upload a compiled Jasper report (.jasper) and receive its XML source (.jrxml)",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Successfully converted",
                            content = @Content(mediaType = "application/xml")
                    ),
                    @ApiResponse(responseCode = "500", description = "Internal server error during conversion")
            }
    )
    public ResponseEntity<byte[]> convertToJrxml(
            @Parameter(description = "The .jasper file to convert")
            @RequestParam("file") MultipartFile file) {
        try {
            byte[] jrxmlContent = converterService.convertJasperToJrxml(file.getInputStream());

            String originalFilename = file.getOriginalFilename();
            String outputFilename = "converted.jrxml";
            
            if (originalFilename != null && !originalFilename.isEmpty()) {
                int lastDotIndex = originalFilename.lastIndexOf('.');
                if (lastDotIndex > 0) {
                    outputFilename = originalFilename.substring(0, lastDotIndex) + ".jrxml";
                } else {
                    outputFilename = originalFilename + ".jrxml";
                }
            }

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + outputFilename + "\"")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(jrxmlContent);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}
