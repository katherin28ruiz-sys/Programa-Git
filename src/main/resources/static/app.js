// Consulta el endpoint REST y presenta los inmuebles recibidos.
document.getElementById("cargar").addEventListener("click", async () => {
  const lista = document.getElementById("inmuebles");
  lista.innerHTML = "<li>Cargando información...</li>";
  try {
    const respuesta = await fetch("/api/inmuebles");
    if (!respuesta.ok) throw new Error("No fue posible consultar los inmuebles.");
    const inmuebles = await respuesta.json();
    lista.innerHTML = "";
    if (inmuebles.length === 0) {
      lista.innerHTML = "<li>No hay inmuebles registrados.</li>";
      return;
    }
    inmuebles.forEach((inmueble) => {
      const elemento = document.createElement("li");
      elemento.textContent = `${inmueble.direccion} — ${inmueble.tipo} — $${inmueble.canonMensual} mensual — ${inmueble.disponible ? "Disponible" : "No disponible"}`;
      lista.appendChild(elemento);
    });
  } catch (error) {
    lista.innerHTML = "";
    const elemento = document.createElement("li");
    elemento.textContent = "Error de conexión. Verifica que la aplicación Java esté ejecutándose.";
    lista.appendChild(elemento);
  }
});
