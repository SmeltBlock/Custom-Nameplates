# Custom-Nameplates

![CodeFactor Grade](https://img.shields.io/codefactor/grade/github/Xiao-MoMi/Custom-Nameplates)
<a href="https://mo-mi.gitbook.io/xiaomomi-plugins/plugin-wiki/customnameplates" alt="GitBook">
<img src="https://img.shields.io/badge/docs-gitbook-brightgreen" alt="Gitbook"/>
</a>
[![Scc Count Badge](https://sloc.xyz/github/Xiao-MoMi/Custom-Nameplates/?category=codes)](https://github.com/Xiao-MoMi/Custom-Nameplates/)
![Code Size](https://img.shields.io/github/languages/code-size/Xiao-MoMi/Custom-Nameplates)
![bStats Servers](https://img.shields.io/bstats/servers/16649)
![bStats Players](https://img.shields.io/bstats/players/16649)
![GitHub](https://img.shields.io/github/license/Xiao-MoMi/Custom-Nameplates)

## How to Build

#### Command Line
Install JDK 17 & 21. \
Start terminal and change directory to the project folder.\
Execute ".\gradlew build" and get the artifact under /target folder

#### IDE
Import the project and execute gradle build action. \
Get the artifact under /target folder

## How to Contribute

#### Translations
Clone this project and create a new language file in the /backend/src/main/resources/translations directory. \
Once your changes are ready, open a pull request for review. We appreciate your works!

## Support the Developer

Polymart: https://polymart.org/resource/customnameplates.2543/ \
BuiltByBit: https://builtbybit.com/resources/customnameplates.36359/ \
Afdian: https://afdian.com/@xiaomomi/

## CustomNameplates API

```kotlin
repositories {
    maven("https://repo.momirealms.net/releases/")
}
```
```kotlin
dependencies {
    compileOnly("net.momirealms:custom-nameplates:3.0.19")
}
```

## Fork SmeltBlock

La version `3.0.45-smeltblock.5` évite une soumission au pool asynchrone quand aucun affichage du joueur n’a changé. Les deux ensembles de notifications sont calculés avant cette garde. Sur Paper 26.4 #57, les 200 mineurs ont reçu les deux affichages alimentés par des gains Jobs, avec un débit de minage équivalent. Les deux profils avec les deux barres passent de 482 à 205 échantillons de 4 ms attribués à CustomNameplates sur ses workers. Le CPU Paper moyen des deux fenêtres passe de 2,06 à 1,99 cœur. Le p95 du tick reste compris entre 14,73 et 15,54 ms sur les quatre fenêtres. [Protocole, fenêtres et I/O](https://github.com/SmeltBlock/SmeltBlock/blob/main/labo/mesures.md#affichages-de-farm-avec-200-mineurs)
