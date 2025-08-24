package com.adrianokms.qrcode.controller;

import com.adrianokms.qrcode.service.QrCodeService;
import com.google.zxing.WriterException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/qrcode")
public class QrCodeController {

    private final QrCodeService qrCodeService;

    public QrCodeController (QrCodeService qrCodeService){
        this.qrCodeService =  qrCodeService;
    }

    @GetMapping
    public String generateQRCode(@RequestParam String content) throws WriterException, IOException {
        return qrCodeService.generateAndUploadQRCode(content);
    }
}
