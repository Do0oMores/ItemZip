package top.mores.itemZip.Zip;

import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import top.mores.itemZip.ItemZip;
import top.mores.itemZip.Utils.FileUtil;

import java.util.ArrayList;
import java.util.List;

public class BuildZipItem {

    FileUtil fileUtil = new FileUtil();

    private FileConfiguration getData() {
        return ItemZip.getInstance().getDataConfig();
    }

    public void getZipItem(Player player, String itemName) {
        String itemType = fileUtil.getZipItemType();
        String zipItemName = fileUtil.getZipItemName();

        String lore = getData().getString(itemName + ".verification");
        if (lore == null) {
            lore = "默认验证信息";
        }
        Material material = Material.getMaterial(itemType);
        if (material == null) {
            player.sendMessage(itemType + "：不正确的物品类型");
            return;
        }
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(zipItemName);
            List<String> loreList = new ArrayList<>();
            loreList.add(lore);
            meta.setLore(loreList);
            meta.addEnchant(Enchantment.PROTECTION_ENVIRONMENTAL, 1, true);
            item.setItemMeta(meta);
        }
        if (!player.getInventory().addItem(item).isEmpty()) {
            player.sendMessage("您的背包已满，无法添加zip物品");
        } else {
            player.sendMessage("zip物品已放入您的背包: " + zipItemName);
        }
    }
}

