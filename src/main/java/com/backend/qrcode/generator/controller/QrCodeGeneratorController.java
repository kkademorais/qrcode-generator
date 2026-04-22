package com.backend.qrcode.generator.controller;

import com.backend.qrcode.generator.dtos.QrCodeGeneratorRequest;
import com.backend.qrcode.generator.dtos.QrCodeGeneratorResponse;
import com.backend.qrcode.generator.service.QrCodeGeneratorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/qrcode")
public class QrCodeGeneratorController {

    private final QrCodeGeneratorService QrCodeGeneratorService;

    public QrCodeGeneratorController(QrCodeGeneratorService qrCodeGeneratorService){
        this.QrCodeGeneratorService = qrCodeGeneratorService;
    }


    @PostMapping
    public ResponseEntity<QrCodeGeneratorResponse> generate(@RequestBody QrCodeGeneratorRequest request){
        try{
            return ResponseEntity.ok(this.QrCodeGeneratorService.generateAndUploadQrCode(request.text()));
        } catch (Exception e){
            System.out.println(e);
            return ResponseEntity.internalServerError().build();
        }
    }

}
