# electrical-cars-uk-backend
> Link do repozytorium zawierającego [frontend](https://github.com/RexTi71/electrical-cars-uk-frontend).
---
## Wymagania
- JDK 21.
- Uruchomiona baza danych `PostgreSQL` zgodna z URL zawartym w `.env.example`.  
---
## Uruchomienie lokalne
1. Zmień nazwę pliku `.env.example` na `.env`.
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
- **Przejście na strukturę opartą na funkcjach (feature-based)** - czyli grupowanie plików według ich funkcji, a nie według typu.
- **Sprawdzanie nachodzących na siebie terminów poprzez jeden `@Query`** - aby nie wykonywać w serwisie kilka zapytań i osiągnąć ten sam cel, kiedy SQL robi to lepiej.
- **Konfiguracja przez plik `.env`** - oddzielenie danych dostępowych do bazy danych od kodu źródłowego za pomocą `spring.config.import` oraz dołączenie szablonu `.env.example`.
---
## Dodatki
- **Globalna obsługa wyjątków** - ujednolicone odpowiedzi w formacie `ApiError` dla błędów walidacji, braku zasobu (`404`) oraz reguł domenowych rezerwacji (`400` / `403`), a także bezpieczny komunikat ogólny przy błędach `500`.
- **Logowanie błędów** - rejestrowanie wyjątków w centralnym handlerze zamiast rozpraszania logiki obsługi błędów po kontrolerach i serwisach.
- **Automatyczne testy (CI) na GitHub.**
---
## Testy
Testy napisałem dla klas z logiką, w której błąd jest łatwy do przeoczenia lub kosztowny. Pominąłem klasy bez logiki, np. kontrolery i DTO.
- **Kalkulator idealnego okna ładowania:** błąd w obliczeniach nie pokaże się jako zwykły wyjątek, więc trzeba się upewnić, że wynik jest poprawny.
- **Serwis rezerwacji:** to główna domena aplikacji, chciałem mieć pewność, że wykonuje swoje zadanie poprawnie.
- **Serwis energy mix:** opiera się na zewnętrznym API, nad którym nie mam kontroli. Sprawdzam, że zwraca dane dla właściwych trzech dni (w strefie UK) i że brak danych kończy się jasnym błędem, a nie błędnym wynikiem.