#  GestionActivites — Gestion des Activités Android



##  Description

Application Android explorant la **gestion du cycle de vie des activités** et la **navigation entre écrans** sous Android.

---

##  Fonctionnalités

- Navigation entre **plusieurs activités**
- Passage de **données entre activités** via `Intent`
- Gestion du **cycle de vie** (`onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onDestroy`)
- Utilisation de **`startActivity()`** et **`startActivityForResult()`**
- Retour de résultats entre activités

---

##  Cycle de Vie Android

```
onCreate()
    ↓
onStart()
    ↓
onResume()  ←─────────────┐
    ↓                      │
onPause()                  │
    ↓                      │
onStop()   ────────────────┘
    ↓
onDestroy()
```

---

##  Composants Utilisés

| Composant | Rôle |
|-----------|------|
| `Activity` | Écrans de l'application |
| `Intent` | Navigation + passage de données |
| `Bundle` | Transfert de données entre activités |
| `Button` | Déclenchement de la navigation |
| `TextView` | Affichage des données reçues |

---

## Structure

```
GestionActivitesTP3/
├── app/src/main/
│   ├── java/com/example/gestionactivites/
│   │   ├── MainActivity.java
│   │   └── SecondActivity.java
│   ├── res/layout/
│   │   ├── activity_main.xml
│   │   └── activity_second.xml
│   └── AndroidManifest.xml
└── build.gradle
```

---

##  Lancement

1. Ouvrir dans **Android Studio**
2. Lancer sur émulateur **Pixel 3+ / API 21+**