# Esports Team Android App

An Android app for an esports organization. Members can browse the games the club plays, see the teams and their achievements, check upcoming events, and apply to join a team.

I built it with [Luky20](https://github.com/Luky20) in 2024 for the Native Mobile Programming course at Universitas Surabaya, and cleaned it up in 2026.

## Features

- **Login and register.** Accounts are stored on the server, and the session is kept in SharedPreferences.
- **Games.** A list of the games the club plays. Each game has its own teams and achievements.
- **Teams.** The teams for each game, and the members and roles in each team.
- **Achievements.** The club's achievements per game, filtered by year.
- **Schedule.** Upcoming events, with a detail page for each one.
- **Join a team.** Pick a game and a team and send a join proposal, then check whether it was accepted.
- **Profile and About us** pages.

## Tech

- Kotlin, Android SDK 34 (minimum SDK 24)
- View Binding, RecyclerView, ViewPager2 and Fragments
- Volley for HTTP requests to a PHP + MySQL backend
- Picasso for loading images

## Project structure

```
app/src/main/java/com/ubaya/nmp_esports/
  data/Api.kt     backend base URL
  model/          data classes: Game, Team, Schedule, Achievement, Proposal
  adapter/        RecyclerView and ViewPager adapters
  ui/
    auth/         login and register
    menu/         main menu with Home, Play, Schedule, About and Profile tabs
    game/         game info, teams, team members, achievements
    schedule/     event detail
    proposal/     send and view join proposals
```

## Run it

1. Open the project in Android Studio.
2. Let Gradle sync.
3. Run it on an emulator or a phone with Android 7.0 or newer.

The app reads its data from a PHP API on the university server (`data/Api.kt`). If that server is offline, the lists will be empty. To use another backend, change `BASE_URL`.
