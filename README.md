# Hollow Knight — 2D Metroidvania (Java / libGDX)

> A simplified recreation of **Hollow Knight**, built as a project for the Advanced Programming course, Department of Computer Engineering, Sharif University of Technology — implemented with the **MVC** architecture.

![Gameplay Demo](./docs/gameplay.gif)

▶️ [Watch the full gameplay video (Google Drive)](https://drive.google.com/file/d/1nTPHLfvm5po6LCi0X1dIezfjkyRCYCGo/view?usp=sharing)

---

## 🎮 About

The player controls the **Knight** through an interconnected 2D world (Metroidvania style), relying on precise platforming, close-range melee combat, and careful timing of movement and dodges — culminating in a boss fight against the **False Knight**.

## 🛠️ Tech Stack

- **Language:** Java
- **Framework:** libGDX
- **Architecture:** MVC (Model-View-Controller)
- **Persistence:** SQL database

## ✨ Features

### Menus
- Main menu (Start / Settings / Guide / Achievements / Quit)
- Save & load system (4 save slots)
- Audio settings (music/SFX toggle and volume), remappable controls, brightness, language switch
- Dynamic guide screen showing current key bindings
- Achievement system with an event-driven popup (Observer pattern)
- Pause menu and Inventory menu

### World
- At least two hand-crafted environments from: `Crossroads Forgotten` / `Greenpath` / `City of Tears` / `Crystal Peaks`
- Environment-specific tileset, background assets, and hazards
- Challenge platforming sections (spike gauntlets) tuned to each environment's theme

### Enemies
- 2 ground enemies + 2 flying enemies (environment-specific)
- 2 mandatory fixed enemies: `Hornhead Husk` and `Crystallized Guardian`
- Enemy corpses remain on-screen after death; enemies respawn on room re-entry / distance threshold

### Knight Movement
Move, Attack (Nail), Dash, Jump, Double Jump, variable jump height (jump cutoff), wall slide, and **Pogo**

### Health & Soul System
Discrete health masks, Soul Vessel, temporary invincibility on hit, Focus mechanic for healing

### Boss Fight: The False Knight
Enclosed arena with camera lock, 5 core attacks, a decision system combining distance-based logic, randomization and anti-spam, a stun mechanic, and an enraged second phase

### Abilities & Charms
- Spells: `Vengeful Spirit` and `Howling Wraiths`
- Charm system with 3 notches, including `Void Heart` and the rest of the charm roster
- **Breakable wall & secret room** mechanic, rewarding the player with the `Void Heart` charm

### Cheat Codes
Teleport to Boss Arena, Noclip, Emergency Heal, Soul Refill, God Mode

### Visual Polish
Dynamic camera follow, Idle/Run/Jump animations, slash VFX, knockback, screen shake, and an end-game summary screen

### Supporting Systems
SQL-based save/load, per-area dynamic background music, event SFX, and localization (English/second language)

## 🎛️ Controls

| Key | Action |
|---|---|
| ← / → | Move left/right |
| Z | Jump |
| C | Dash |
| X | Attack with Nail |
| Down + X (airborne) | Pogo |
| A | Focus (Heal) |
| I | Inventory menu |
| Esc | Pause menu |

## 🚀 Running the Project

```bash
git clone https://github.com/matin-khorasani/Hollow-knight
cd Hollow-knight
./gradlew desktop:run
```

**Requirements:** JDK 17+

## 🖼️ Assets & Credits

Sprites, animations, and sound effects are sourced from official/fan-made Hollow Knight assets and are used strictly for educational purposes.

## 👤 Author

matin-khorasani

- Check out more of my projects here: [Telegram channel](telegram.me/matin_uni_project)

## 📄 License

This project was built solely for educational purposes (Advanced Programming course project, Sharif University of Technology).
