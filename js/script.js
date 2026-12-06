import { createApp, ref, onMounted } from "https://unpkg.com/vue@3/dist/vue.esm-browser.js";

const API_URL = "http://localhost:8080/api/products";

createApp({
  setup() {
    const termekLista = ref([]);
    const hibaUzenet = ref("");

    async function betoltiATermekeket() {
      try {
        const valasz = await fetch(API_URL);
        if (!valasz.ok) {
          throw new Error(`HTTP hiba: ${valasz.status}`);
        }
        termekLista.value = await valasz.json();
      } catch (hiba) {
        console.error("Hiba a termékek betöltésekor:", hiba);
        hibaUzenet.value = "A katalógus jelenleg nem érhető el.";
      }
    }

    function formazArat(arErtek) {
      return Number(arErtek).toLocaleString("hu-HU");
    }

    onMounted(() => {
      betoltiATermekeket();
    });

    return {
      termekLista,
      hibaUzenet,
      formazArat
    };
  }
}).mount(".termek-szekcio");