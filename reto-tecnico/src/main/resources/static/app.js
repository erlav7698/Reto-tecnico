const BASE_URL = "http://localhost:8080/api/personas";
const container = document.getElementById("personasContainer");
const searchInput = document.getElementById("searchInput");
const reloadBtn = document.getElementById("reloadBtn");
const copyBtn = document.getElementById("copyBtn");

let personas = [];

async function cargarPersonas() {
    try {
        const response = await fetch(BASE_URL);
        if (!response.ok) throw new Error("Error al obtener los datos del backend");
        personas = await response.json();
        renderizar(personas);
    } catch (error) {
        container.innerHTML = `<p style="color:red;">${error.message}</p>`;
    }
}

function renderizar(lista) {
    container.innerHTML = "";
    lista.forEach(p => {
        const card = document.createElement("div");
        card.classList.add("persona-card");
        card.innerHTML = `
            <img src="${p.foto}" alt="Foto de ${p.nombre}">
            <h3>${p.nombre}</h3>
            <p><strong>Edad:</strong> ${p.edad}</p>
            <p><strong>País:</strong> ${p.pais}</p>
            <p><strong>Email:</strong><br>${p.email}</p>
        `;
        container.appendChild(card);
    });
}

searchInput.addEventListener("input", e => {
    const term = e.target.value.toLowerCase();
    const filtradas = personas.filter(p =>
        p.nombre.toLowerCase().includes(term) ||
        p.pais.toLowerCase().includes(term)
    );
    renderizar(filtradas);
});

reloadBtn.addEventListener("click", cargarPersonas);

copyBtn.addEventListener("click", () => {
    navigator.clipboard.writeText(JSON.stringify(personas, null, 2))
        .then(() => alert("Datos copiados al portapapeles"));
});

cargarPersonas();
