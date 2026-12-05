package io.github.NoOne.nMLAbilities.abilitySystem.abilityEffects;

import io.github.NoOne.nMLAbilities.NMLAbilities;
import io.github.NoOne.nMLEffects.CustomEffect;
import io.github.NoOne.nMLEffects.CustomEffectTracker;
import org.bukkit.entity.Display;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;

public class AbilityEffectsTracker {
    private static HashMap<UUID, ArrayList<OngoingAbilityEffect>> ongoingAbilityEffects = new HashMap<>();
    private static ArrayList<Display> displays = new ArrayList<>(); // for display entities that abilities create

    public static void startDisplayTracker() {
        new BukkitRunnable() {
            @Override
            public void run() {
                displays.removeIf(display -> display.isDead() || !display.isValid());
            }
        }.runTaskTimer(NMLAbilities.getInstance(), 0, 20);
    }

    public static void addOngoingAbilityEffect(NMLAbilities nmlAbilities, Player player, OngoingAbilityEffect ongoingAbilityEffect) {
        ArrayList<OngoingAbilityEffect> arrayList = ongoingAbilityEffects.getOrDefault(player.getUniqueId(), new ArrayList<>());

        for (CustomEffect customEffect : ongoingAbilityEffect.effects()) {
            CustomEffectTracker.addCustomEffect(player, customEffect);
        }

        ongoingAbilityEffect.abilityEffect().runTaskTimer(nmlAbilities, ongoingAbilityEffect.delay(), ongoingAbilityEffect.period());
        arrayList.add(ongoingAbilityEffect);
        ongoingAbilityEffects.put(player.getUniqueId(), arrayList);
    }

    public static void removeOngoingAbilityEffect(Player player, String abilityEffectName) {
        if (!ongoingAbilityEffects.containsKey(player.getUniqueId())) return;

        ArrayList<OngoingAbilityEffect> ongoingAbilityEffectArrayList = ongoingAbilityEffects.get(player.getUniqueId());
        Iterator<OngoingAbilityEffect> iterator = ongoingAbilityEffectArrayList.iterator();

        while (iterator.hasNext()) {
            OngoingAbilityEffect ongoingAbilityEffect = iterator.next();

            if (ongoingAbilityEffect.abilityEffectName().equals(abilityEffectName)) {
                ongoingAbilityEffect.abilityEffect().cancel();

                for (CustomEffect customEffect : ongoingAbilityEffect.effects()) {
                    CustomEffectTracker.removeCustomEffect(player, customEffect);
                }

                iterator.remove();
            }
        }
    }

    public static void removeAllOngoingAbilityEffects(Player player) {
        if (!ongoingAbilityEffects.containsKey(player.getUniqueId())) return;

        ArrayList<OngoingAbilityEffect> ongoingAbilityEffectArrayList = ongoingAbilityEffects.get(player.getUniqueId());
        Iterator<OngoingAbilityEffect> iterator = ongoingAbilityEffectArrayList.iterator();

        while (iterator.hasNext()) {
            OngoingAbilityEffect ongoingAbilityEffect = iterator.next();
            ongoingAbilityEffect.abilityEffect().cancel();

            for (CustomEffect customEffect : ongoingAbilityEffect.effects()) {
                CustomEffectTracker.removeCustomEffect(player, customEffect);
            }

            iterator.remove();
        }
    }

    public static void removeAllDisplays() {
        for (Display display : displays) {
            display.remove();
        }
    }
    public static Display makeAbilityDisplay(Display display) {
        displays.add(display);
        return display;
    }
}
