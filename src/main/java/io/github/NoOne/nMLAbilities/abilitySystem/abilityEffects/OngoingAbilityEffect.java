package io.github.NoOne.nMLAbilities.abilitySystem.abilityEffects;

import io.github.NoOne.nMLEffects.CustomEffect;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;

public record OngoingAbilityEffect(String abilityEffectName, List<CustomEffect> effects, BukkitRunnable abilityEffect, int delay, int period) {
}
