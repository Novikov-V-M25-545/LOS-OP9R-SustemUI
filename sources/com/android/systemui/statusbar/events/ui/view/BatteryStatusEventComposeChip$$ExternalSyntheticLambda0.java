package com.android.systemui.statusbar.events.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryStatusEventComposeChip$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    public /* synthetic */ BatteryStatusEventComposeChip$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        int i2 = 1;
        switch (i) {
            case 0:
                int i3 = this.f$0;
                int i4 = this.f$1;
                boolean z = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.statusbar.events.ui.view.BatteryStatusEventComposeChip.<anonymous>.<anonymous> (BatteryStatusEventComposeChip.kt:80)");
                    }
                    BatteryStatusEventComposeChip$$ExternalSyntheticLambda0 batteryStatusEventComposeChip$$ExternalSyntheticLambda0 = new BatteryStatusEventComposeChip$$ExternalSyntheticLambda0(i2);
                    batteryStatusEventComposeChip$$ExternalSyntheticLambda0.f$0 = i3;
                    batteryStatusEventComposeChip$$ExternalSyntheticLambda0.f$1 = i4;
                    batteryStatusEventComposeChip$$ExternalSyntheticLambda0.f$2 = z;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(378283126, true, batteryStatusEventComposeChip$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            default:
                int i5 = this.f$0;
                int i6 = this.f$1;
                boolean z2 = this.f$2;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.statusbar.events.ui.view.BatteryStatusEventComposeChip.<anonymous>.<anonymous>.<anonymous> (BatteryStatusEventComposeChip.kt:81)");
                    }
                    BatteryStatusEventComposeChipKt.BatteryAndPercentChip(i5, i6, z2, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
