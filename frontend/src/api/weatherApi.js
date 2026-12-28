import http from "./http";

export function getWeather(lat, lon) {
  // baseURL je već .../api, zato ovde ide samo "/weather"
  return http.get("/weather", {
    params: { lat, lon }
  });
}
