package top.mores.itemZip;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import top.mores.itemZip.Listener.PlayerListener;
import top.mores.itemZip.PluginCommand.ZipCommand;

import java.io.File;
import java.io.IOException;
import java.util.Objects;

public final class ItemZip extends JavaPlugin {

    private static ItemZip instance;
    public FileConfiguration config;
    public FileConfiguration data;
    private File configFile;
    private File dataFile;

    @Override
    public void onEnable() {
        instance = this;
        initFiles();
        this.getServer().getPluginManager().registerEvents(new PlayerListener(), this);
        Objects.requireNonNull(getCommand("izip")).setExecutor(new ZipCommand());
        getLogger().info("Enabled!");
    }

    @Override
    public void onDisable() {
        saveConfig();
    }

    public static ItemZip getInstance() {
        return instance;
    }

    public void reloadConfigFile() {
        config = YamlConfiguration.loadConfiguration(configFile);
    }

    public @NotNull FileConfiguration getConfigFile() {
        if (config == null) {
            reloadConfigFile();
        }
        return config;
    }

    public void saveDataFile() {
        try {
            data.save(dataFile);
        } catch (IOException e) {
            getLogger().severe("保存数据文件出错！" + e.getMessage());
        }
    }

    public void reloadData() {
        data = YamlConfiguration.loadConfiguration(dataFile);
    }

    public FileConfiguration getDataConfig() {
        if (data == null) {
            reloadData();
        }
        return data;
    }

    private void initFiles() {
        configFile = new File(getDataFolder(), "config.yml");
        if (!configFile.exists()) {
            boolean isCreateDir = configFile.getParentFile().mkdirs();
            if (!isCreateDir) {
                getLogger().warning("创建config.yml目录失败");
                return;
            }
            saveResource("config.yml", false);
        }
        reloadConfigFile();

        dataFile = new File(getDataFolder(), "data.yml");
        if (!dataFile.exists()) {
            try {
                dataFile.createNewFile();
            } catch (IOException e) {
                getLogger().warning("创建data.yml失败: " + e.getMessage());
            }
        }
        reloadData();
    }
}
