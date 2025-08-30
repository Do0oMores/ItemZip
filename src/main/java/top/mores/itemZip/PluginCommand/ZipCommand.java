package top.mores.itemZip.PluginCommand;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import top.mores.itemZip.ItemZip;
import top.mores.itemZip.Zip.BuildZipItem;
import top.mores.itemZip.Zip.CloneItem;

public class ZipCommand implements CommandExecutor {

    CloneItem cloneItem =new CloneItem();
    BuildZipItem buildZipItem =new BuildZipItem();

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender,
                             @NotNull Command command,
                             @NotNull String s,
                             String[] strings) {
        if (commandSender instanceof Player player) {
            if (strings.length == 1 && strings[0].equals("reload")) {
                if (commandSender.isOp()){
                    ItemZip.getInstance().reloadConfigFile();
                    ItemZip.getInstance().reloadData();
                    commandSender.sendMessage("已重载配置文件");
                }else {
                    commandSender.sendMessage("你没权限");
                }
            }else if (strings.length == 2 && strings[0].equalsIgnoreCase("save")) {
                cloneItem.clonePlayerInv(player,strings[1]);
            }else if (strings.length == 2 && strings[0].equalsIgnoreCase("give")) {
                buildZipItem.getZipItem(player,strings[1]);
            }
        }
        return true;
    }
}
