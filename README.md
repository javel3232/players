# Player Management System

Sistema de gestión de jugadores y equipos implementado con arquitectura hexagonal.

## Arquitectura

### Principios SOLID aplicados:
- **S**: Cada clase tiene una responsabilidad única
- **O**: Abierto para extensión, cerrado para modificación
- **L**: Los adaptadores pueden sustituir las interfaces sin alterar el comportamiento
- **I**: Interfaces segregadas por dominio (PlayerRepository, TeamRepository)
- **D**: Dependencias invertidas usando puertos y adaptadores

### Estructura:
```
├── domain/
│   ├── model/          # Entidades de dominio
│   └── port/           # Puertos (interfaces)
├── application/
│   └── usecase/        # Casos de uso
└── infrastructure/
    ├── adapter/
    │   ├── persistence/ # Adaptadores JPA
    │   └── web/        # Controladores REST
    └── config/         # Configuración
```

## API Endpoints

### Teams
- `GET /api/teams` - Obtener todos los equipos
- `GET /api/teams/{id}` - Obtener equipo por ID
- `POST /api/teams` - Crear equipo
- `PUT /api/teams/{id}` - Actualizar equipo
- `DELETE /api/teams/{id}` - Eliminar equipo

### Players
- `GET /api/players` - Obtener todos los jugadores
- `GET /api/players/{id}` - Obtener jugador por ID
- `GET /api/players/team/{teamId}` - Obtener jugadores por equipo
- `POST /api/players` - Crear jugador
- `PUT /api/players/{id}` - Actualizar jugador
- `DELETE /api/players/{id}` - Eliminar jugador

## Ejecución

```bash
./gradlew bootRun
```

La aplicación estará disponible en: http://localhost:8080
Consola H2: http://localhost:8080/h2-console

## Ejemplos de uso

### Crear equipo:
```json
POST /api/teams
{
  "name": "Liverpool",
  "city": "Liverpool",
  "foundedDate": "1892-06-03T00:00:00"
}
```

### Crear jugador:
```json
POST /api/players
{
  "firstName": "Mohamed",
  "lastName": "Salah",
  "position": "Forward",
  "jerseyNumber": 11,
  "birthDate": "1992-06-15",
  "teamId": 1
}
```