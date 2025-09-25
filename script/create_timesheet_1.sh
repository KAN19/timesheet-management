curl -X POST http://localhost:8080/api/v1/timesheets \
  -H "Content-Type: application/json" \
  -d '{
    "workerId": 101,
    "projectId": 55,
    "workDate": "2025-09-25",
    "hours": 8.0
  }'
