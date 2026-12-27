# Student Management API

The application listens on port `8080` on all network interfaces. Once the
application is running on the EC2 instance and inbound TCP port `8080` is
allowed by its security group/firewall, use:

```text
http://32.236.188.6:8080
```

Replace the IP address if the instance's public IP changes. The SSH command
that forwards local port `5433` to PostgreSQL is a database tunnel; it does not
start or expose this web application.

## Health check

```http
GET /actuator/health
```

Full URL:

```text
http://32.236.188.6:8080/actuator/health
```

`/api/assessments/health` is not an endpoint in this application.

## Student CRUD endpoints

All student endpoints use this base path:

```text
http://32.236.188.6:8080/api/students
```

### List students

```http
GET /api/students
```

No request body. Returns `200 OK` and an array of student objects.

### Get one student

```http
GET /api/students/{id}
```

No request body. Example: `GET /api/students/1`. Returns `200 OK` with a
student object, or `404 Not Found` if the ID does not exist.

### Create a student

```http
POST /api/students
Content-Type: application/json
```

Request body:

```json
{
  "fullName": "Amal Perera",
  "email": "amal.perera@example.com",
  "course": "Computer Science",
  "yearOfStudy": 2
}
```

Returns `201 Created` with the created student, including its generated `id`
and `createdAt`. Email must be unique; a duplicate returns `409 Conflict`.

### Update a student

```http
PUT /api/students/{id}
Content-Type: application/json
```

Example: `PUT /api/students/1`. Send the complete body below (all fields are
required):

```json
{
  "fullName": "Amal Perera",
  "email": "amal.perera@example.com",
  "course": "Software Engineering",
  "yearOfStudy": 3
}
```

Returns `200 OK` with the updated student, `404 Not Found` if the ID does not
exist, or `409 Conflict` if another student already uses the email.

### Delete a student

```http
DELETE /api/students/{id}
```

Example: `DELETE /api/students/1`. No request body. Returns `204 No Content`,
or `404 Not Found` if the ID does not exist.

## Student response shape

```json
{
  "id": 1,
  "fullName": "Amal Perera",
  "email": "amal.perera@example.com",
  "course": "Computer Science",
  "yearOfStudy": 2,
  "createdAt": "2026-12-27T10:28:00"
}
```

`yearOfStudy` must be between `1` and `6`. `fullName` and `course` are
required; the email must be valid. The maximum lengths are 120 characters
for `fullName`, 150 for `email`, and 100 for `course`.
