package anon.def9a2a4.blockships;

import com.ucucraft.countries.api.ShipEraAccess;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

/** Countries is optional. Resolve the live service on each player action so country changes apply immediately. */
public final class CountryShipAccess {
    private CountryShipAccess() {}

    public static boolean allowed(Player player, String id) {
        if (Bukkit.getPluginManager().getPlugin("Countries") == null) return true;
        try {
            return WithCountries.allowed(player, id);
        } catch (NoClassDefFoundError missingApi) {
            if (!"com/ucucraft/countries/api/ShipEraAccess".equals(missingApi.getMessage())) throw missingApi;
            player.sendMessage("Install the Countries build with ship era support.");
            return false;
        }
    }

    private static final class WithCountries {
        static boolean allowed(Player player, String id) {
            ShipEraAccess policy = Bukkit.getServicesManager().load(ShipEraAccess.class);
            if (policy != null) return policy.mayUse(player, id);
            player.sendMessage("The country ship policy is unavailable.");
            return false;
        }
    }
}
