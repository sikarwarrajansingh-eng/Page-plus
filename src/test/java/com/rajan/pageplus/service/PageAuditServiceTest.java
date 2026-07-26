package com.rajan.pageplus.service;

import com.rajan.pageplus.dto.PageAuditResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PageAuditServiceTest {

    @Autowired
    private PageAuditService pageAuditService;

    @Test
    void testValidUrlAudit() throws IOException {
        String testUrl = "https://example.com";
        PageAuditResponse response = pageAuditService.auditWebsite(testUrl);

        assertNotNull(response);
        assertEquals(200, response.getStatusCode());
        assertNotNull(response.getTitle());
        assertTrue(response.getResponseTime() >= 0);
    }

    @Test
    void testInvalidUrl() {
        String invalidUrl = "htp://invalid-url-format";

        assertThrows(IllegalArgumentException.class, () -> {
            pageAuditService.auditWebsite(invalidUrl);
        });
    }

    @Test
    void testUnreachableDomain() {
        String unreachableUrl = "https://this-domain-surely-does-not-exist-123.com";

        assertThrows(IOException.class, () -> {
            pageAuditService.auditWebsite(unreachableUrl);
        });
    }
}