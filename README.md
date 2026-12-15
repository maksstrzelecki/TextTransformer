# TextTransformer
Dla osób pracujących z danymi tekstowymi nasza aplikacja Text Transformer umożliwi transformacje danych tekstowych (np. zmiana wielkości liter, eliminacja duplikatów, itd.). Aplikacja będzie dostępna poprzez GUI a także zdalne API dzięki czemu będzie można ją zintegrować z istniejącymi narzędziami.

## REST API

Uruchom aplikację poleceniem `mvn spring-boot:run`. Wyślij tekst i nazwy
transformacji jako JSON na `POST /transform`.

```bash
curl -X POST http://localhost:8080/transform \
  -H 'Content-Type: application/json' \
  --data '{"text":"Cześć","transforms":["upper"]}'
```

Odpowiedź HTTP 200:

```json
{"text":"CZEŚĆ"}
```

Endpoint przekazuje tablicę `transforms` do istniejącego mechanizmu transformacji
w kolejności podanej w żądaniu. Obecna implementacja zamienia tekst na wielkie
litery niezależnie od zawartości tablicy. Brak pola `text` lub `transforms`
skutkuje odpowiedzią HTTP 400.
