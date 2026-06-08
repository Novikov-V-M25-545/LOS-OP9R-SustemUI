package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CommonTileKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function0 function0 = this.f$0;
        switch (i) {
            case 0:
                Object objInvoke = function0.invoke();
                TileBounceMotionTestKeys.INSTANCE.getClass();
                ((MotionTestValuesProviderNode.AnonymousClass1) obj).exportAs(objInvoke, TileBounceMotionTestKeys.BounceScale);
                break;
        }
        return Integer.valueOf(((Density) obj).mo52roundToPx0680j_4(((Dp) function0.invoke()).value));
    }
}
