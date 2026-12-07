package toni.despawntweaks.platform.fabric;

//? fabric {
import toni.despawntweaks.DespawnTweaksClient;
import net.fabricmc.api.ClientModInitializer;

public final class FabricClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DespawnTweaksClient.init();
    }
}
//?}
