package com.android.systemui.keyguard.ui.composable.blueprint;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.ui.composable.elements.AodNotificationIconsElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.AodPromotedNotificationAreaElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.ClockRegionElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.IndicationAreaElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.LockIconElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenLowerRegionElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.SettingsMenuElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.StatusBarElementProvider;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultBlueprint implements ComposableLockscreenSceneBlueprint {
    public AodBurnInViewModel aodBurnInViewModel;
    public AodNotificationIconsElementProvider aodNotificationIconElementProvider;
    public AodPromotedNotificationAreaElementProvider aodPromotedNotificationElementProvider;
    public ClockRegionElementProvider clockRegionElementProvider;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass101 elementFactoryBuilder;
    public IndicationAreaElementProvider indicationAreaElementProvider;
    public KeyguardClockViewModel keyguardClockViewModel;
    public LockIconElementProvider lockIconElementProvider;
    public LockscreenLowerRegionElementProvider lowerRegionElementProvider;
    public MediaElementProvider mediaElementProvider;
    public NotificationStackElementProvider notificationStackElementProvider;
    public SettingsMenuElementProvider settingsMenuElementProvider;
    public ShortcutElementProvider shortcutElementProvider;
    public SmartspaceElementProvider smartspaceElementProvider;
    public StatusBarElementProvider statusBarElementProvider;
    public LockscreenUpperRegionElementProvider upperRegionElementProvider;

    @Override // com.android.systemui.keyguard.ui.composable.blueprint.ComposableLockscreenSceneBlueprint
    public final String getId() {
        return "default";
    }
}
