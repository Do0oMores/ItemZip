package top.mores.itemZip.Listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.scheduler.BukkitRunnable;
import top.mores.itemZip.ItemZip;
import top.mores.itemZip.Utils.FileUtil;
import top.mores.itemZip.Zip.CloneItem;

import java.util.HashMap;
import java.util.Map;

public class PlayerListener implements Listener {

    FileUtil fileUtil = new FileUtil();
    CloneItem cloneItem = new CloneItem();

    private final Map<Player, BukkitRunnable> activeTasks = new HashMap<>();

    @EventHandler
    public void onPlayerChangeWorld(PlayerChangedWorldEvent event) {
        Player player = event.getPlayer();
        if (fileUtil.getEnableWorlds().contains(player.getWorld().getName())) {
            BukkitRunnable task = new BukkitRunnable() {
                @Override
                public void run() {
                    cloneItem.returnZipItem(player);
                }
            };
            activeTasks.put(player, task);
            task.runTaskTimer(ItemZip.getInstance(), 20, fileUtil.getCheckTime());
        }
        String worldName = event.getFrom().getName();
        if (fileUtil.getEnableWorlds().contains(worldName)) {
            if (activeTasks.containsKey(player)) {
                BukkitRunnable taskToCancel = activeTasks.get(player);
                taskToCancel.cancel();
                activeTasks.remove(player);
            }
        }
    }
}
