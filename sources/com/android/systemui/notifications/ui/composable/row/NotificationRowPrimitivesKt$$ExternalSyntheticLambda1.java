package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.AnimatedState;
import com.android.compose.animation.scene.ElementScope;
import com.android.compose.animation.scene.SharedFloatType;
import com.android.compose.animation.scene.ValueKey;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowPrimitivesKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z = this.f$0;
        long j = this.f$1;
        ElementScope elementScope = (ElementScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(elementScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.Chevron.<anonymous> (NotificationRowPrimitives.kt:161)");
            }
            float f = z ? 0.0f : 180.0f;
            ValueKey valueKey = NotificationRowPrimitives$Values.ChevronRotation;
            int i = (iIntValue & 14) | 384;
            boolean z2 = (4 & 4) != 0;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.animation.scene.animateElementFloatAsState (AnimateSharedAsState.kt:146)");
            }
            Object objValueOf = Float.valueOf(f);
            int i2 = i >> 3;
            AnimatedState animatedStateAnimateElementValueAsState = elementScope.animateElementValueAsState(objValueOf, valueKey, SharedFloatType.INSTANCE, z2, composer, (i2 & 112) | (i2 & 14) | 384 | (i & 7168) | ((i << 12) & 57344));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            NotificationRowPrimitivesKt$$ExternalSyntheticLambda5 notificationRowPrimitivesKt$$ExternalSyntheticLambda5 = new NotificationRowPrimitivesKt$$ExternalSyntheticLambda5();
            notificationRowPrimitivesKt$$ExternalSyntheticLambda5.f$0 = animatedStateAnimateElementValueAsState;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda5.f$1 = j;
            VarHandle.storeStoreFence();
            elementScope.content(ComposableLambdaKt.rememberComposableLambda(-91831653, true, notificationRowPrimitivesKt$$ExternalSyntheticLambda5, composer, 54), composer, ((iIntValue << 3) & 112) | 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
