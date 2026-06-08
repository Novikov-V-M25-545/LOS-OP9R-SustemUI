package com.android.systemui.keyguard.ui.view.layout.blueprints;

import com.android.systemui.keyguard.shared.model.KeyguardSection;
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
import java.util.Optional;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SplitShadeKeyguardBlueprint$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AccessibilityActionsSection f$0;
    public /* synthetic */ DefaultIndicationAreaSection f$1;
    public /* synthetic */ SmartspaceSection f$10;
    public /* synthetic */ AodBurnInSection f$11;
    public /* synthetic */ ClockSection f$12;
    public /* synthetic */ KeyguardSliceViewSection f$13;
    public /* synthetic */ SplitShadeMediaSection f$14;
    public /* synthetic */ DefaultDeviceEntrySection f$15;
    public /* synthetic */ DefaultShortcutsSection f$2;
    public /* synthetic */ Optional f$3;
    public /* synthetic */ DefaultSettingsPopupMenuSection f$4;
    public /* synthetic */ DefaultStatusBarSection f$5;
    public /* synthetic */ SplitShadeNotificationStackScrollLayoutSection f$6;
    public /* synthetic */ SplitShadeGuidelines f$7;
    public /* synthetic */ AodPromotedNotificationSection f$8;
    public /* synthetic */ AodNotificationIconsSection f$9;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ArraysKt.filterNotNull(new KeyguardSection[]{this.f$0, this.f$1, this.f$2, this.f$3.orElse(null), this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$12, this.f$13, this.f$14, this.f$15});
    }
}
