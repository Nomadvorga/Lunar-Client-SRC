const view = document.getElementById("view");
fetch("/__recovery/info.json").then(response => response.json()).then(info => {
  document.getElementById("bundle").textContent = `Пакет: ${info.bundle.id} · ${info.files} файлов · ${info.fixtureMode}`;
});
document.querySelectorAll("[data-route]").forEach(button => {
  button.addEventListener("click", () => view.contentWindow.__recovery.navigate(button.dataset.route));
});
document.querySelectorAll("[data-overlay]").forEach(button => {
  button.addEventListener("click", () => view.contentWindow.__recovery.overlay(button.dataset.overlay));
});
