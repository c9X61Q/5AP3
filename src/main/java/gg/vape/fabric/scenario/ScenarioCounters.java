package gg.vape.fabric.scenario;

import java.util.StringJoiner;

public final class ScenarioCounters {
    public static volatile boolean active;
    public static final java.util.concurrent.atomic.AtomicInteger preTick =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger postTick =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger preMotion =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger preMove =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger postMove =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger preEntityUpdate =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger potionEffectCheck =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger antiDebuffBlindnessSuppressed =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger keyBindingState =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger keyBindingStateCancelled =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger entityJoinWorld =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger livingUpdate =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger nameFormat =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger tabNameFormat =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger guiOpen =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger chatMessageRender =
            new java.util.concurrent.atomic.AtomicInteger();
    public static volatile String lastGuiScreen;
    public static volatile String lastChatMessage;
    public static volatile String lastNameFormat;
    public static volatile String lastTabNameFormat;
    public static final java.util.concurrent.atomic.AtomicInteger setSprinting =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger setSprintingCancelled =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger threadBoundPreTick =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger threadBoundPostTick =
            new java.util.concurrent.atomic.AtomicInteger();
    public static volatile String lastEntityJoinType;
    public static final java.util.concurrent.atomic.AtomicInteger packetReceive =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger packetSend =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger preAttack =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger postAttack =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger clickMouse =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger rightClickMouse =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger mouseOverUpdate =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger preEntityRendererMouseUpdate =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger entityRendererMouseUpdate =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger postEntityRendererMouseUpdate =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger freeLookPreApplied =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger freeLookPostRestored =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger entityRenderState =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger nameTagsSuppressed =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger playerUseItem =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger windowClick =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger render3D =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger preWorldPass =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger postWorldPass =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger nameTagsRender3D =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger nameTagsDrawn =
            new java.util.concurrent.atomic.AtomicInteger();
    public static volatile String lastNameTagsFailure;
    public static final java.util.concurrent.atomic.AtomicInteger preRenderEntity =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger submitEntity =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger renderPlayer =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger renderPlayerPost =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger renderHand =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger esp3DRender =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger esp3DBox =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger esp2DPreRenderLiving =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger esp2DBounds =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger esp2DDrawn =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger espOutlineEntity =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger skeletonPost =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger skeletonDrawn =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger tracersRender =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger tracersEntries =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger fogDensity =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger fogCleared =
            new java.util.concurrent.atomic.AtomicInteger();
    public static volatile String lastFogType;
    public static volatile float lastFogVanillaEnvironmentalStart;
    public static volatile float lastFogVanillaEnvironmentalEnd;
    public static volatile float lastFogClearedEnvironmentalStart;
    public static volatile float lastFogClearedEnvironmentalEnd;
    public static final java.util.concurrent.atomic.AtomicInteger bedBreakerUpdate =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger preRenderPlayerSpec =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger render2dCreates =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger hudOverlayCalls =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger framesVisited =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger framesDrawn =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.Map<String, java.util.concurrent.atomic.AtomicInteger> perFrameVisits =
            new java.util.concurrent.ConcurrentHashMap<>();
    public static final java.util.Map<String, java.util.concurrent.atomic.AtomicInteger> perFrameDraws =
            new java.util.concurrent.ConcurrentHashMap<>();

    private ScenarioCounters() {
    }

    public static void notePreTick() {
        if (!active) return;
        preTick.incrementAndGet();
    }

    public static void notePostTick() {
        if (!active) return;
        postTick.incrementAndGet();
    }

    public static void notePreMotion() {
        if (!active) return;
        preMotion.incrementAndGet();
    }

    public static void notePreMove() {
        if (!active) return;
        preMove.incrementAndGet();
    }

    public static void notePostMove() {
        if (!active) return;
        postMove.incrementAndGet();
    }

    public static void notePreEntityUpdate() {
        if (!active) return;
        preEntityUpdate.incrementAndGet();
    }

