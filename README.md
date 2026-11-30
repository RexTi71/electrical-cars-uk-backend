# electrical-cars-uk-backend
> Link do repozytorium zawierającego [frontend](https://github.com/RexTi71/electrical-cars-uk-frontend).
---
## Wymagania
- JDK 21.
- Uruchomiona baza danych `PostgreSQL` zgodna z URL zawartym w `.env.example`.  
---
## Uruchomienie lokalne
1. Zmienić nazwę pliku `.env.example` na `.env`.
2. Uruchom aplikację za pomocą wbudowanego Maven Wrapper:
    - **Windows:**
      ```bash
      .\mvnw.cmd spring-boot:run
      ```
    - **Linux / macOS:**
      ```bash
      ./mvnw spring-boot:run
      ```
3. API będzie dostępne domyślnie pod adresem `http://localhost:8080`.
---
## Najważniejsze decyzje
- **Przejście na strukturę opartą na funkcjach (feature-based)** - czyli grupowanie plików według ich funkcji, a nie tym czym są.
- **Sprawdzanie nachodzących na siebie terminów poprzez jeden `@Query`** - aby nie wykonywać w serwisie kilka zapytań i osiągnąć ten sam cel, kiedy SQL robi to lepiej.
- **Konfiguracja przez plik `.env`** - oddzielenie danych dostępowych do bazy danych od kodu źródłowego za pomocą `spring.config.import` oraz dołączenie szablonu `.env.example`.
---
## Dodatki
- Globalna obsługa wyjątków - ujednolicone odpowiedzi w formacie `ApiError` dla błędów walidacji, braku zasobu (`404`) oraz reguł domenowych rezerwacji (`400` / `403`), a także bezpieczny komunikat ogólny przy błędach `500`.
- Logowanie błędów - rejestrowanie wyjątków w centralnym handlerze zamiast rozpraszania logiki obsługi błędów po kontrolerach i serwisach.