import { useRef, useState } from "react";

import { Alert, Button, Form } from "react-bootstrap";

const UploadForm = ({ postUploadCsvRequest }) => {

  const uploaderRef = useRef(null);
  const fileRef = useRef(null);

  const [hasError, setHasError] = useState(false);

  const submitHandler = (e) => {
    e.preventDefault();

    const formData = new FormData();
    formData.append("uploader", uploaderRef.current.value);
    formData.append("csv", fileRef.current.files[0]);

    postUploadCsvRequest(formData)
      .then(() => {
        setHasError(false);
        uploaderRef.current.value = "";
        fileRef.current.value = "";
      })
      .catch(() => {
        setHasError(true);
      })
  }

  return (
    <Form className="mt-2" onSubmit={submitHandler}>
      <h1>Upload People</h1>
      {hasError && (
        <Alert variant="danger">
          An error occurred
        </Alert>
      )}
      <Form.Group controlId="uploader">
        <Form.Label>Uploader Name</Form.Label>
        <Form.Control ref={uploaderRef} type="text" placeholder="Enter name of uploader" />
      </Form.Group>
      <Form.Group className={"mt-2"} controlId="csv">
        <Form.Label>CSV File</Form.Label>
        <Form.Control ref={fileRef} type="file" />
      </Form.Group>
      <Button className="mt-2" variant="primary" type="submit">
        Submit
      </Button>
    </Form>
  );
};

export default UploadForm;