    public static void notePotionEffectCheck(net.minecraft.world.entity.LivingEntity entity,
                                             net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect,
                                             boolean cancelled, boolean result) {
        if (!active) return;
        potionEffectCheck.incrementAndGet();
        if (entity == net.minecraft.client.Minecraft.getInstance().player
                && effect == net.minecraft.world.effect.MobEffects.BLINDNESS
                && cancelled && !result) {
            antiDebuffBlindnessSuppressed.incrementAndGet();
        }
    }

    public static void noteKeyBindingState(boolean cancelled) {
        if (!active) return;
        keyBindingState.incrementAndGet();
        if (cancelled) {
            keyBindingStateCancelled.incrementAndGet();
        }
    }

    public static void noteEntityJoinWorld(net.minecraft.world.entity.Entity entity) {
        if (!active) return;
        entityJoinWorld.incrementAndGet();
        lastEntityJoinType = entity.getType().toString();
    }

    public static void noteLivingUpdate() {
        if (!active) return;
        livingUpdate.incrementAndGet();
    }

    public static void noteNameFormat(net.minecraft.network.chat.Component value) {
        if (!active) return;
        nameFormat.incrementAndGet();
        if (value != null) {
            lastNameFormat = value.getString();
        }
    }

    public static void noteTabNameFormat(net.minecraft.network.chat.Component value) {
        if (!active) return;
        tabNameFormat.incrementAndGet();
        if (value != null) {
            lastTabNameFormat = value.getString();
        }
    }

    public static void noteGuiOpen(Object screen) {
        if (!active) return;
        guiOpen.incrementAndGet();
        lastGuiScreen = screen == null ? "null" : screen.getClass().getName();
    }

    public static void noteChatMessageRender(net.minecraft.network.chat.Component content) {
        if (!active) return;
        chatMessageRender.incrementAndGet();
        if (content != null) {
            lastChatMessage = content.getString();
        }
    }

    public static void noteSetSprinting(boolean cancelled) {
        if (!active) return;
        setSprinting.incrementAndGet();
        if (cancelled) {
            setSprintingCancelled.incrementAndGet();
        }
    }

    public static void noteThreadBoundPreTick() {
        if (!active) return;
        threadBoundPreTick.incrementAndGet();
    }

    public static void noteThreadBoundPostTick() {
        if (!active) return;
        threadBoundPostTick.incrementAndGet();
    }

    public static void notePacketReceive() {
        if (!active) return;
        packetReceive.incrementAndGet();
    }

    public static void notePacketSend() {
        if (!active) return;
        packetSend.incrementAndGet();
    }

    public static void notePreAttack() {
        if (!active) return;
        preAttack.incrementAndGet();
    }

    public static void notePostAttack() {
        if (!active) return;
        postAttack.incrementAndGet();
    }

    public static void noteClickMouse() {
        if (!active) return;
        clickMouse.incrementAndGet();
    }

    public static void noteRightClickMouse() {
        if (!active) return;
        rightClickMouse.incrementAndGet();
    }

    public static void noteMouseOverUpdate() {
        if (!active) return;
        mouseOverUpdate.incrementAndGet();
    }

    public static void notePreEntityRendererMouseUpdate() {
        if (!active) return;
        preEntityRendererMouseUpdate.incrementAndGet();
    }

    public static void noteEntityRendererMouseUpdate() {
        if (!active) return;
        entityRendererMouseUpdate.incrementAndGet();
    }

    public static void notePostEntityRendererMouseUpdate() {
        if (!active) return;
        postEntityRendererMouseUpdate.incrementAndGet();
    }

    public static void noteFreeLookPreRotation() {
        if (!active || !gg.vape.module.render.hud.FreeLookHudModule.isActive()) return;
        net.minecraft.client.player.LocalPlayer player = net.minecraft.client.Minecraft.getInstance().player;
        if (player != null
                && player.getYRot() == gg.vape.module.render.hud.FreeLookHudModule.getRenderPitch()
                && player.getXRot() == gg.vape.module.render.hud.FreeLookHudModule.getRenderYaw()) {
            freeLookPreApplied.incrementAndGet();
        }
    }

    public static void noteFreeLookPostRotation() {
        if (!active || !gg.vape.module.render.hud.FreeLookHudModule.isActive()) return;
        net.minecraft.client.player.LocalPlayer player = net.minecraft.client.Minecraft.getInstance().player;
        if (player != null
                && player.getYRot() == gg.vape.module.render.hud.FreeLookHudModule.getSavedPitch()
                && player.getXRot() == gg.vape.module.render.hud.FreeLookHudModule.getSavedYaw()) {
            freeLookPostRestored.incrementAndGet();
        }
    }

