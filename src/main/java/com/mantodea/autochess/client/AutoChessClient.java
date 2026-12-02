package com.mantodea.autochess.client;

import com.mantodea.autochess.AutoChess;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = AutoChess.MODID, dist = Dist.CLIENT)

@EventBusSubscriber(modid = AutoChess.MODID, value = Dist.CLIENT)
public class AutoChessClient {
    private static boolean testMode = false;

    public static boolean isTestMode() {
        return testMode;
    }

    public AutoChessClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

        NeoForge.EVENT_BUS.addListener(this::onClientTick);
    }

    @SubscribeEvent 
    static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        ClientKeyMappings.register(event);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {

    }

    private void onClientTick(ClientTickEvent.Post event) {
        if (ClientKeyMappings.TOGGLE_GAME_MODE.get().consumeClick()) {
            testMode = !testMode;

            AutoChess.LOGGER.info(
                "Test mode: {}",
                testMode ? "Enabled" : "Disabled"
            );
        }
    }
}
