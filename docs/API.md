# API Standard

Base URL

/api/v1

---

## Success Response

{
  "code": 200,
  "message": "Success",
  "data": {}
}

---

## Error Response

{
  "code": 400,
  "message": "Validation Error",
  "errors": []
}

---

## Rules

Entity cannot be exposed.

DTO only.

Pagination mandatory.

Validation mandatory.
