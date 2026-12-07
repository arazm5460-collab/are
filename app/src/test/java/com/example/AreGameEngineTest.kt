package com.example

import com.example.data.AreCatalog
import com.example.data.AreRepository
import com.example.model.AreEvolutionStage
import com.example.model.SkillId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AreGameEngineTest {

    @Test
    fun allFourteenSkillsHavePlayableMissions() {
        assertEquals(14, AreCatalog.allWorlds.size)
        SkillId.entries.forEach { skillId ->
            val world = AreCatalog.getWorld(skillId)
            val missions = world.levels.flatMap { it.missions }
            assertTrue("World ${skillId.id} must have missions", missions.isNotEmpty())
            assertTrue("World ${skillId.id} must have a boss quest", missions.any { it.isBoss })
        }
    }

    @Test
    fun xpProgressionAndEvolutionLevelsAreMonotonic() {
        assertEquals(1, AreRepository.levelForXp(0))
        assertEquals(2, AreRepository.levelForXp(100))
        assertTrue(AreRepository.levelForXp(2000) >= 5)
        assertEquals(
            AreEvolutionStage.ROOKIE_HOODIE,
            AreEvolutionStage.highestUnlockedForLevel(1)
        )
        assertEquals(
            AreEvolutionStage.STREET_SNEAKERS,
            AreEvolutionStage.highestUnlockedForLevel(5)
        )
        assertEquals(
            AreEvolutionStage.NEON_CYBER,
            AreEvolutionStage.highestUnlockedForLevel(10)
        )
        assertEquals(
            AreEvolutionStage.ROYAL_CREATOR,
            AreEvolutionStage.highestUnlockedForLevel(20)
        )
        assertEquals(
            AreEvolutionStage.COSMIC_LEGEND,
            AreEvolutionStage.highestUnlockedForLevel(50)
        )
    }

    @Test
    fun dailyChallengesAlwaysResolveValidMissions() {
        AreCatalog.dailyChallenges.forEach { daily ->
            val mission = AreCatalog.getMission(daily.missionId)
            assertNotNull("Daily challenge ${daily.id} mission missing", mission)
        }
    }
}
