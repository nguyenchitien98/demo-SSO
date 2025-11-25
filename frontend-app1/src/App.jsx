import { useEffect, useState } from "react";
import { getKeycloak } from "./Keycloak";

function App() {
  const [authenticated, setAuthenticated] = useState(false);
  const keycloak = getKeycloak(); // lấy instance duy nhất

  useEffect(() => {
    keycloak.init({ onLoad: "login-required" }).then(auth => {
      setAuthenticated(auth);

      keycloak.onTokenExpired = () => {
        keycloak.updateToken(30).then(refreshed => {
          if (refreshed) console.log("Token refreshed");
        });
      };

      if (auth) {
        fetch("http://localhost:8081/api/hello", {
          headers: { Authorization: "Bearer " + keycloak.token }
        })
          .then(res => {
            if (!res.ok) throw new Error("HTTP error " + res.status);
            return res.text();
          })
          .then(data => console.log("API response:", data))
          .catch(err => console.error("API fetch error:", err));
      }
    });
  }, []); // [] đảm bảo chạy 1 lần khi mount

  if (!authenticated) return <div>Loading...</div>;
  return <div>
    Welcome {keycloak.tokenParsed?.preferred_username} đến với app 1
  </div>;
}

export default App;