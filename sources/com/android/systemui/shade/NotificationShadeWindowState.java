package com.android.systemui.shade;

import com.android.systemui.common.buffer.RingBuffer;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShadeWindowState {
    public static final List TABLE_HEADERS = Arrays.asList("keyguardShowing", "keyguardOccluded", "keyguardNeedsInput", "panelVisible", "panelExpanded", "notificationShadeFocusable", "glanceableHubShowing", "glanceableHubOrientationAware", "bouncerShowing", "keyguardFadingAway", "keyguardGoingAway", "qsExpanded", "headsUpShowing", "lightRevealScrimOpaque", "pendingDisplayChange", "isSwitchingUsers", "forceCollapsed", "forceDozeBrightness", "forceUserActivity", "launchingActivity", "backdropShowing", "notTouchable", "forceOpenTokens", "statusBarState", "remoteInputActive", "forcePluginOpen", "dozing", "scrimsVisibility", "backgroundBlurRadius", "communalVisible", "isOnOrGoingToDream");
    public final Lazy asStringList$delegate;
    public int backgroundBlurRadius;
    public boolean bouncerShowing;
    public boolean communalVisible;
    public boolean dozing;
    public boolean dreaming;
    public boolean forceDozeBrightness;
    public boolean forceHideAfterActivityLaunch;
    public final Set forceOpenTokens;
    public boolean forcePluginOpen;
    public boolean forceWindowCollapsed;
    public boolean glanceableHubShowing;
    public boolean headsUpNotificationShowing;
    public boolean isOnOrGoingToDream;
    public boolean isSwitchingUsers;
    public boolean keyguardFadingAway;
    public boolean keyguardGoingAway;
    public boolean keyguardNeedsInput;
    public boolean keyguardOccluded;
    public boolean keyguardShowing;
    public boolean launchingActivityFromNotification;
    public boolean lightRevealScrimOpaque;
    public boolean notificationShadeFocusable;
    public boolean panelVisible;
    public boolean qsExpanded;
    public boolean remoteInputActive;
    public int scrimsVisibility;
    public boolean shadeOrQsExpanded;
    public int statusBarState;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Buffer {
        public RingBuffer buffer;
    }

    public NotificationShadeWindowState() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.keyguardShowing = false;
        this.keyguardOccluded = false;
        this.keyguardNeedsInput = false;
        this.panelVisible = false;
        this.shadeOrQsExpanded = false;
        this.notificationShadeFocusable = false;
        this.bouncerShowing = false;
        this.glanceableHubShowing = false;
        this.keyguardFadingAway = false;
        this.keyguardGoingAway = false;
        this.qsExpanded = false;
        this.headsUpNotificationShowing = false;
        this.lightRevealScrimOpaque = false;
        this.isSwitchingUsers = false;
        this.forceWindowCollapsed = false;
        this.forceDozeBrightness = false;
        this.launchingActivityFromNotification = false;
        this.forceHideAfterActivityLaunch = false;
        this.forceOpenTokens = linkedHashSet;
        this.statusBarState = 0;
        this.remoteInputActive = false;
        this.forcePluginOpen = false;
        this.dozing = false;
        this.dreaming = false;
        this.scrimsVisibility = 0;
        this.backgroundBlurRadius = 0;
        this.communalVisible = false;
        this.isOnOrGoingToDream = false;
        NotificationShadeWindowState$$ExternalSyntheticLambda0 notificationShadeWindowState$$ExternalSyntheticLambda0 = new NotificationShadeWindowState$$ExternalSyntheticLambda0();
        notificationShadeWindowState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.asStringList$delegate = LazyKt__LazyJVMKt.lazy(notificationShadeWindowState$$ExternalSyntheticLambda0);
    }

    public final boolean isKeyguardShowingAndNotOccluded() {
        return this.keyguardShowing && !this.keyguardOccluded;
    }
}
