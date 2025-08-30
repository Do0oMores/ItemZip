package top.mores.itemZip.Zip;

import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import top.mores.itemZip.ItemZip;
import top.mores.itemZip.Utils.FileUtil;
import top.mores.itemZip.Utils.ItemUtil;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CloneItem {

    private FileConfiguration getData() {
        return ItemZip.getInstance().getDataConfig();
    }

    FileUtil fileUtil = new FileUtil();

    public void clonePlayerInv(Player player, String name) {
        Inventory inv = player.getInventory();

        //背包物品
        List<Map<String, Object>> InvItemList = IntStream.range(0, 36)
                .mapToObj(inv::getItem)
                .filter(this::isValidItem)
                .map(ItemUtil::getItemStackMap)
                .collect(Collectors.toList());
        //盔甲物品
        List<Map<String, Object>> ArmorItemList = Arrays.stream(player.getInventory().getArmorContents())
                .filter(this::isValidItem)
                .map(ItemUtil::getItemStackMap)
                .collect(Collectors.toList());
        //副手物品
        List<Map<String, Object>> HandItemList = Collections.singletonList(
                ItemUtil.getItemStackMap(player.getInventory().getItemInOffHand()));

        String pathPrefix = name + ".ItemData.";
        String verificationCode = generateVerificationCode();

        ItemZip.getInstance().getDataConfig().set(pathPrefix + "inv", InvItemList);
        ItemZip.getInstance().getDataConfig().set(pathPrefix + "armor", ArmorItemList);
        ItemZip.getInstance().getDataConfig().set(pathPrefix + "hand", HandItemList);
        ItemZip.getInstance().getDataConfig().set(name + ".verification", verificationCode);
        ItemZip.getInstance().saveDataFile();
        player.sendMessage(name + "：保存成功！");
    }

    private boolean isValidItem(ItemStack item) {
        return item != null && item.getType() != Material.AIR;
    }

    private String generateVerificationCode() {
        Random random = new Random();
        StringBuilder verificationCode = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            verificationCode.append(random.nextInt(10));  // 生成0-9的数字
        }
        return verificationCode.toString();
    }

    public void returnZipItem(Player player) {
        Inventory inv = player.getInventory();
        for (int i = 0; i < 36; i++) {
            ItemStack item = inv.getItem(i);
            if (item != null && item.getType() != Material.AIR) {
                ItemMeta meta = item.getItemMeta();
                List<String> lore = meta.getLore();
                if (lore != null) {
                    for (String commandSetName : getData().getKeys(false)) {
                        String verification = getData().getString(commandSetName + ".verification");
                        if (verification != null && lore.contains(verification)) {
                            inv.clear();
                            ItemStack[] invItems = ItemUtil.getItemStacksFromConfig(getData().getList(commandSetName + ".ItemData.inv"));
                            for (ItemStack itemStack : invItems) {
                                player.getInventory().setItem(player.getInventory().firstEmpty(), itemStack);
                            }
                            ItemStack[] armorItems = ItemUtil.getItemStacksFromConfig(getData().getList(commandSetName + ".ItemData.armor"));
                            if (armorItems.length == 4) {
                                PlayerInventory armorInv = player.getInventory();
                                armorInv.setHelmet(armorItems[3]);
                                armorInv.setChestplate(armorItems[2]);
                                armorInv.setLeggings(armorItems[1]);
                                armorInv.setBoots(armorItems[0]);
                                ItemStack[] handItems = ItemUtil.getItemStacksFromConfig(getData().getList(commandSetName + ".ItemData.hand"));
                                for (ItemStack itemStack : handItems) {
                                    player.getInventory().setItemInOffHand(itemStack);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
