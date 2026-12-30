package io.github.NoOne.nMLAbilities.expertiseSystem;

import io.github.NoOne.nMLAbilities.abilitySystem.AbilityItemManager;
import io.github.NoOne.nMLAbilities.abilitySystem.abilityUse.AbilityPrerequisite;
import io.github.NoOne.nMLItems.ItemCreator;
import io.github.NoOne.nMLItems.LoreFormatter;
import io.github.NoOne.nMLItems.enums.ItemType;
import io.github.NoOne.nMLSkills.skillSystem.Skills;
import org.bukkit.Material;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static io.github.NoOne.nMLItems.enums.ItemType.*;

// this is literally just the class to make expertise ability items
// this includes the empty one
public class ExpertiseAbilityItemMaker {
    public static ItemStack emptyExpertiseAbilityItem() {
        return AbilityItemManager.makeAbilityItem(ItemCreator.createItem(
                Material.MAGENTA_DYE,
                "§dEmpty Expertise Ability",
                List.of("§7An empty ability slot. Dunno why you'd put nothing here.")
        ));
    }

    public static ItemStack makeExpertiseAbilityItem(String name, Map<Expertise, Integer> expertiseRequirements, String description, List<AbilityPrerequisite> prerequisites,
                                                     boolean toggleable, String targeting, int range, double duration, int cooldown, int cost,
                                                     List<String> damage, List<String> effects, List<ItemType> weapons, Skills playerSkills) {

        boolean meetsRequirements = AbilityItemManager.meetsExpertiseRequirements(playerSkills, expertiseRequirements);
        Expertise firstExpertiseRequirement = expertiseRequirements.entrySet().iterator().next().getKey();
        Material abilityMaterial = firstExpertiseRequirement.toMaterial();
        ArrayList<String> lore = new ArrayList<>();
        List<String> descriptionList = LoreFormatter.colorLore(LoreFormatter.linebreak(description, 34), "§7");

        if (!meetsRequirements) {
            abilityMaterial = Material.BARRIER;
        }

        // skill requirements
        for (Map.Entry<Expertise, Integer> entry : expertiseRequirements.entrySet()) {
            String string = entry.getKey().toString();
            String requirementString = "§8Lv. " + entry.getValue() + " " + string.substring(0, 1).toUpperCase() + string.substring(1);
            boolean meets = AbilityItemManager.meetsExpertiseRequirement(playerSkills, entry.getKey(), entry.getValue());

            if (meets) {
                requirementString += " §a✔";
            } else {
                requirementString += " §c✖";
            }

            lore.add(requirementString);
        }

        // description
        lore.add("");
        lore.addAll(descriptionList);
        lore.add("");

        // prerequisites
        if (prerequisites != null) {
            lore.add("§c§nPrerequisites:");

            for (AbilityPrerequisite abilityPrerequisite : prerequisites) {
                lore.add("§c- " + AbilityPrerequisite.toString(abilityPrerequisite));
            }

            lore.add("");
        }

        // info
        if (toggleable) {
            lore.add("§fTarget: §9" + targeting + ", Toggle");
        } else {
            lore.add("§fTarget: §9" + targeting);
        }

        if (range == -1) {
            lore.add("§fRange: §aDepends");
        } else if (range != 0) {
            lore.add("§fRange: §a" + range + "m");
        }

        if (duration != 0) {
            if (duration == (int) duration) {
                lore.add("§fDuration: §3" + (int) duration + "s");
            } else {
                lore.add("§fDuration: §3" + duration + "s");
            }
        }

        lore.add("§fCooldown: §b" + cooldown + "s");
        lore.add("§fCost: §6" + cost + "⚡");

        if (damage != null) {
            lore.add("§b§l----------Damage----------");
            lore.addAll(damage);
        }

        if (effects != null) {
            lore.add("§b§l----------Effects----------");
            lore.addAll(effects);
        }

        lore.add("§b§l----------Weapons---------");

        if (weapons == null) {
            lore.add("§e- (None)");
        } else {
            if (weapons.isEmpty()) {
                lore.add("§e- (Any)");
            } else {
                for (ItemType weapon : weapons) {
                    if (weapon == BOW) {
                        lore.add("§e- Bow & Quiver");
                    } else if (weapon == GLOVE) {
                        lore.add("§e- Gloves (both)");
                    } else if (weapon == STAFF) {
                        lore.add("§e- Staves");
                    } else {
                        lore.add("§e- " + weapon.toString() + "s");
                    }
                }
            }
        }

        ItemStack expertiseItem = ItemCreator.createItem(
                abilityMaterial,
                firstExpertiseRequirement.toChatColor() + "§l" + name,
                lore
        );

        expertiseItem.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        AbilityItemManager.setExpertiseKeys(expertiseItem, cooldown, cost, toggleable);
        AbilityItemManager.setExpertiseRequirements(expertiseItem, expertiseRequirements);
        AbilityItemManager.setWeaponsForAbility(expertiseItem, weapons);
        AbilityItemManager.setDescription(expertiseItem, descriptionList);

        if (prerequisites != null) {
            AbilityItemManager.setPrerequisites(expertiseItem, prerequisites);
        }

        return expertiseItem;
    }
}
