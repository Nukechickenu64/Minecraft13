# My Mod (1.16.5) - Mod Base

This repository is a minimal Forge 1.16.5 mod base. It includes a basic modclass, Gradle build and minimal resources so you can start developing.

Quick start (Windows PowerShell):

```powershell
# Generate the IDE run configurations (IntelliJ/Eclipse) and download deps
.\gradlew genIntelliJRuns

# Or for Eclipse: .\gradlew genEclipseRuns

# To run the client (use gradle wrapper if present)
.\gradlew runClient

# To build the mod jar
.\gradlew build
```

Notes:
- This project does not include the Gradle wrapper files. If you prefer, run a local Gradle install or generate the wrapper with: `gradle wrapper`.
- Adjust the Forge version in `build.gradle` if you need a different 1.16.5 build.
