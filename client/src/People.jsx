import { Stack } from "react-bootstrap";
import { isEmpty } from "lodash";

import Person from "./Person.jsx";

const People = ({ uploadResult }) => {

  return (
    <>
      <h1>People</h1>
      {isEmpty(uploadResult?.people) ? (
        <p>No People Yet</p>
      ) : (
        <Stack gap={2}>
          <p>{`Uploader: ${uploadResult.uploader}`}</p>
          <p>{`Count: ${uploadResult.count}`}</p>
          {uploadResult.people.map(p => (
            <Person key={p.email} person={p} />
          ))}
        </Stack>
      )}
    </>
  )
};

export default People;