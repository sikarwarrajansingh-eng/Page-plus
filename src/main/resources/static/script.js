async function auditWebsite() {

    const url = document.getElementById("url").value;

    if (url.trim() === "") {
        alert("Please enter a website URL");
        return;
    }

    try {

        const response = await fetch(`/api/audit?url=${encodeURIComponent(url)}`);

        const data = await response.json();

        document.getElementById("result").innerHTML = `
            <h3>Audit Report</h3>

            <p><b>Status Code:</b> ${data.statusCode}</p>
            <p><b>Response Time:</b> ${data.responseTime} ms</p>
            <p><b>Title:</b> ${data.title}</p>
            <p><b>Meta Description:</b> ${data.metaDescription}</p>
            <p><b>H1 Count:</b> ${data.h1Count}</p>
            <p><b>Images Without Alt:</b> ${data.imagesWithoutAlt}</p>
            <p><b>Word Count:</b> ${data.wordCount}</p>
        `;

    } catch (error) {

        document.getElementById("result").innerHTML =
            "<h3 style='color:red'>Unable to analyze the website.</h3>";
    }
}