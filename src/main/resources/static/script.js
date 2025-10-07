document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("form-animal");
    const tablaBody = document.getElementById("tabla-body");
    const mensaje = document.getElementById("mensaje");
    const limpiarBtn = document.getElementById("limpiar");

    const API_URL = "http://localhost:8084/api/animales";

    // Cargar lista de animales al iniciar
    listarAnimales();

    form.addEventListener("submit", async (e) => {
        e.preventDefault();

        const animal = {
            nombre: document.getElementById("nombre").value,
            especie: document.getElementById("especie").value,
            raza: document.getElementById("raza").value,
            edad: parseInt(document.getElementById("edad").value),
            sexo: document.getElementById("sexo").value,
            fechaIngreso: document.getElementById("fechaIngreso").value,
            estado: document.getElementById("estado").value
        };

        try {
            const response = await fetch(API_URL, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(animal)
            });

            if (response.ok) {
                mensaje.textContent = "Animal registrado correctamente.";
                mensaje.style.color = "green";
                form.reset();
                listarAnimales();
            } else {
                mensaje.textContent = "Error al registrar el animal.";
                mensaje.style.color = "red";
            }
        } catch (error) {
            mensaje.textContent = "Error de conexión con el servidor.";
            mensaje.style.color = "red";
            console.error(error);
        }
    });

    limpiarBtn.addEventListener("click", () => {
        form.reset();
        mensaje.textContent = "";
    });

    async function listarAnimales() {
        try {
            const res = await fetch(API_URL);
            const data = await res.json();

            tablaBody.innerHTML = "";
            data.forEach(a => {
                const fila = document.createElement("tr");
                fila.innerHTML = `
                    <td>${a.nombre}</td>
                    <td>${a.especie}</td>
                    <td>${a.raza}</td>
                    <td>${a.edad}</td>
                    <td>${a.sexo}</td>
                    <td>${a.fechaIngreso}</td>
                    <td>${a.estado}</td>
                `;
                tablaBody.appendChild(fila);
            });
        } catch (error) {
            console.error("Error al cargar animales:", error);
        }
    }
});
