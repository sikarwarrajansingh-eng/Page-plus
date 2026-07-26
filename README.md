1.markdown
# Page Pulse - Web Page Auditor

Page Pulse is a full-stack Web Page Auditor built with Spring Boot and vanilla web components. It accepts any URL, parses the HTML, and returns a detailed JSON report covering HTTP status, response time, page metadata, image accessibility checks, and word count.

## 🛠️ Setup & Local Running

1. Clone the repository:
   ```bash
   https://github.com/sikarwarrajansingh-eng/Page-plus/tree/master



2.Navigate ton project folder
cd page-plus

3.Run the appliction using Maven Wrapper
./mvnw spring-boot:run

4.Access the web interface at
http://localhost:8080.

5.API Contract
Request
• URL: /api/audit
• Method: POST / GET
• Parameter: url (String)
Response Payload (JSON)
json

{
"statusCode": 200,
"responseTime": 450,
"title": "Example Domain",
"metaDescription": "Example Description",
"h1Count": 1,
"imagesWithoutAlt": 0,
"wordCount": 250
}

6.Key Design Decisions
1.	Jsoup for Document Parsing: Selected Jsoup for robust and fast DOM querying to efficiently extract meta tags, count missing alt attributes, and measure word counts.
2.	Standardized Spring DTO Layer: Used a dedicated PageAuditResponse DTO to keep the API payload strict, maintainable, and predictable for frontend consumption.
3.	Decoupled Lightweight UI: Developed a minimalist single-page client using Vanilla JavaScript to maintain high performance without adding heavy UI framework overhead.

4. AI Usage Disclosure
ChatGPT and Gemini were utilized to quickly structure the initial Jsoup parsing methods and draft boilerplate test logic. After AI generation, I manually configured the user-agent headers, added custom execution time calculation logic, handled edge-case exceptions, and built the clean UI layout with the required footers