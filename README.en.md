# 🔭 SkyIta

> **An open, collaborative API for stargazers in Itapecuru-Mirim, Brazil.**
> A student-built open source project. 🇧🇷 [Versão em português](README.md)

## What is SkyIta?

SkyIta helps the local community **observe, log and plan** sky observations:

- 🌌 **Tonight's sky:** what is visible from here tonight (Moon, planets, ISS passes).
- 📍 **Observation spots:** squares, riverbanks, dark-sky farms. The community suggests, moderators approve.
- 📓 **Observation journal:** log what you saw, where, and rate it.
- 📅 **Events:** meteor showers, eclipses and meetups, with RSVP.
- 🔔 **Alerts:** "tell me when the ISS passes high above Itapecuru".

The town sits close to the equator, so almost the whole sky is visible. It is also a great, concrete theme for learning to build real software as a team.

## Stack

Java 21 · Spring Boot 4 · PostgreSQL 17 + Flyway · springdoc (Swagger UI) · Maven · Docker · GitHub Actions · Angular (later).

## Run it

Requirements: Java 21 and Docker.

```bash
git clone https://github.com/Attonic/skyita-api.git
cd skyita-api
cp .env.example .env
docker compose up --build
```

- Swagger UI: http://localhost:8080/swagger-ui.html
- Health: http://localhost:8080/actuator/health

To develop from your IDE: `docker compose up db`, then `./mvnw spring-boot:run`. Run the tests with `./mvnw verify`.

## Roadmap

All work lives in [Issues](../../issues), grouped into **epics** (big goals) and **milestones** (phases): foundation, users and auth, observation spots, journal, events, tonight's sky, alerts, Angular frontend, and operations/release.

## Contributing

1. Browse Issues filtered by **`good first issue`** and start with *"Run the project and validate your setup"*.
2. Comment **"Quero fazer"** ("I'll take it") and wait to be assigned.
3. Branch, code, run `./mvnw verify`, then open a Pull Request with `Fecha #<issue>` (`Closes #<issue>` also works).

Full guide (in Portuguese, with an English summary at the end): [CONTRIBUTING.md](CONTRIBUTING.md).

## License

[MIT](LICENSE). Please follow our [Code of Conduct](CODE_OF_CONDUCT.md).
