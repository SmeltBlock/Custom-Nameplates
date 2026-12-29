# Travailler sur CustomNameplates

Sur la branche `main`, applique les [conventions SmeltBlock](https://github.com/SmeltBlock/SmeltBlock/blob/main/conventions/README.md). Le [suivi 26.4](https://github.com/SmeltBlock/SmeltBlock/blob/main/suivi/paper-26.4-plugins.md#customnameplates) situe les validations de DEV. Le 21 décembre 2026, `plugins/CustomNameplates/config.yml` active les barres d’action, les barres de boss, les fonds et les images. Les modules `nametags`, `nameplates` et `bubbles` sont désactivés.

## Suivre un affichage sur DEV

- [BukkitBootstrap](platforms/bukkit/src/main/java/net/momirealms/customnameplates/bukkit/BukkitBootstrap.java) démarre [BukkitCustomNameplates](platforms/bukkit/src/main/java/net/momirealms/customnameplates/bukkit/BukkitCustomNameplates.java). Pour une valeur retardée, vérifie le fournisseur puis [PlaceholderManagerImpl](backend/src/main/java/net/momirealms/customnameplates/backend/placeholder/PlaceholderManagerImpl.java) et les délais du fichier concerné sous `plugins/CustomNameplates/configs/`.
- Suis `actionbar.yml` dans [ActionBarManagerImpl](backend/src/main/java/net/momirealms/customnameplates/backend/feature/actionbar/ActionBarManagerImpl.java) ou `bossbar.yml` dans [BossBarManagerImpl](backend/src/main/java/net/momirealms/customnameplates/backend/feature/bossbar/BossBarManagerImpl.java). Pour reproduire un décalage sur le [laboratoire partagé](https://github.com/SmeltBlock/SmeltBlock/blob/main/labo/README.md), fais varier une valeur en jeu puis vérifie son retour après reconnexion.
- Pour un glyphe absent, repars des fichiers de CustomNameplates. [ResourcePackManagerImpl](backend/src/main/java/net/momirealms/customnameplates/backend/feature/pack/ResourcePackManagerImpl.java) remplace l’export dans `plugins/Nexo/pack/external_packs/CustomNameplates`. DEV utilise Nexo et désactive les deux options ItemsAdder. Suis [la procédure de publication](README.md#publication-sur-smeltblock-dev-264) pour vérifier le ZIP distribué.

## Compiler et contrôler les ressources

Lance Gradle avec Java 25 et un JDK 21 disponible pour les modules qui le demandent. Utilise `bash ./gradlew :platforms:bukkit:shadowJar`. Le JAR Bukkit sort dans `target/`. Les compilations Java de ce fork dépendent de `clean`. Pour isoler le comportement incrémental, répète l’assemblage avec `-x clean` dans une copie de travail, en changeant seulement `-Pproject_version` et `-Pconfig_version`.

Compare [plugin.yml](platforms/bukkit/src/main/resources/plugin.yml) à `project_version`, puis [config.yml](backend/src/main/resources/config.yml) et [custom-nameplates.properties](backend/src/main/resources/custom-nameplates.properties) à `config_version` dans [gradle.properties](gradle.properties). Vérifie aussi le champ `git` avec `git rev-parse --short=8 HEAD`. [CustomNameplatesProperties](api/src/main/java/net/momirealms/customnameplates/common/plugin/CustomNameplatesProperties.java) lit les versions des bibliothèques embarquées dans ce fichier. Le dépôt ne fournit pas de tests Java.

## Version

CustomNameplates est un plugin public modifié par SmeltBlock. Son numéro garde la version d’origine devant et ajoute `-smeltblock.N`. À chaque livraison, augmente seulement `N`. Après une reprise de l’amont, change la version d’origine et repars à `.1`. N’ajoute ni `-SNAPSHOT` ni commit. [Règle commune](https://github.com/SmeltBlock/SmeltBlock/blob/main/AGENTS.md#où-intervenir)

**Version actuelle : `3.0.45-smeltblock.5`**, dans `project_version` de [gradle.properties](gradle.properties). Elle correspond à DEV au 29 décembre 2026.

## Sauvegardes de livraison

Avant remplacement, applique la [rotation commune](https://github.com/SmeltBlock/SmeltBlock/blob/main/conventions/README.md#sauvegardes-de-livraison) dans `/a_IA_stockage/CustomNameplates/<date UTC>/` à la racine du serveur. Sépare les JAR et les fichiers selon le besoin. Préserve les données et les sauvegardes internes.
