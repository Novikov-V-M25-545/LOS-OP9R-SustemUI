package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.ElementScope;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenElementFactoryImpl$$ExternalSyntheticLambda5 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseLockscreenElement f$0;

    public /* synthetic */ LockscreenElementFactoryImpl$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        int i2 = 3;
        Unit unit = Unit.INSTANCE;
        int i3 = 2;
        BaseLockscreenElement baseLockscreenElement = this.f$0;
        switch (i) {
            case 0:
                ElementScope elementScope = (ElementScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(elementScope) ? 4 : 2;
                }
                if (!composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl.LockscreenElement.<anonymous>.<anonymous>.<anonymous> (LockscreenElementFactoryImpl.kt:71)");
                    }
                    LockscreenElementFactoryImpl$$ExternalSyntheticLambda5 lockscreenElementFactoryImpl$$ExternalSyntheticLambda5 = new LockscreenElementFactoryImpl$$ExternalSyntheticLambda5(i2);
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda5.f$0 = baseLockscreenElement;
                    VarHandle.storeStoreFence();
                    elementScope.content(ComposableLambdaKt.rememberComposableLambda(-140062086, true, lockscreenElementFactoryImpl$$ExternalSyntheticLambda5, composer, 54), composer, ((iIntValue << 3) & 112) | 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            case 1:
                ElementScope elementScope2 = (ElementScope) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer2.changed(elementScope2) ? 4 : 2;
                }
                if (!composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl.LockscreenElement.<anonymous>.<anonymous>.<anonymous> (LockscreenElementFactoryImpl.kt:76)");
                    }
                    LockscreenElementFactoryImpl$$ExternalSyntheticLambda5 lockscreenElementFactoryImpl$$ExternalSyntheticLambda52 = new LockscreenElementFactoryImpl$$ExternalSyntheticLambda5(i3);
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda52.f$0 = baseLockscreenElement;
                    VarHandle.storeStoreFence();
                    elementScope2.content(ComposableLambdaKt.rememberComposableLambda(-1265080859, true, lockscreenElementFactoryImpl$$ExternalSyntheticLambda52, composer2, 54), composer2, ((iIntValue2 << 3) & 112) | 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            case 2:
                LockscreenScope lockscreenScope = (LockscreenScope) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= composer3.changed(lockscreenScope) ? 4 : 2;
                }
                if (!composer3.shouldExecute((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                    composer3.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl.LockscreenElement.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LockscreenElementFactoryImpl.kt:76)");
                    }
                    ((LockscreenElement) baseLockscreenElement).LockscreenElement(lockscreenScope, composer3, iIntValue3 & 14);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            default:
                LockscreenScope lockscreenScope2 = (LockscreenScope) obj;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= composer4.changed(lockscreenScope2) ? 4 : 2;
                }
                if (!composer4.shouldExecute((iIntValue4 & 19) != 18, iIntValue4 & 1)) {
                    composer4.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl.LockscreenElement.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LockscreenElementFactoryImpl.kt:71)");
                    }
                    ((MovableLockscreenElement) baseLockscreenElement).LockscreenElement(lockscreenScope2, composer4, iIntValue4 & 14);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
