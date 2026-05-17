document.getElementById("loginForm")
.addEventListener("submit",
async function(e){

    e.preventDefault();

    const user = {

        email:
        document.getElementById("email").value,

        password:
        document.getElementById("password").value
    };

    try {

        const response = await fetch(
            "http://localhost:8080/login",
            {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(user)
            }
        );

        const data = await response.text();

        if(data === "Login Successful") {

            alert(data);

            window.location.href =
                "dashboard.html";

        } else {

            alert(data);
        }

    } catch(error) {

        console.log(error);

        alert("Error connecting to backend");
    }

});