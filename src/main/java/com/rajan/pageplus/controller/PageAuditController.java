package com.rajan.pageplus.controller;

import com.rajan.pageplus.dto.PageAuditResponse;
import com.rajan.pageplus.service.PageAuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class PageAuditController {

    @Autowired
    private PageAuditService pageAuditService;

    @GetMapping("/audit")
    public PageAuditResponse audit(@RequestParam String url) throws IOException {
        return pageAuditService.auditWebsite(url);
    }
}