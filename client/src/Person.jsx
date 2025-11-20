import { Card } from "react-bootstrap";

const Person = ({ person }) => {

  return (
    <Card className="p-2">
      <p>Name: {person.name}</p>
      <p>Email: {person.email}</p>
      <p>Date of Birth: {person.dateOfBirth}</p>
    </Card>
  );
};

export default Person;