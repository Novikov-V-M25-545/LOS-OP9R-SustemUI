package com.android.systemui.statusbar.policy.ui.dialog;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ComposableSingletons$ModesDialogDelegateKt {

    /* JADX INFO: renamed from: lambda$-1945132068, reason: not valid java name */
    public static final ComposableLambda f62lambda$1945132068;

    /* JADX INFO: renamed from: lambda$-737282209, reason: not valid java name */
    public static final ComposableLambda f63lambda$737282209;
    public static final ComposableLambda lambda$1888397592 = ComposableLambdaKt.composableLambdaInstance(1888397592, false, new ComposableSingletons$ModesDialogDelegateKt$$ExternalSyntheticLambda0());

    static {
        final int i = 0;
        f62lambda$1945132068 = ComposableLambdaKt.composableLambdaInstance(-1945132068, false, new Function3() { // from class: com.android.systemui.statusbar.policy.ui.dialog.ComposableSingletons$ModesDialogDelegateKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i2 = i;
                Unit unit = Unit.INSTANCE;
                switch (i2) {
                    case 0:
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (!composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.statusbar.policy.ui.dialog.ComposableSingletons$ModesDialogDelegateKt.lambda$-1945132068.<anonymous> (ModesDialogDelegate.kt:143)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer, R.string.zen_modes_dialog_done), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if (!composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.statusbar.policy.ui.dialog.ComposableSingletons$ModesDialogDelegateKt.lambda$-737282209.<anonymous> (ModesDialogDelegate.kt:138)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer2, R.string.zen_modes_dialog_settings), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer2, 0, 0, 262142);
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
        f63lambda$737282209 = ComposableLambdaKt.composableLambdaInstance(-737282209, false, new Function3() { // from class: com.android.systemui.statusbar.policy.ui.dialog.ComposableSingletons$ModesDialogDelegateKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i22 = i2;
                Unit unit = Unit.INSTANCE;
                switch (i22) {
                    case 0:
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (!composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.statusbar.policy.ui.dialog.ComposableSingletons$ModesDialogDelegateKt.lambda$-1945132068.<anonymous> (ModesDialogDelegate.kt:143)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer, R.string.zen_modes_dialog_done), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if (!composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.statusbar.policy.ui.dialog.ComposableSingletons$ModesDialogDelegateKt.lambda$-737282209.<anonymous> (ModesDialogDelegate.kt:138)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer2, R.string.zen_modes_dialog_settings), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer2, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                }
                return unit;
            }
        });
    }
}
