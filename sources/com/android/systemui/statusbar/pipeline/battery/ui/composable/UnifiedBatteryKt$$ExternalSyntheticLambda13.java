package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryGlyph;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.PathSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnifiedBatteryKt$$ExternalSyntheticLambda13 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                BatteryGlyph batteryGlyph = (BatteryGlyph) this.f$0;
                Function0 function0 = this.f$1;
                Function0 function02 = this.f$2;
                Function0 function03 = this.f$3;
                Function0 function04 = this.f$4;
                Modifier modifier = this.f$5;
                String str = this.f$6;
                int i = this.f$7;
                ((Integer) obj2).getClass();
                UnifiedBatteryKt.CircleBatteryBody(batteryGlyph, function0, function02, function03, function04, modifier, str, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                PathSpec pathSpec = (PathSpec) this.f$0;
                Function0 function05 = this.f$1;
                Function0 function06 = this.f$2;
                Function0 function07 = this.f$3;
                Function0 function08 = this.f$4;
                Modifier modifier2 = this.f$5;
                String str2 = this.f$6;
                int i2 = this.f$7;
                ((Integer) obj2).getClass();
                UnifiedBatteryKt.BatteryBody(pathSpec, function05, function06, function07, function08, modifier2, str2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
