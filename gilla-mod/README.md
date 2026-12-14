# Gilla (mod Fabric, Minecraft 26.3)

## Contenu
- **Recycleur** : clic droit avec un lingot d'or (2 boulons) ou un diamant (5 boulons).
- **Boulon** et **Carte d'accès** (3 boulons + 1 redstone, sans forme).
- **Porte verrouillée** : s'ouvre avec la carte d'accès (donne-la avec /give).
- **Monstre de Gilla** : `/summon gilla:gilla_monster`
- **Be the Monster** : `/gilla monster` (2 min, sonar toutes les 45 s), `/gilla stop`

## Compiler avec GitHub
1. Mets tout ce dossier dans un repo GitHub (push).
2. Onglet Actions > dernier run > Artifacts > gilla-mod.
3. Le .jar va dans `mods/` avec Fabric API 0.166.2+26.3.

## Objets en creatif
Pas d'onglet creatif : utilise `/give @s gilla:recycler`, `gilla:locked_door`, `gilla:keycard`, `gilla:bolt`.