    public static void noteEntityRenderState(boolean suppressed) {
        if (!active) return;
        entityRenderState.incrementAndGet();
        if (suppressed) {
            nameTagsSuppressed.incrementAndGet();
        }
    }

    public static void notePlayerUseItem() {
        if (!active) return;
        playerUseItem.incrementAndGet();
    }

    public static void noteWindowClick() {
        if (!active) return;
        windowClick.incrementAndGet();
    }

    public static void noteRender3D() {
        if (!active) return;
        render3D.incrementAndGet();
    }

    public static void notePreWorldPass() {
        if (!active) return;
        preWorldPass.incrementAndGet();
    }

    public static void notePostWorldPass() {
        if (!active) return;
        postWorldPass.incrementAndGet();
    }

    public static void noteNameTagsRender3D() {
        if (!active) return;
        nameTagsRender3D.incrementAndGet();
    }

    public static void noteNameTagsDrawn() {
        if (!active) return;
        nameTagsDrawn.incrementAndGet();
    }

    public static void noteNameTagsFailure(Throwable error) {
        if (!active) return;
        if (lastNameTagsFailure == null) {
            lastNameTagsFailure = String.valueOf(error);
        }
    }

    public static void notePreRenderEntity() {
        if (!active) return;
        preRenderEntity.incrementAndGet();
    }

    public static void noteSubmitEntity() {
        if (!active) return;
        submitEntity.incrementAndGet();
    }

    public static void noteRenderPlayer() {
        if (!active) return;
        renderPlayer.incrementAndGet();
    }

    public static void noteRenderPlayerPost() {
        if (!active) return;
        renderPlayerPost.incrementAndGet();
    }

    public static void noteRenderHand() {
        if (!active) return;
        renderHand.incrementAndGet();
    }

    public static void noteEsp3DRender() {
        if (!active) return;
        esp3DRender.incrementAndGet();
    }

    public static void noteEsp3DBox() {
        if (!active) return;
        esp3DBox.incrementAndGet();
    }

    public static void noteEsp2DPreRenderLiving() {
        if (!active) return;
        esp2DPreRenderLiving.incrementAndGet();
    }

    public static void noteEsp2DBounds() {
        if (!active) return;
        esp2DBounds.incrementAndGet();
    }

    public static void noteEsp2DDrawn() {
        if (!active) return;
        esp2DDrawn.incrementAndGet();
    }

    public static void noteEspOutlineEntity() {
        if (!active) return;
        espOutlineEntity.incrementAndGet();
    }

    public static void noteSkeletonPost() {
        if (!active) return;
        skeletonPost.incrementAndGet();
    }

    public static void noteSkeletonDrawn() {
        if (!active) return;
        skeletonDrawn.incrementAndGet();
    }

    public static void noteTracersRender() {
        if (!active) return;
        tracersRender.incrementAndGet();
    }

    public static void noteTracersEntries() {
        if (!active) return;
        tracersEntries.incrementAndGet();
    }

    public static void noteFogDensity(net.minecraft.client.Camera camera,
                                      net.minecraft.client.renderer.fog.FogData data) {
        if (!active) return;
        fogDensity.incrementAndGet();
        lastFogType = String.valueOf(camera.getFluidInCamera());
        if (data != null) {
            lastFogVanillaEnvironmentalStart = data.environmentalStart;
            lastFogVanillaEnvironmentalEnd = data.environmentalEnd;
        }
    }

    public static void noteFogCleared(net.minecraft.client.renderer.fog.FogData data) {
        if (!active) return;
        fogCleared.incrementAndGet();
        lastFogClearedEnvironmentalStart = data.environmentalStart;
        lastFogClearedEnvironmentalEnd = data.environmentalEnd;
    }

    public static void noteBedBreakerUpdate() {
        if (!active) return;
        bedBreakerUpdate.incrementAndGet();
    }

    public static void notePreRenderPlayerSpec() {
        if (!active) return;
        preRenderPlayerSpec.incrementAndGet();
    }

    public static void noteRender2DCreate() {
        if (!active) {
            return;
        }
        render2dCreates.incrementAndGet();
    }

    public static void noteOverlayCall() {
        if (!active) {
            return;
        }
        hudOverlayCalls.incrementAndGet();
    }

