package com.rajan.pageplus.service;

import com.rajan.pageplus.dto.PageAuditResponse;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class PageAuditService {

    public PageAuditResponse auditWebsite(String url) throws IOException {

        PageAuditResponse response = new PageAuditResponse();

        long startTime = System.currentTimeMillis();

        Connection.Response pageResponse = Jsoup.connect(url)
                .userAgent("Mozilla/5.0")
                .timeout(10000)
                .ignoreContentType(true)
                .execute();

        long endTime = System.currentTimeMillis();

        Document document = pageResponse.parse();

        response.setStatusCode(pageResponse.statusCode());
        response.setResponseTime(endTime - startTime);
        response.setTitle(document.title());

        String metaDescription = document.select("meta[name=description]").attr("content");
        response.setMetaDescription(metaDescription);

        response.setH1Count(document.select("h1").size());

        response.setImagesWithoutAlt(document.select("img:not([alt])").size());

        String bodyText = document.body() != null ? document.body().text() : "";
        int wordCount = bodyText.isBlank() ? 0 : bodyText.split("\\s+").length;
        response.setWordCount(wordCount);

        return response;
    }
}