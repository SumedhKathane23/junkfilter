BUILD (needs JDK 17):
  Easiest: download FabricMC/fabric-example-mod (branch 1.20), copy its
  gradlew, gradlew.bat and gradle/ folder into this project, then run:
      ./gradlew build        (Windows: gradlew.bat build)
  Or, if Gradle 8.x is installed:  gradle build
Jar appears in build/libs/junkfilter-1.0.0.jar  (NOT the -sources jar)

INSTALL: put the jar in the SERVER's mods folder. Friends need nothing.
In-game: /junkfilter toggles it on/off for yourself.

CHANGE JUNK LIST without recompiling: make a data pack with
  data/junkfilter/tags/items/junk.json   (add or remove item ids)
Modded items work too, e.g. "somemod:some_stone" (use {"id":"...","required":false} to be safe).
