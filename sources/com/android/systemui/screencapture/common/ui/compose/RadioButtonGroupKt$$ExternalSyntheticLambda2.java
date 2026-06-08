package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.IconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RadioButtonGroupKt$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ RadioButtonGroupItem f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        RadioButtonGroupItem radioButtonGroupItem = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        float f = RadioButtonGroupKt.ICON_SIZE;
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.common.ui.compose.RadioButtonGroup.<anonymous>.<anonymous>.<anonymous> (RadioButtonGroup.kt:83)");
            }
            Icon icon = radioButtonGroupItem.icon;
            String str = radioButtonGroupItem.label;
            if (icon != null && str != null) {
                composer.startReplaceGroup(622752683);
                Icon icon2 = radioButtonGroupItem.icon;
                Modifier.Companion companion = Modifier.Companion;
                IconKt.m947IconFNF3uiM(icon2, SizeKt.m139size3ABfNKs(companion, f), 0L, composer, 48, 4);
                SpacerKt.Spacer(SizeKt.m139size3ABfNKs(companion, Dp.m739constructorimpl(8)), composer, 6);
                TextKt.m310TextNvy7gAk(radioButtonGroupItem.label, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer, 0, 0, 262142);
                composer.endReplaceGroup();
            } else if (icon != null) {
                composer.startReplaceGroup(622961344);
                IconKt.m947IconFNF3uiM(radioButtonGroupItem.icon, SizeKt.m139size3ABfNKs(Modifier.Companion, f), 0L, composer, 48, 4);
                composer.endReplaceGroup();
            } else {
                if (str != null) {
                    composer.startReplaceGroup(623087979);
                    TextKt.m310TextNvy7gAk(radioButtonGroupItem.label, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer, 0, 0, 262142);
                    composer = composer;
                } else {
                    composer.startReplaceGroup(619442627);
                }
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
