// --- Código existente de flatpickr ---
function initDatepicker() {
    document.querySelectorAll('.js-datepicker, .js-timepicker, .js-datetimepicker').forEach(($item) => {
        const flatpickrConfig = {
            allowInput: true,
            time_24hr: true,
            enableSeconds: true
        };
        if ($item.classList.contains('js-datepicker')) {
            flatpickrConfig.dateFormat = 'Y-m-d';
        } else if ($item.classList.contains('js-timepicker')) {
            flatpickrConfig.enableTime = true;
            flatpickrConfig.noCalendar = true;
            flatpickrConfig.dateFormat = 'H:i:S';

        } else { // datetimepicker
            flatpickrConfig.enableTime = true;
            flatpickrConfig.altInput = true;
            flatpickrConfig.altFormat = 'Y-m-d H:i:S';
            flatpickrConfig.dateFormat = 'Y-m-dTH:i:S';
            flatpickrConfig.onReady = function() {
                const id = this.input.id;
                this.input.id = null;
                this.altInput.id = id;
            };
        }
        flatpickr($item, flatpickrConfig);
    });
}
document.addEventListener('htmx:afterSwap', initDatepicker);
initDatepicker();

function openForm(formName) {
    fetch(`/personaAfectadas`)
        .then(response => response.text())
        .then(html => {
            document.getElementById("form-section").innerHTML = html;
        })
        .catch(err => console.error("Error cargando el formulario:", err));
}

function registrarPersonaAfectada() {
    const data = {
        documento: document.getElementById("documento").value,
        nombre: document.getElementById("nombre").value,
        edad: document.getElementById("edad").value,
        genero: document.getElementById("genero").value,
        telefono: document.getElementById("telefono").value,
        direccion: document.getElementById("direccion").value,
        correo: document.getElementById("correo").value,
        personaRegistradas: 1
    };

    console.log("Enviando datos:", data);

    fetch("/personaAfectadas/add/json", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    })
        .then(response => {
            if (!response.ok) throw new Error("Error en el servidor");
            return response.text();
        })
        .then(msg => alert(msg))
        .catch(err => alert("❌ Error: " + err.message));
}

    // === LOGIN Y REGISTRO CON BACKEND JAVA ===

    document.addEventListener("DOMContentLoaded", () => {
        const loginForm = document.getElementById("loginForm");
        const registerForm = document.getElementById("registerForm");

        if (loginForm) {
            loginForm.addEventListener("submit", async (e) => {
                e.preventDefault();

                const usuario = loginForm.usuario.value;
                const contrasena = loginForm.contrasena.value;
                const rol = loginForm.rol.value;

                try {
                    const response = await fetch("http://localhost:8080/usuarios/login", {
                        method: "POST",
                        headers: { "Content-Type": "application/json" },
                        body: JSON.stringify({ usuario, contrasena, rol })
                    });

                    if (response.ok) {
                        const data = await response.json();
                        localStorage.setItem("usuario", JSON.stringify(data));
                        alert("Inicio de sesión exitoso");
                        window.location.href = "panel.html"; // o el panel que tengas después del login
                    } else {
                        alert("Credenciales incorrectas");
                    }
                } catch (error) {
                    console.error("Error al conectar:", error);
                    alert("Error al conectar con el servidor.");
                }
            });
        }

        if (registerForm) {
            registerForm.addEventListener("submit", async (e) => {
                e.preventDefault();

                const newUsuario = registerForm.newUsuario.value;
                const newCorreo = registerForm.newCorreo.value;
                const newContrasena = registerForm.newContrasena.value;
                const newRol = registerForm.newRol.value;

                try {
                    const response = await fetch("http://localhost:8080/usuarios/registrar", {
                        method: "POST",
                        headers: { "Content-Type": "application/json" },
                        body: JSON.stringify({
                            usuario: newUsuario,
                            correo: newCorreo,
                            contrasena: newContrasena,
                            rol: newRol
                        })
                    });

                    if (response.ok) {
                        alert("Usuario registrado correctamente");
                        showLoginModal();
                    } else {
                        alert("Error al registrar usuario");
                    }
                } catch (error) {
                    console.error("Error al conectar:", error);
                    alert("Error al conectar con el servidor.");
                }
            });
        }
    });