    public static void noteVisit(String name) {
        if (!active) {
            return;
        }
        framesVisited.incrementAndGet();
        if (name != null) {
            perFrameVisits.computeIfAbsent(name, ignored -> new java.util.concurrent.atomic.AtomicInteger()).incrementAndGet();
        }
    }

    public static void noteDraw(String name) {
        if (!active) {
            return;
        }
        framesDrawn.incrementAndGet();
        if (name != null) {
            perFrameDraws.computeIfAbsent(name, ignored -> new java.util.concurrent.atomic.AtomicInteger()).incrementAndGet();
        }
    }

    public static String summary() {
        StringJoiner joiner = new StringJoiner(", ");
        joiner.add("preTick=" + preTick.get());
        joiner.add("postTick=" + postTick.get());
        joiner.add("preMotion=" + preMotion.get());
        joiner.add("preMove=" + preMove.get());
        joiner.add("postMove=" + postMove.get());
        joiner.add("preEntityUpdate=" + preEntityUpdate.get());
        joiner.add("potionEffectCheck=" + potionEffectCheck.get());
        joiner.add("antiDebuffBlindnessSuppressed=" + antiDebuffBlindnessSuppressed.get());
        joiner.add("keyBindingState=" + keyBindingState.get());
        joiner.add("keyBindingStateCancelled=" + keyBindingStateCancelled.get());
        joiner.add("entityJoinWorld=" + entityJoinWorld.get());
        joiner.add("livingUpdate=" + livingUpdate.get());
        joiner.add("nameFormat=" + nameFormat.get());
        joiner.add("lastNameFormat=" + lastNameFormat);
        joiner.add("tabNameFormat=" + tabNameFormat.get());
        joiner.add("lastTabNameFormat=" + lastTabNameFormat);
        joiner.add("guiOpen=" + guiOpen.get());
        joiner.add("lastGuiScreen=" + lastGuiScreen);
        joiner.add("chatMessageRender=" + chatMessageRender.get());
        joiner.add("lastChatMessage=" + lastChatMessage);
        joiner.add("lastEntityJoinType=" + lastEntityJoinType);
        joiner.add("setSprinting=" + setSprinting.get());
        joiner.add("setSprintingCancelled=" + setSprintingCancelled.get());
        joiner.add("threadBoundPreTick=" + threadBoundPreTick.get());
        joiner.add("threadBoundPostTick=" + threadBoundPostTick.get());
        joiner.add("packetReceive=" + packetReceive.get());
        joiner.add("packetSend=" + packetSend.get());
        joiner.add("preAttack=" + preAttack.get());
        joiner.add("postAttack=" + postAttack.get());
        joiner.add("clickMouse=" + clickMouse.get());
        joiner.add("rightClickMouse=" + rightClickMouse.get());
        joiner.add("mouseOverUpdate=" + mouseOverUpdate.get());
        joiner.add("preEntityRendererMouseUpdate=" + preEntityRendererMouseUpdate.get());
        joiner.add("entityRendererMouseUpdate=" + entityRendererMouseUpdate.get());
        joiner.add("postEntityRendererMouseUpdate=" + postEntityRendererMouseUpdate.get());
        joiner.add("freeLookPreApplied=" + freeLookPreApplied.get());
        joiner.add("freeLookPostRestored=" + freeLookPostRestored.get());
        joiner.add("entityRenderState=" + entityRenderState.get());
        joiner.add("nameTagsSuppressed=" + nameTagsSuppressed.get());
        joiner.add("playerUseItem=" + playerUseItem.get());
        joiner.add("windowClick=" + windowClick.get());
        joiner.add("render3D=" + render3D.get());
        joiner.add("preWorldPass=" + preWorldPass.get());
        joiner.add("postWorldPass=" + postWorldPass.get());
        joiner.add("nameTagsRender3D=" + nameTagsRender3D.get());
        joiner.add("nameTagsDrawn=" + nameTagsDrawn.get());
        joiner.add("nameTagsFailure=" + lastNameTagsFailure);
        joiner.add("preRenderEntity=" + preRenderEntity.get());
        joiner.add("submitEntity=" + submitEntity.get());
        joiner.add("renderPlayer=" + renderPlayer.get());
        joiner.add("renderPlayerPost=" + renderPlayerPost.get());
        joiner.add("renderHand=" + renderHand.get());
        joiner.add("esp3DRender=" + esp3DRender.get());
        joiner.add("esp3DBox=" + esp3DBox.get());
        joiner.add("esp2DPreRenderLiving=" + esp2DPreRenderLiving.get());
        joiner.add("esp2DBounds=" + esp2DBounds.get());
        joiner.add("esp2DDrawn=" + esp2DDrawn.get());
        joiner.add("espOutlineEntity=" + espOutlineEntity.get());
        joiner.add("skeletonPost=" + skeletonPost.get());
        joiner.add("skeletonDrawn=" + skeletonDrawn.get());
        joiner.add("tracersRender=" + tracersRender.get());
        joiner.add("tracersEntries=" + tracersEntries.get());
        joiner.add("fogDensity=" + fogDensity.get());
        joiner.add("fogCleared=" + fogCleared.get());
        joiner.add("bedBreakerUpdate=" + bedBreakerUpdate.get());
        joiner.add("preRenderPlayerSpec=" + preRenderPlayerSpec.get());
        joiner.add("render2d=" + render2dCreates.get());
        joiner.add("overlay=" + hudOverlayCalls.get());
        joiner.add("visits=" + framesVisited.get());
        joiner.add("draws=" + framesDrawn.get());
        perFrameDraws.forEach((key, value) -> joiner.add(key + "=" + value.get()));
        return joiner.toString();
    }

