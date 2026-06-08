package com.android.systemui.qs.external.ui.dialog;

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
public abstract class ComposableSingletons$TileRequestDialogDelegateKt {

    /* JADX INFO: renamed from: lambda$-1946186169, reason: not valid java name */
    public static final ComposableLambda f45lambda$1946186169;
    public static final ComposableLambda lambda$166264397 = ComposableLambdaKt.composableLambdaInstance(166264397, false, new ComposableSingletons$TileRequestDialogDelegateKt$$ExternalSyntheticLambda0());
    public static final ComposableLambda lambda$589079049;

    static {
        final int i = 0;
        lambda$589079049 = ComposableLambdaKt.composableLambdaInstance(589079049, false, new Function3() { // from class: com.android.systemui.qs.external.ui.dialog.ComposableSingletons$TileRequestDialogDelegateKt$$ExternalSyntheticLambda1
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
                                ComposerKt.traceEventStart("com.android.systemui.qs.external.ui.dialog.ComposableSingletons$TileRequestDialogDelegateKt.lambda$589079049.<anonymous> (TileRequestDialogDelegate.kt:104)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer, R.string.qs_tile_request_dialog_add), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer, 0, 0, 262142);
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
                                ComposerKt.traceEventStart("com.android.systemui.qs.external.ui.dialog.ComposableSingletons$TileRequestDialogDelegateKt.lambda$-1946186169.<anonymous> (TileRequestDialogDelegate.kt:114)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer2, R.string.qs_tile_request_dialog_not_add), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer2, 0, 0, 262142);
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
        f45lambda$1946186169 = ComposableLambdaKt.composableLambdaInstance(-1946186169, false, new Function3() { // from class: com.android.systemui.qs.external.ui.dialog.ComposableSingletons$TileRequestDialogDelegateKt$$ExternalSyntheticLambda1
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
                                ComposerKt.traceEventStart("com.android.systemui.qs.external.ui.dialog.ComposableSingletons$TileRequestDialogDelegateKt.lambda$589079049.<anonymous> (TileRequestDialogDelegate.kt:104)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer, R.string.qs_tile_request_dialog_add), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer, 0, 0, 262142);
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
                                ComposerKt.traceEventStart("com.android.systemui.qs.external.ui.dialog.ComposableSingletons$TileRequestDialogDelegateKt.lambda$-1946186169.<anonymous> (TileRequestDialogDelegate.kt:114)");
                            }
                            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer2, R.string.qs_tile_request_dialog_not_add), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer2, 0, 0, 262142);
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
