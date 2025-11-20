import { useState } from "react";

import { Container } from "react-bootstrap";
import axios from "axios";
import UploadForm from "./UploadForm.jsx";
import People from "./People.jsx";

const App = () => {

  const [uploadResult, setUploadResult] = useState({})

  const postUploadCsvRequest = (formData) => axios({
    method: "POST",
    url: "http://localhost:8080/people/uploadcsv",
    data: formData,
    headers: {
      "Content-Type": "multipart/form-data", // With axios, this header is automatic if formData is a FormData object
    }
  }).then(({ data }) => setUploadResult(data));


  return (
    <Container>
      <UploadForm postUploadCsvRequest={postUploadCsvRequest} />
      <People uploadResult={uploadResult} />
    </Container>
  );
};

export default App;
