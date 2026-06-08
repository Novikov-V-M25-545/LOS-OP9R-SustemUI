package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.shade.shared.model.ShadeMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda3 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.WideLayout f$0;
    public /* synthetic */ LockscreenUpperRegionElementProvider f$1;

    public /* synthetic */ LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout = this.f$0;
                LockscreenUpperRegionElementProvider lockscreenUpperRegionElementProvider = this.f$1;
                LockscreenScope lockscreenScope = (LockscreenScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(lockscreenScope) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.Layout.<anonymous>.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:275)");
                    }
                    ShadeMode shadeMode = (ShadeMode) wideLayout.viewModel.shadeMode$delegate.getValue();
                    if (Intrinsics.areEqual(shadeMode, ShadeMode.Dual.INSTANCE)) {
                        composer.startReplaceGroup(-2062989789);
                        wideLayout.NotificationsStartLargeClock(lockscreenScope, null, composer, iIntValue & 14);
                        composer.endReplaceGroup();
                    } else if (Intrinsics.areEqual(shadeMode, ShadeMode.Split.INSTANCE)) {
                        composer.startReplaceGroup(-2062987423);
                        wideLayout.NotificationsEndLargeClock(lockscreenScope, null, composer, iIntValue & 14);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-2062985241);
                        composer.endReplaceGroup();
                        Logger.wtf$default(lockscreenUpperRegionElementProvider.logger, "WideLayout state is invalid", null, 2, null);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout2 = this.f$0;
                LockscreenUpperRegionElementProvider lockscreenUpperRegionElementProvider2 = this.f$1;
                LockscreenScope lockscreenScope2 = (LockscreenScope) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer2.changed(lockscreenScope2) ? 4 : 2;
                }
                if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.Layout.<anonymous>.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:282)");
                    }
                    ShadeMode shadeMode2 = (ShadeMode) wideLayout2.viewModel.shadeMode$delegate.getValue();
                    if (Intrinsics.areEqual(shadeMode2, ShadeMode.Dual.INSTANCE)) {
                        composer2.startReplaceGroup(775564452);
                        wideLayout2.NotificationsStartSmallClock(lockscreenScope2, null, composer2, iIntValue2 & 14);
                        composer2.endReplaceGroup();
                    } else if (Intrinsics.areEqual(shadeMode2, ShadeMode.Split.INSTANCE)) {
                        composer2.startReplaceGroup(775566818);
                        wideLayout2.NotificationsEndSmallClock(lockscreenScope2, null, composer2, iIntValue2 & 14);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(775569000);
                        composer2.endReplaceGroup();
                        Logger.wtf$default(lockscreenUpperRegionElementProvider2.logger, "WideLayout state is invalid", null, 2, null);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
