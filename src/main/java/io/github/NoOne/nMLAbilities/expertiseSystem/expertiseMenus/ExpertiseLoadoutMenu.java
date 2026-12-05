package io.github.NoOne.nMLAbilities.expertiseSystem.expertiseMenus;

import io.github.NoOne.menuSystem.Menu;
import io.github.NoOne.nMLAbilities.NMLAbilities;
import io.github.NoOne.nMLAbilities.abilitySystem.AbilityItemManager;
import io.github.NoOne.nMLAbilities.abilitySystem.cooldownSystem.CooldownManager;
import io.github.NoOne.nMLAbilities.abilitySystem.saveAbilities.AbilityChangeEvent;
import io.github.NoOne.nMLAbilities.expertiseSystem.ExpertiseAbilityItemMaker;
import io.github.NoOne.nMLItems.ItemCreator;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class ExpertiseLoadoutMenu extends Menu {
    private NMLAbilities nmlAbilities;
    private ItemStack expertise1;
    private ItemStack expertise2;
    private ItemStack expertise3;
    private ItemStack leftClickItem1;
    private ItemStack leftClickItem2;
    private int leftClickHotbarSlot1;
    private int leftClickHotbarSlot2;
    private int leftClicks = 0;

    public ExpertiseLoadoutMenu(NMLAbilities nmlAbilities, Player player) {
        super(player);
        player = playerMenuUtility.getOwner();
        this.nmlAbilities = nmlAbilities;
        this.expertise1 = player.getInventory().getItem(1);
        this.expertise2 = player.getInventory().getItem(2);
        this.expertise3 = player.getInventory().getItem(3);
    }

    @Override
    public String getMenuName() {
        return "§7§lChange Ability Loadout";
    }

    @Override
    public int getSlots() {
        return 9 * 4;
    }

    @Override
    public void handleMenu(InventoryClickEvent event) {
        int slot = event.getSlot();

        event.setCancelled(true);
        
        switch (slot) {
            case 11, 13, 15 -> { // editing ability loadout
                switch (event.getClick()) {
                    case LEFT -> { // swapping places
                        leftClicks++;

                        if (leftClicks == 1) { // first left click selects the item to be swapped
                            if (slot == 11) {
                                if (expertise1.isSimilar(AbilityItemManager.cooldownItem())) {
                                    player.sendMessage("§cWait for this ability to go off cooldown.");
                                    leftClicks--;
                                    return;
                                } else {
                                    leftClickItem1 = expertise1;
                                    leftClickHotbarSlot1 = 1;
                                }
                            }

                            if (slot == 13) {
                                if (expertise2.isSimilar(AbilityItemManager.cooldownItem())) {
                                    player.sendMessage("§cWait for this ability to go off cooldown.");
                                    leftClicks--;
                                    return;
                                } else {
                                    leftClickItem1 = expertise2;
                                    leftClickHotbarSlot1 = 2;
                                }
                            }

                            if (slot == 15) {
                                if (expertise3.isSimilar(AbilityItemManager.cooldownItem())) {
                                    player.sendMessage("§cWait for this ability to go off cooldown.");
                                    leftClicks--;
                                    return;
                                } else {
                                    leftClickItem1 = expertise3;
                                    leftClickHotbarSlot1 = 3;
                                }
                            }

                            inventory.setItem(slot, addEnchantmentGlint(inventory.getItem(slot)));
                            player.playSound(player, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1f, 1f);
                        } else if (leftClicks == 2) { // second click selects the second item to be swapped
                            if (slot == 11) {
                                if (expertise1.isSimilar(AbilityItemManager.cooldownItem())) {
                                    player.sendMessage("§cWait for this ability to go off cooldown.");
                                    leftClicks--;
                                    return;
                                } else {
                                    leftClickItem2 = expertise1;
                                    leftClickHotbarSlot2 = 1;
                                }
                            }

                            if (slot == 13) {
                                if (expertise2.isSimilar(AbilityItemManager.cooldownItem())) {
                                    player.sendMessage("§cWait for this ability to go off cooldown.");
                                    leftClicks--;
                                    return;
                                } else {
                                    leftClickItem2 = expertise2;
                                    leftClickHotbarSlot2 = 2;
                                }
                            }

                            if (slot == 15) {
                                if (expertise3.isSimilar(AbilityItemManager.cooldownItem())) {
                                    player.sendMessage("§cWait for this ability to go off cooldown.");
                                    leftClicks--;
                                    return;
                                } else {
                                    leftClickItem2 = expertise3;
                                    leftClickHotbarSlot2 = 3;
                                }
                            }

                            player.getInventory().setItem(leftClickHotbarSlot1, leftClickItem2);
                            player.getInventory().setItem(leftClickHotbarSlot2, leftClickItem1);
                            player.playSound(player, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 2f, 2f);
                            Bukkit.getPluginManager().callEvent(new AbilityChangeEvent(player, "expertise" + leftClickHotbarSlot2, leftClickItem1));
                            Bukkit.getPluginManager().callEvent(new AbilityChangeEvent(player, "expertise" + leftClickHotbarSlot1, leftClickItem2));
                            new ExpertiseLoadoutMenu(nmlAbilities, player).open();
                        }
                    }
                    case RIGHT -> { // clearing ability
                        switch (slot) {
                            case 11 -> {
                                CooldownManager.resetCooldown(player, 1);
                                CooldownManager.removeHardCooldown(player);
                                player.getInventory().setItem(1, ExpertiseAbilityItemMaker.emptyExpertiseAbilityItem());
                                Bukkit.getPluginManager().callEvent(new AbilityChangeEvent(player, "expertise1", ExpertiseAbilityItemMaker.emptyExpertiseAbilityItem()));

                                new ExpertiseLoadoutMenu(nmlAbilities, player).open();
                            }
                            case 13 -> {
                                CooldownManager.resetCooldown(player, 2);
                                CooldownManager.removeHardCooldown(player);
                                player.getInventory().setItem(2, ExpertiseAbilityItemMaker.emptyExpertiseAbilityItem());
                                Bukkit.getPluginManager().callEvent(new AbilityChangeEvent(player, "expertise2", ExpertiseAbilityItemMaker.emptyExpertiseAbilityItem()));

                                new ExpertiseLoadoutMenu(nmlAbilities, player).open();
                            }
                            case 15 -> {
                                CooldownManager.resetCooldown(player, 3);
                                CooldownManager.removeHardCooldown(player);
                                player.getInventory().setItem(3, ExpertiseAbilityItemMaker.emptyExpertiseAbilityItem());
                                Bukkit.getPluginManager().callEvent(new AbilityChangeEvent(player, "expertise3", ExpertiseAbilityItemMaker.emptyExpertiseAbilityItem()));

                                new ExpertiseLoadoutMenu(nmlAbilities, player).open();
                            }
                        }
                    }
                }
            }
            case 22 -> { // resetting abilities
                if (event.getClick() == ClickType.SHIFT_RIGHT) {
                    CooldownManager.resetAllCooldowns(player);
                    CooldownManager.removeHardCooldown(player);
                    player.getInventory().setItem(0, AbilityItemManager.emptyStyleAbilityItem());
                    player.getInventory().setItem(1, ExpertiseAbilityItemMaker.emptyExpertiseAbilityItem());
                    player.getInventory().setItem(2, ExpertiseAbilityItemMaker.emptyExpertiseAbilityItem());
                    player.getInventory().setItem(3, ExpertiseAbilityItemMaker.emptyExpertiseAbilityItem());
                    Bukkit.getPluginManager().callEvent(new AbilityChangeEvent(player));

                    new ExpertiseLoadoutMenu(nmlAbilities, player).open();
                }
            }
            case 35 -> new ExpertiseMainMenu(nmlAbilities, player).open(); // closing menu
        }
    }

    @Override
    public void handlePlayerMenu(InventoryClickEvent inventoryClickEvent) {
        inventoryClickEvent.setCancelled(true);
    }

    @Override
    public void setMenuItems() {
        inventory.setItem(11, expertise1);
        inventory.setItem(13, expertise2);
        inventory.setItem(15, expertise3);
        inventory.setItem(22, ItemCreator.createItem( // info
                Material.BOOK,
                "§7§l§nHow To:",
                List.of(
                        "§f- Left click two abilities to swap their places",
                        "§f- Right click an ability to remove it",
                        "§f- Shift right click this item to clear all expertise abilities"
                )
        ));
        inventory.setItem(35, ItemCreator.createBackoutButton());
    }

    private ItemStack addEnchantmentGlint(ItemStack itemStack) {
//        itemStack.addItemFlags(ItemFlag.HIDE_ENCHANTS);
//        itemStack.addEnchantment(Enchantment.KNOCKBACK, 1);
        return itemStack;
    }
}