    public static void reset() {
        preTick.set(0);
        postTick.set(0);
        preMotion.set(0);
        preMove.set(0);
        postMove.set(0);
        preEntityUpdate.set(0);
        potionEffectCheck.set(0);
        antiDebuffBlindnessSuppressed.set(0);
        keyBindingState.set(0);
        keyBindingStateCancelled.set(0);
        entityJoinWorld.set(0);
        livingUpdate.set(0);
        nameFormat.set(0);
        lastNameFormat = null;
        tabNameFormat.set(0);
        lastTabNameFormat = null;
        guiOpen.set(0);
        lastGuiScreen = null;
        chatMessageRender.set(0);
        lastChatMessage = null;
        lastEntityJoinType = null;
        setSprinting.set(0);
        setSprintingCancelled.set(0);
        threadBoundPreTick.set(0);
        threadBoundPostTick.set(0);
        packetReceive.set(0);
        packetSend.set(0);
        preAttack.set(0);
        postAttack.set(0);
        clickMouse.set(0);
        rightClickMouse.set(0);
        mouseOverUpdate.set(0);
        preEntityRendererMouseUpdate.set(0);
        entityRendererMouseUpdate.set(0);
        postEntityRendererMouseUpdate.set(0);
        freeLookPreApplied.set(0);
        freeLookPostRestored.set(0);
        entityRenderState.set(0);
        nameTagsSuppressed.set(0);
        playerUseItem.set(0);
        windowClick.set(0);
        render3D.set(0);
        preWorldPass.set(0);
        postWorldPass.set(0);
        nameTagsRender3D.set(0);
        nameTagsDrawn.set(0);
        lastNameTagsFailure = null;
        preRenderEntity.set(0);
        submitEntity.set(0);
        renderPlayer.set(0);
        renderPlayerPost.set(0);
        renderHand.set(0);
        esp3DRender.set(0);
        esp3DBox.set(0);
        esp2DPreRenderLiving.set(0);
        esp2DBounds.set(0);
        esp2DDrawn.set(0);
        espOutlineEntity.set(0);
        skeletonPost.set(0);
        skeletonDrawn.set(0);
        tracersRender.set(0);
        tracersEntries.set(0);
        fogDensity.set(0);
        fogCleared.set(0);
        lastFogType = null;
        lastFogVanillaEnvironmentalStart = 0.0f;
        lastFogVanillaEnvironmentalEnd = 0.0f;
        lastFogClearedEnvironmentalStart = 0.0f;
        lastFogClearedEnvironmentalEnd = 0.0f;
        bedBreakerUpdate.set(0);
        preRenderPlayerSpec.set(0);
        render2dCreates.set(0);
        hudOverlayCalls.set(0);
        framesVisited.set(0);
        framesDrawn.set(0);
        perFrameDraws.clear();
        perFrameVisits.clear();
        active = true;
    }
}
