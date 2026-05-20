# System wykrywania zmian w pliku

## Opis projektu

Aplikacja konsolowa napisana w języku Java, której zadaniem jest sprawdzanie,
czy zawartość wskazanego pliku uległa zmianie od ostatniego uruchomienia programu.

Program nie analizuje treści pliku w sposób semantyczny (np. regexy),
lecz porównuje jego stan na podstawie hash SHA-256.

## Jak działa aplikacja

1. Program wczytuje wskazany plik (np. test.txt)
2. Oblicza jego hash SHA-256
3. Porównuje hash z poprzednio zapisanym stanem
4. Wypisuje wynik:
    - "zmieniło się" – jeśli plik został zmodyfikowany
    - "nie zmieniło się" – jeśli plik jest identyczny
5. Jeśli plik jest analizowany pierwszy raz, zapisuje jego stan

## Struktura projektu

- src/Main.java – główny kod aplikacji
- test.txt – plik wejściowy analizowany przez program
- file_state.txt – plik generowany automatycznie, przechowuje poprzedni hash

## Przykładowe uruchomienie

java Main test.txt

## Przykładowy wynik

- Pierwsze uruchomienie:
  Plik analizowany pierwszy raz.

- Kolejne uruchomienie (bez zmian):
  nie zmieniło się

- Po zmianie pliku:
  zmieniło się

## Zastosowanie w realnym świecie

- wykrywanie zmian w plikach konfiguracyjnych
- kontrola integralności danych
- systemy backupu
- monitoring zmian w dokumentach

## Wykorzystane technologie

- Java
- SHA-256 (MessageDigest)
- operacje na plikach (java.nio.file)

## Autor

[Kamil Dziedzina & Kamil Marusia]

## Data dostępu do źródeł

19.05.2026