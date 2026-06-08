package com.android.systemui.statusbar.phone;

import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.LightRevealScrim;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ScreenOffAnimation {
    void initialize(CentralSurfaces centralSurfaces, ShadeViewController shadeViewController, LightRevealScrim lightRevealScrim);

    boolean isAnimationPlaying();

    default boolean isKeyguardHideDelayed() {
        return false;
    }

    default boolean isKeyguardShowDelayed() {
        return false;
    }

    default boolean overrideNotificationsDozeAmount() {
        return false;
    }

    default boolean shouldAnimateDozingChange() {
        return true;
    }

    boolean shouldDelayDisplayDozeTransition();

    default boolean shouldDelayKeyguardShow() {
        return false;
    }

    default boolean shouldHideScrimOnWakeUp() {
        return false;
    }

    boolean shouldPlayAnimation();

    boolean shouldShowAodIconsWhenShade();

    boolean startAnimation();

    default void onAlwaysOnChanged(boolean z) {
    }

    default void onScrimOpaqueChanged(boolean z) {
    }
}
