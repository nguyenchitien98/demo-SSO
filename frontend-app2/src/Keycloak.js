import Keycloak from "keycloak-js";

const keycloak = new Keycloak({
  url: "http://localhost:8080/",
  realm: "MyRealm",
  clientId: "app2-client"
});

export default keycloak;