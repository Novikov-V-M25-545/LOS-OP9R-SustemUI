package com.android.systemui.shade;

import com.android.systemui.statusbar.StatusBarState;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationShadeWindowState$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationShadeWindowState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationShadeWindowState notificationShadeWindowState = this.f$0;
        return Arrays.asList(String.valueOf(notificationShadeWindowState.keyguardShowing), String.valueOf(notificationShadeWindowState.keyguardOccluded), String.valueOf(notificationShadeWindowState.keyguardNeedsInput), String.valueOf(notificationShadeWindowState.panelVisible), String.valueOf(notificationShadeWindowState.shadeOrQsExpanded), String.valueOf(notificationShadeWindowState.notificationShadeFocusable), String.valueOf(notificationShadeWindowState.bouncerShowing), String.valueOf(notificationShadeWindowState.glanceableHubShowing), String.valueOf(false), String.valueOf(notificationShadeWindowState.keyguardFadingAway), String.valueOf(notificationShadeWindowState.keyguardGoingAway), String.valueOf(notificationShadeWindowState.qsExpanded), String.valueOf(notificationShadeWindowState.headsUpNotificationShowing), String.valueOf(notificationShadeWindowState.lightRevealScrimOpaque), String.valueOf(false), String.valueOf(notificationShadeWindowState.isSwitchingUsers), String.valueOf(notificationShadeWindowState.forceWindowCollapsed), String.valueOf(notificationShadeWindowState.forceDozeBrightness), String.valueOf(false), String.valueOf(notificationShadeWindowState.launchingActivityFromNotification), String.valueOf(false), String.valueOf(false), notificationShadeWindowState.forceOpenTokens.toString(), StatusBarState.toString(notificationShadeWindowState.statusBarState), String.valueOf(notificationShadeWindowState.remoteInputActive), String.valueOf(notificationShadeWindowState.forcePluginOpen), String.valueOf(notificationShadeWindowState.dozing), String.valueOf(notificationShadeWindowState.scrimsVisibility), String.valueOf(notificationShadeWindowState.backgroundBlurRadius), String.valueOf(notificationShadeWindowState.communalVisible), String.valueOf(notificationShadeWindowState.isOnOrGoingToDream));
    }
}
