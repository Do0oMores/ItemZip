package top.mores.itemZip.Utils;

import org.bukkit.configuration.file.FileConfiguration;
import top.mores.itemZip.ItemZip;

import java.util.List;

public class FileUtil {

    private FileConfiguration getConfig(){
        return ItemZip.getInstance().getConfigFile();
    }

    public List<String> getEnableWorlds(){
        return getConfig().getStringList("启用的世界列表");
    }

    public String getZipItemType(){
        return getConfig().getString("ZIP物品类型");
    }

    public String getZipItemName(){
        return getConfig().getString("ZIP物品名");
    }

    public Integer getCheckTime(){
        return getConfig().getInt("物品检查速度");
    }
}
