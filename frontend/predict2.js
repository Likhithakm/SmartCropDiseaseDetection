window.onload = function () {

    const button =
        document.getElementById("predictBtn");

    button.addEventListener(
        "click",
        async function (event) {

            // FORCE STOP REFRESH

            event.preventDefault();

            const image =
                document.getElementById("image").files[0];

            if (!image) {

                alert("Please upload image");

                return false;
            }

            const formData = new FormData();

            formData.append("image", image);

            try {

                const response = await fetch(
                    "http://localhost:8080/predict",
                    {
                        method: "POST",
                        body: formData
                    }
                );

                const result =
                    await response.text();

                document.getElementById("result")
                    .innerText = result;

            } catch (error) {

                console.log(error);

                document.getElementById("result")
                    .innerText =
                    "Prediction Failed";
            }

            return false;
        }
    );
};
