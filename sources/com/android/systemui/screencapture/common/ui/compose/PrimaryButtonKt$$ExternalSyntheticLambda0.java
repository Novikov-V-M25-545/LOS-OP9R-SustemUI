package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.IconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PrimaryButtonKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ Icon f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Icon icon = this.f$0;
        float f = this.f$1;
        String str = this.f$2;
        RowScope rowScope = (RowScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(rowScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.common.ui.compose.PrimaryButton.<anonymous> (PrimaryButton.kt:59)");
            }
            if (icon != null) {
                composer.startReplaceGroup(789074741);
                Modifier.Companion companion = Modifier.Companion;
                Modifier modifierM139size3ABfNKs = SizeKt.m139size3ABfNKs(companion, Dp.m739constructorimpl(20));
                Alignment.Companion.getClass();
                IconKt.m947IconFNF3uiM(icon, rowScope.align(modifierM139size3ABfNKs), 0L, composer, 0, 4);
                SpacerKt.Spacer(SizeKt.m139size3ABfNKs(companion, f), composer, 0);
            } else {
                composer.startReplaceGroup(786900432);
            }
            composer.endReplaceGroup();
            Modifier.Companion companion2 = Modifier.Companion;
            Alignment.Companion.getClass();
            TextKt.m310TextNvy7gAk(str, rowScope.align(companion2), 0L, 0L, null, 0L, null, 0L, 0, false, 1, 0, null, composer, 0, 24576, 245756);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
