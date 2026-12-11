plugins {
  id("me.roundaround.allay")
}

repositories {
  exclusiveContent {
    forRepositories(
      mavenLocal(),
      maven {
        name = "RoundaroundMaven"
        url = uri("https://maven.rnda.dev/releases/")
      }
    )
    filter { includeModuleByRegex("me\\.roundaround", "allay|trove(-.+)?") }
  }
}

allay {
  modrinth {
    dependencies {
      required("fabric-api")
    }
  }

  // Fabric build runs on Quilt too — advertise both on Modrinth/CurseForge.
  // Name/slug/artifact stay "Fabric"; this only widens the Loaders field.
  release {
    loaders.set(listOf("fabric", "quilt"))
  }
}

dependencies {
  libBundle(platform(libs.trove.bom))
  libBundle(libs.trove.fabric.core)

  gametestImplementation(platform(libs.trove.bom))
  gametestImplementation(libs.trove.fabric.gametest)
}
