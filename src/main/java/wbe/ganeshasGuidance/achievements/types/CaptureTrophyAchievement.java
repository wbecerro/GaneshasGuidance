package wbe.ganeshasGuidance.achievements.types;

import com.fren_gor.ultimateAdvancementAPI.advancement.Advancement;
import com.fren_gor.ultimateAdvancementAPI.advancement.display.AdvancementDisplay;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import wbe.acuaticLostWealth.events.CaptureTrophyEvent;
import wbe.ganeshasGuidance.achievements.BaseAchievement;

import java.util.List;

public class CaptureTrophyAchievement extends BaseAchievement {
    public CaptureTrophyAchievement(String key, AdvancementDisplay display, Advancement parent, int maxProgression,
                                    List<String> rewards) {
        super(key, display, parent, maxProgression, rewards);

        if(Bukkit.getPluginManager().getPlugin("AcuaticLostWealth") == null) {
            return;
        }

        registerEvent(CaptureTrophyEvent.class, event -> {
            Player player = event.getPlayer();
            if(!isVisible(player)) {
                return;
            }

            incrementProgression(player);
        });
    }
}
