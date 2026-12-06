# TSUKETSU OS — projet Android (Capacitor)

L'app web est dans `www/index.html`. Le projet l'emballe en vraie app Android.

## Option A — sans rien installer (GitHub)
1. Crée un dépôt GitHub (privé) et envoie-y tout ce dossier.
2. Onglet **Actions** → **Build APK** → attends ~5 min.
3. Télécharge l'artefact **tsuketsu-os-apk** (`app-debug.apk`), envoie-le sur ton téléphone et installe-le (autorise « sources inconnues »).

## Option B — sur ton PC (Node 20 + Android Studio)
```
npm install
npm run setup
npm run open     # ouvre Android Studio, puis ▶ Run sur ton téléphone
```

## Après l'installation
- **Temps d'écran réel** : dans l'app, ⌘ → autorise « Accès à l'usage » pour TSUKETSU OS.
- **Rappel du soir** : règle l'heure dans ⌘, accepte les notifications.
- **Koharu** : renseigne l'adresse de ton PC dans Jarvis (ex. `http://192.168.1.20:8000/jarvis`), PC et téléphone sur le même Wi-Fi.
- **Ton logo** : remplace `assets/icon.png` (1024×1024) et `assets/splash.png` (2732×2732), puis `npm run setup`.
- **Mettre à jour l'app** : remplace `www/index.html`, puis `npm run sync`.
