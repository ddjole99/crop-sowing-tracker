// Permisije prijavljenog korisnika, sacuvane pri prijavi.
// Ovo samo sakriva dugmad; zabranu sprovodi backend.
export function can(permission) {
  const me = JSON.parse(localStorage.getItem("me") || "null");
  return me?.permissions?.includes(permission) ?? false;
}
