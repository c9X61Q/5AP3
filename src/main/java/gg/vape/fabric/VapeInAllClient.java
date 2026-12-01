package gg.vape.fabric;

import gg.vape.runtime.NativeBridge;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;

public final class VapeInAllClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
			gg.vape.fabric.scenario.ScenarioHarness.installIfRequested();
			// NativeBridge.start() waits for ClientSettings.framesInitialized,
			// which is only set once the render loop drains the world-pass
			// executor. Running it on the render thread would deadlock, so the
			// bootstrap runs on its own thread exactly like the old injector.
			Thread bootstrap = new Thread(() -> {
				try {
					NativeBridge.start();
				}
				catch (Throwable error) {
					System.err.println("[VapeInAll] bootstrap failed: " + error);
					error.printStackTrace();
				}
			}, "VapeInAll-Bootstrap");
			bootstrap.setDaemon(true);
			bootstrap.start();
		});
	}
}
