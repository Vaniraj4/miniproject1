import React from "react";
import Camera from "./Camera";

function Dashboard({ setIsLoggedIn }) {
  return (
    <div style={{ textAlign: "center", marginTop: "50px" }}>
      <h2>Object Detection 🎯</h2>

      <Camera />

      <br /><br />

      <button onClick={() => setIsLoggedIn(false)}>
        Logout
      </button>
    </div>
  );
}

export default Dashboard;