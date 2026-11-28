import React, { useRef, useEffect, useState } from "react";
import * as cocoSsd from "@tensorflow-models/coco-ssd";
import "@tensorflow/tfjs";

function Camera() {
  const videoRef = useRef(null);
  const [model, setModel] = useState(null);
  const [lastSpoken, setLastSpoken] = useState("");

  // Load AI model
  useEffect(() => {
    const loadModel = async () => {
      const loadedModel = await cocoSsd.load();
      setModel(loadedModel);
      console.log("Model Loaded");
    };
    loadModel();
  }, []);

  // Start camera automatically
  useEffect(() => {
    const startCamera = async () => {
      const stream = await navigator.mediaDevices.getUserMedia({ video: true });
      videoRef.current.srcObject = stream;
    };
    startCamera();
  }, []);

  // AUTO DETECTION LOOP
  useEffect(() => {
    if (!model) return;

    const interval = setInterval(async () => {
      if (videoRef.current) {
        const predictions = await model.detect(videoRef.current);

        if (predictions.length > 0) {
          const object = predictions[0].class;

          // Same word repeat kakunda check
          if (object !== lastSpoken) {
            setLastSpoken(object);

            // 🔊 Voice
            window.speechSynthesis.cancel();
            const speech = new SpeechSynthesisUtterance(object);
            speech.lang = "en-US";
            window.speechSynthesis.speak(speech);
          }
        }
      }
    }, 3000); // every 3 seconds detect

    return () => clearInterval(interval);
  }, [model, lastSpoken]);

  return (
    <div style={{ textAlign: "center" }}>
      <h3>Camera Running 🎥</h3>
      <video ref={videoRef} autoPlay width="300" />
    </div>
  );
}

export default Camera;