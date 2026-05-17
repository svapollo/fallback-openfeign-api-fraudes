
### Iniciar APIs mockadas com WireMock
Sanctions (porta 3001):
```bash
MSYS_NO_PATHCONV=1 docker run --rm -p 3001:8080 \
  -v "$(pwd -W)/local/wiremock:/home/wiremock" \
  wiremock/wiremock:2.35.0 --verbose
```

AML (porta 3002):
```bash
MSYS_NO_PATHCONV=1 docker run --rm -p 3002:8080 \
  -v "$(pwd -W)/local/wiremock:/home/wiremock" \
  wiremock/wiremock:2.35.0 --verbose
```

### Inicie a aplicação
```bash
./gradlew bootRun
```

### Teste a aplicação com as requisições abaixo:

- Criar company com sucesso e sem restrições:
```bash
curl -i -X POST http://localhost:8080/companies \
  -H "Content-Type: application/json" \
  -d '{"name":"ACME Ltd.","registrationNumber":"12.345.678/0001-99"}'
```
- Ver company depois:
```bash
curl -i http://localhost:8080/companies/{id}
```

- Criar company com sucesso e com restrições:
```bash
curl -i -X POST http://localhost:8080/companies \
  -H "Content-Type: application/json" \
  -d '{"name":"ACME Ltd.","registrationNumber":"12.345.678/0001-88"}'
```
- Ver company depois:
```bash
curl -i http://localhost:8080/companies/{id}
```

- Fallback ao tentar criar company com falha na API de Sanctions:
```bash
curl -i -X POST http://localhost:8080/companies \
  -H "Content-Type: application/json" \
  -d '{"name":"ACME Ltd.","registrationNumber":"12.345.678/0001-55"}'
```
- Ver company depois:
```bash
curl -i http://localhost:8080/companies/{id}
```




