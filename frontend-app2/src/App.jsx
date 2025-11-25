import { useEffect, useState } from "react";
import keycloak from "./Keycloak";

function App() {
  const [authenticated, setAuthenticated] = useState(false);

  useEffect(() => {
    keycloak.init({ onLoad: "login-required" }).then(auth => {
      setAuthenticated(auth);
      if(auth){
        fetch("http://localhost:8082/api/hello", {
          headers: { Authorization: "Bearer " + keycloak.token }
        })
        .then(res => res.text())
        .then(data => console.log(data));
      }
    });
  }, []);

  if(!authenticated) return <div>Loading...</div>;
  return <div>Welcome {keycloak.tokenParsed?.preferred_username} đến với app 2</div>;
}

export default App;