package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.compose.LoadingIconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecordDetailsSettingsKt$$ExternalSyntheticLambda13 implements Function3 {
    public /* synthetic */ State f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        State state = this.f$0;
        String str = this.f$1;
        boolean z = this.f$2;
        Function1 function1 = this.f$3;
        RowScope rowScope = (RowScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(rowScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.RichSwitch.<anonymous> (RecordDetailsSettings.kt:154)");
            }
            Icon icon = (Icon) state.getValue();
            Modifier.Companion companion = Modifier.Companion;
            float f = 8;
            LoadingIconKt.m2543LoadingIconFNF3uiM(icon, PaddingKt.m124padding3ABfNKs(SizeKt.m139size3ABfNKs(companion, Dp.m739constructorimpl(40)), Dp.m739constructorimpl(f)), 0L, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composer.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextKt.m310TextNvy7gAk(str, BasicMarqueeKt.m33basicMarquee1Mj1MLw$default(RowScope.weight$default(rowScope, PaddingKt.m126paddingVpY3zN4$default(companion, Dp.m739constructorimpl(f), 0.0f, 2, null), 1.0f, false, 2, null), 0, 0, 63), 0L, 0L, null, 0L, null, 0L, 0, false, 2, 0, typography.titleSmall, composer, 0, 24576, 114684);
            SwitchKt.Switch(z, function1, null, null, false, null, composer, 0, 124);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
