import Keycloak from "keycloak-js";

let keycloakInstance = null;

export function getKeycloak() {
  if (!keycloakInstance) {
    keycloakInstance = new Keycloak({
      url: "http://localhost:8080",
      realm: "MyRealm",
      clientId: "app1-client"
    });
  }
  return keycloakInstance;
}