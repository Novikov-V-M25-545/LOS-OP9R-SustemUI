package com.android.systemui.dialog.ui.composable;

import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.TextStyle;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AlertDialogContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;

    public /* synthetic */ AlertDialogContentKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Function2 function2 = this.f$0;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.dialog.ui.composable.AlertDialogContent.<anonymous>.<anonymous>.<anonymous> (AlertDialogContent.kt:73)");
                    }
                    function2.invoke(composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.dialog.ui.composable.AlertDialogContent.<anonymous>.<anonymous> (AlertDialogContent.kt:82)");
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                    }
                    Typography typography = (Typography) composer2.consume(TypographyKt.LocalTypography);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    TextStyle textStyleM683copyp1EtxEg$default = TextStyle.m683copyp1EtxEg$default(typography.headlineSmall, 0L, 0L, null, null, 0L, 0L, null, 16744447);
                    AlertDialogContentKt$$ExternalSyntheticLambda0 alertDialogContentKt$$ExternalSyntheticLambda0 = new AlertDialogContentKt$$ExternalSyntheticLambda0(3);
                    alertDialogContentKt$$ExternalSyntheticLambda0.f$0 = function2;
                    VarHandle.storeStoreFence();
                    TextKt.ProvideTextStyle(textStyleM683copyp1EtxEg$default, ComposableLambdaKt.rememberComposableLambda(-1962308166, true, alertDialogContentKt$$ExternalSyntheticLambda0, composer2, 54), composer2, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            case 2:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composer3.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.dialog.ui.composable.AlertDialogContent.<anonymous>.<anonymous>.<anonymous> (AlertDialogContent.kt:94)");
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                    }
                    Typography typography2 = (Typography) composer3.consume(TypographyKt.LocalTypography);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    TextStyle textStyleM683copyp1EtxEg$default2 = TextStyle.m683copyp1EtxEg$default(typography2.bodyMedium, 0L, 0L, null, null, 0L, 0L, null, 16744447);
                    AlertDialogContentKt$$ExternalSyntheticLambda0 alertDialogContentKt$$ExternalSyntheticLambda02 = new AlertDialogContentKt$$ExternalSyntheticLambda0(4);
                    alertDialogContentKt$$ExternalSyntheticLambda02.f$0 = function2;
                    VarHandle.storeStoreFence();
                    TextKt.ProvideTextStyle(textStyleM683copyp1EtxEg$default2, ComposableLambdaKt.rememberComposableLambda(631820468, true, alertDialogContentKt$$ExternalSyntheticLambda02, composer3, 54), composer3, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            case 3:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!composer4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    composer4.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.dialog.ui.composable.AlertDialogContent.<anonymous>.<anonymous>.<anonymous> (AlertDialogContent.kt:85)");
                    }
                    function2.invoke(composer4, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            default:
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!composer5.shouldExecute((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    composer5.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.dialog.ui.composable.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialogContent.kt:97)");
                    }
                    function2.invoke(composer5, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
