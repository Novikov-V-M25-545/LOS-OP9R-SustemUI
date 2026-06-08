package com.android.systemui.keyguard.ui.view.layout.blueprints;

import com.android.systemui.keyguard.shared.model.KeyguardBlueprint;
import com.android.systemui.keyguard.ui.view.layout.sections.AccessibilityActionsSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AodBurnInSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AodNotificationIconsSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AodPromotedNotificationSection;
import com.android.systemui.keyguard.ui.view.layout.sections.ClockSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultDeviceEntrySection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultIndicationAreaSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultSettingsPopupMenuSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultShortcutsSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultStatusBarSection;
import com.android.systemui.keyguard.ui.view.layout.sections.KeyguardSliceViewSection;
import com.android.systemui.keyguard.ui.view.layout.sections.SmartspaceSection;
import com.android.systemui.keyguard.ui.view.layout.sections.SplitShadeGuidelines;
import com.android.systemui.keyguard.ui.view.layout.sections.SplitShadeMediaSection;
import com.android.systemui.keyguard.ui.view.layout.sections.SplitShadeNotificationStackScrollLayoutSection;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SplitShadeKeyguardBlueprint implements KeyguardBlueprint {
    public final Lazy sections$delegate;

    public SplitShadeKeyguardBlueprint(AccessibilityActionsSection accessibilityActionsSection, DefaultIndicationAreaSection defaultIndicationAreaSection, DefaultDeviceEntrySection defaultDeviceEntrySection, DefaultShortcutsSection defaultShortcutsSection, Optional optional, DefaultSettingsPopupMenuSection defaultSettingsPopupMenuSection, DefaultStatusBarSection defaultStatusBarSection, SplitShadeNotificationStackScrollLayoutSection splitShadeNotificationStackScrollLayoutSection, SplitShadeGuidelines splitShadeGuidelines, AodPromotedNotificationSection aodPromotedNotificationSection, AodNotificationIconsSection aodNotificationIconsSection, AodBurnInSection aodBurnInSection, ClockSection clockSection, SmartspaceSection smartspaceSection, SplitShadeMediaSection splitShadeMediaSection, KeyguardSliceViewSection keyguardSliceViewSection) {
        SplitShadeKeyguardBlueprint$$ExternalSyntheticLambda0 splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0 = new SplitShadeKeyguardBlueprint$$ExternalSyntheticLambda0();
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$0 = accessibilityActionsSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$1 = defaultIndicationAreaSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$2 = defaultShortcutsSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$3 = optional;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$4 = defaultSettingsPopupMenuSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$5 = defaultStatusBarSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$6 = splitShadeNotificationStackScrollLayoutSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$7 = splitShadeGuidelines;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$8 = aodPromotedNotificationSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$9 = aodNotificationIconsSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$10 = smartspaceSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$11 = aodBurnInSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$12 = clockSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$13 = keyguardSliceViewSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$14 = splitShadeMediaSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$15 = defaultDeviceEntrySection;
        VarHandle.storeStoreFence();
        this.sections$delegate = LazyKt__LazyJVMKt.lazy(splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardBlueprint
    public final String getId() {
        return "split-shade";
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardBlueprint
    public final List getSections() {
        return (List) this.sections$delegate.getValue();
    }
}
