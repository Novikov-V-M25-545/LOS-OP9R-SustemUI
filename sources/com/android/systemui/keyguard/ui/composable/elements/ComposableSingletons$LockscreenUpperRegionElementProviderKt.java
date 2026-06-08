package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ComposableSingletons$LockscreenUpperRegionElementProviderKt {

    /* JADX INFO: renamed from: lambda$-124168040, reason: not valid java name */
    public static final ComposableLambda f36lambda$124168040;

    /* JADX INFO: renamed from: lambda$-1828851610, reason: not valid java name */
    public static final ComposableLambda f37lambda$1828851610;

    /* JADX INFO: renamed from: lambda$-228599506, reason: not valid java name */
    public static final ComposableLambda f38lambda$228599506;
    public static final ComposableLambda lambda$365425393 = null;

    static {
        final int i = 0;
        f37lambda$1828851610 = ComposableLambdaKt.composableLambdaInstance(-1828851610, false, new Function3() { // from class: com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i) {
                    case 0:
                        LockscreenScope lockscreenScope = (LockscreenScope) obj;
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= composer.changed(lockscreenScope) ? 4 : 2;
                        }
                        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-1828851610.<anonymous> (LockscreenUpperRegionElementProvider.kt:184)");
                            }
                            LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer, (iIntValue & 14) | 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    case 1:
                        LockscreenScope lockscreenScope2 = (LockscreenScope) obj;
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if ((iIntValue2 & 6) == 0) {
                            iIntValue2 |= composer2.changed(lockscreenScope2) ? 4 : 2;
                        }
                        if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-228599506.<anonymous> (LockscreenUpperRegionElementProvider.kt:273)");
                            }
                            LockscreenScope.Companion.LockscreenElement(lockscreenScope2, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer2, (iIntValue2 & 14) | 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                    case 2:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$365425393.<anonymous> (LockscreenUpperRegionElementProvider.kt:361)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer3.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer4 = (Composer) obj2;
                        int iIntValue4 = ((Integer) obj3).intValue();
                        if (composer4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-124168040.<anonymous> (LockscreenUpperRegionElementProvider.kt:362)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer4.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i2 = 1;
        f38lambda$228599506 = ComposableLambdaKt.composableLambdaInstance(-228599506, false, new Function3() { // from class: com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i2) {
                    case 0:
                        LockscreenScope lockscreenScope = (LockscreenScope) obj;
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= composer.changed(lockscreenScope) ? 4 : 2;
                        }
                        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-1828851610.<anonymous> (LockscreenUpperRegionElementProvider.kt:184)");
                            }
                            LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer, (iIntValue & 14) | 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    case 1:
                        LockscreenScope lockscreenScope2 = (LockscreenScope) obj;
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if ((iIntValue2 & 6) == 0) {
                            iIntValue2 |= composer2.changed(lockscreenScope2) ? 4 : 2;
                        }
                        if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-228599506.<anonymous> (LockscreenUpperRegionElementProvider.kt:273)");
                            }
                            LockscreenScope.Companion.LockscreenElement(lockscreenScope2, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer2, (iIntValue2 & 14) | 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                    case 2:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$365425393.<anonymous> (LockscreenUpperRegionElementProvider.kt:361)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer3.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer4 = (Composer) obj2;
                        int iIntValue4 = ((Integer) obj3).intValue();
                        if (composer4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-124168040.<anonymous> (LockscreenUpperRegionElementProvider.kt:362)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer4.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i3 = 2;
        ComposableLambdaKt.composableLambdaInstance(365425393, false, new Function3() { // from class: com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i3) {
                    case 0:
                        LockscreenScope lockscreenScope = (LockscreenScope) obj;
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= composer.changed(lockscreenScope) ? 4 : 2;
                        }
                        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-1828851610.<anonymous> (LockscreenUpperRegionElementProvider.kt:184)");
                            }
                            LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer, (iIntValue & 14) | 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    case 1:
                        LockscreenScope lockscreenScope2 = (LockscreenScope) obj;
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if ((iIntValue2 & 6) == 0) {
                            iIntValue2 |= composer2.changed(lockscreenScope2) ? 4 : 2;
                        }
                        if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-228599506.<anonymous> (LockscreenUpperRegionElementProvider.kt:273)");
                            }
                            LockscreenScope.Companion.LockscreenElement(lockscreenScope2, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer2, (iIntValue2 & 14) | 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                    case 2:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$365425393.<anonymous> (LockscreenUpperRegionElementProvider.kt:361)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer3.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer4 = (Composer) obj2;
                        int iIntValue4 = ((Integer) obj3).intValue();
                        if (composer4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-124168040.<anonymous> (LockscreenUpperRegionElementProvider.kt:362)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer4.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i4 = 3;
        f36lambda$124168040 = ComposableLambdaKt.composableLambdaInstance(-124168040, false, new Function3() { // from class: com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i4) {
                    case 0:
                        LockscreenScope lockscreenScope = (LockscreenScope) obj;
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= composer.changed(lockscreenScope) ? 4 : 2;
                        }
                        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-1828851610.<anonymous> (LockscreenUpperRegionElementProvider.kt:184)");
                            }
                            LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer, (iIntValue & 14) | 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    case 1:
                        LockscreenScope lockscreenScope2 = (LockscreenScope) obj;
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if ((iIntValue2 & 6) == 0) {
                            iIntValue2 |= composer2.changed(lockscreenScope2) ? 4 : 2;
                        }
                        if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-228599506.<anonymous> (LockscreenUpperRegionElementProvider.kt:273)");
                            }
                            LockscreenScope.Companion.LockscreenElement(lockscreenScope2, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer2, (iIntValue2 & 14) | 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                    case 2:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$365425393.<anonymous> (LockscreenUpperRegionElementProvider.kt:361)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer3.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer4 = (Composer) obj2;
                        int iIntValue4 = ((Integer) obj3).intValue();
                        if (composer4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-124168040.<anonymous> (LockscreenUpperRegionElementProvider.kt:362)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer4.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
    }
}
