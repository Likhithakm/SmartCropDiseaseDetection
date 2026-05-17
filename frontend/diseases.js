fetch("http://localhost:8080/diseases")

.then(response => response.json())

.then(data => {

    let output = "";

    data.forEach(disease => {

        output += `

        <div class="card">

            <h2>${disease.cropName}</h2>

            <p><b>Disease:</b> ${disease.diseaseName}</p>

            <p><b>Symptoms:</b> ${disease.symptoms}</p>

            <p><b>Solution:</b> ${disease.solution}</p>

        </div>

        `;

    });

    document.getElementById("diseaseList").innerHTML = output;

});