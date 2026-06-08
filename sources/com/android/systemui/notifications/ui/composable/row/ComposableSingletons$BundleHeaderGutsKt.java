package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ComposableSingletons$BundleHeaderGutsKt {

    /* JADX INFO: renamed from: lambda$-1338213656, reason: not valid java name */
    public static final ComposableLambda f40lambda$1338213656;

    /* JADX INFO: renamed from: lambda$-693099887, reason: not valid java name */
    public static final ComposableLambda f41lambda$693099887;

    static {
        final int i = 0;
        f41lambda$693099887 = ComposableLambdaKt.composableLambdaInstance(-693099887, false, new Function2() { // from class: com.android.systemui.notifications.ui.composable.row.ComposableSingletons$BundleHeaderGutsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Composer composer = (Composer) obj;
                Integer num = (Integer) obj2;
                switch (i) {
                    case 0:
                        int iIntValue = num.intValue();
                        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.ComposableSingletons$BundleHeaderGutsKt.lambda$-693099887.<anonymous> (BundleHeaderGuts.kt:157)");
                            }
                            IconKt.m270Iconww6aTOc(CheckKt.getCheck(), (String) null, SizeKt.m139size3ABfNKs(Modifier.Companion, SwitchDefaults.IconSize), 0L, composer, 48, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        int iIntValue2 = num.intValue();
                        if (composer.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.ComposableSingletons$BundleHeaderGutsKt.lambda$-1338213656.<anonymous> (BundleHeaderGuts.kt:165)");
                            }
                            IconKt.m270Iconww6aTOc(CloseKt.getClose(), (String) null, SizeKt.m139size3ABfNKs(Modifier.Companion, SwitchDefaults.IconSize), 0L, composer, 48, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i2 = 1;
        f40lambda$1338213656 = ComposableLambdaKt.composableLambdaInstance(-1338213656, false, new Function2() { // from class: com.android.systemui.notifications.ui.composable.row.ComposableSingletons$BundleHeaderGutsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Composer composer = (Composer) obj;
                Integer num = (Integer) obj2;
                switch (i2) {
                    case 0:
                        int iIntValue = num.intValue();
                        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.ComposableSingletons$BundleHeaderGutsKt.lambda$-693099887.<anonymous> (BundleHeaderGuts.kt:157)");
                            }
                            IconKt.m270Iconww6aTOc(CheckKt.getCheck(), (String) null, SizeKt.m139size3ABfNKs(Modifier.Companion, SwitchDefaults.IconSize), 0L, composer, 48, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        int iIntValue2 = num.intValue();
                        if (composer.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.ComposableSingletons$BundleHeaderGutsKt.lambda$-1338213656.<anonymous> (BundleHeaderGuts.kt:165)");
                            }
                            IconKt.m270Iconww6aTOc(CloseKt.getClose(), (String) null, SizeKt.m139size3ABfNKs(Modifier.Companion, SwitchDefaults.IconSize), 0L, composer, 48, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
    }
}
