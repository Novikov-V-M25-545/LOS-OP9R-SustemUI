package com.android.systemui.qs.panels.ui.dialog;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ComposableSingletons$QSResetDialogDelegateKt {

    /* JADX INFO: renamed from: lambda$-1910124833, reason: not valid java name */
    public static final ComposableLambda f51lambda$1910124833;

    /* JADX INFO: renamed from: lambda$-1974505458, reason: not valid java name */
    public static final ComposableLambda f52lambda$1974505458;

    /* JADX INFO: renamed from: lambda$-2137619221, reason: not valid java name */
    public static final ComposableLambda f53lambda$2137619221;
    public static final ComposableLambda lambda$2017574447;

    static {
        final int i = 0;
        lambda$2017574447 = ComposableLambdaKt.composableLambdaInstance(2017574447, false, new Function2() { // from class: com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = i;
                Unit unit = Unit.INSTANCE;
                switch (i2) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt.lambda$2017574447.<anonymous> (QSResetDialogDelegate.kt:77)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer, R.string.qs_edit_mode_reset_dialog_title), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt.lambda$-1974505458.<anonymous> (QSResetDialogDelegate.kt:79)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer2, R.string.qs_edit_mode_reset_dialog_content), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer2, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                }
                return unit;
            }
        });
        final int i2 = 1;
        f52lambda$1974505458 = ComposableLambdaKt.composableLambdaInstance(-1974505458, false, new Function2() { // from class: com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i22 = i2;
                Unit unit = Unit.INSTANCE;
                switch (i22) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt.lambda$2017574447.<anonymous> (QSResetDialogDelegate.kt:77)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer, R.string.qs_edit_mode_reset_dialog_title), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt.lambda$-1974505458.<anonymous> (QSResetDialogDelegate.kt:79)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer2, R.string.qs_edit_mode_reset_dialog_content), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer2, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                }
                return unit;
            }
        });
        final int i3 = 0;
        f53lambda$2137619221 = ComposableLambdaKt.composableLambdaInstance(-2137619221, false, new Function3() { // from class: com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i3) {
                    case 0:
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt.lambda$-2137619221.<anonymous> (QSResetDialogDelegate.kt:89)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer, android.R.string.ok), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt.lambda$-1910124833.<anonymous> (QSResetDialogDelegate.kt:94)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer2, android.R.string.cancel), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer2, 0, 0, 262142);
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
        });
        final int i4 = 1;
        f51lambda$1910124833 = ComposableLambdaKt.composableLambdaInstance(-1910124833, false, new Function3() { // from class: com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i4) {
                    case 0:
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt.lambda$-2137619221.<anonymous> (QSResetDialogDelegate.kt:89)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer, android.R.string.ok), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt.lambda$-1910124833.<anonymous> (QSResetDialogDelegate.kt:94)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer2, android.R.string.cancel), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer2, 0, 0, 262142);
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
        });
    }
}
