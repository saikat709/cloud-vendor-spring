### GET 
```bash
curl http://localhost:8080/api/10
```

## 1. Create (POST)

```bash
# -H "Authorization: Bearer YOUR_BEARER_TOKEN" \
curl -X POST http://localhost:8080/api/register/ \
    -H "Content-Type: application/json" \
    -d '{"email": "abnc@gnail.com", "name": "saikat", "age": 12, "gender": "MALE"}'
```

## 2. Read (GET)

```bash
curl -X GET http://localhost:8080/api/10 \
    -H "Authorization: Bearer YOUR_BEARER_TOKEN"
```

## 3. Update (PUT)

```bash
curl -X PUT https://your-api-endpoint.com/resource/RESOURCE_ID \
    -H "Authorization: Bearer YOUR_BEARER_TOKEN" \
    -H "Content-Type: application/json" \
    -d '{"key1": "updated_value1", "key2": "updated_value2"}'
```

## 4. Delete (DELETE)

```bash
curl -X DELETE https://your-api-endpoint.com/resource/RESOURCE_ID \
    -H "Authorization: Bearer YOUR_BEARER_TOKEN"
```