const tapCountElement = document.querySelector("#tap-count");
const tapButton = document.querySelector("#tap-button");
const installButton = document.querySelector("#install-button");

const storageKey = "sampleapp.tapCount";
let tapCount = Number.parseInt(localStorage.getItem(storageKey) ?? "0", 10);
let pendingInstallPrompt = null;

function renderTapCount() {
  tapCountElement.textContent = String(tapCount);
}

tapButton.addEventListener("click", () => {
  tapCount += 1;
  localStorage.setItem(storageKey, String(tapCount));
  renderTapCount();
});

window.addEventListener("beforeinstallprompt", (event) => {
  event.preventDefault();
  pendingInstallPrompt = event;
  installButton.hidden = false;
});

installButton.addEventListener("click", async () => {
  if (!pendingInstallPrompt) return;

  pendingInstallPrompt.prompt();
  await pendingInstallPrompt.userChoice;
  pendingInstallPrompt = null;
  installButton.hidden = true;
});

window.addEventListener("appinstalled", () => {
  pendingInstallPrompt = null;
  installButton.hidden = true;
});

if ("serviceWorker" in navigator) {
  window.addEventListener("load", () => {
    navigator.serviceWorker.register("./sw.js").catch(() => {
      // The app remains usable if the browser does not allow offline caching.
    });
  });
}

renderTapCount();