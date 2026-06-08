package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryGlyph;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnifiedBatteryKt$$ExternalSyntheticLambda9 implements Function2 {
    public /* synthetic */ BatteryGlyph f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Modifier f$7;
    public /* synthetic */ String f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BatteryGlyph batteryGlyph = this.f$0;
        Function0 function0 = this.f$1;
        Function0 function02 = this.f$2;
        Function0 function03 = this.f$3;
        Function0 function04 = this.f$4;
        Function0 function05 = this.f$5;
        Function0 function06 = this.f$6;
        Modifier modifier = this.f$7;
        String str = this.f$8;
        int i = this.f$9;
        ((Integer) obj2).getClass();
        UnifiedBatteryKt.BatteryLayout(batteryGlyph, function0, function02, function03, function04, function05, function06, modifier, str, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
