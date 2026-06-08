package com.android.systemui.keyguard.ui.transitions;

import android.util.MathUtils;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlanceableHubBlurProvider$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BlurConfig f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        BlurConfig blurConfig = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i) {
            case 0:
                return Float.valueOf(MathUtils.lerp(blurConfig.maxBlurRadiusPx, 0.0f, fFloatValue));
            default:
                blurConfig.getClass();
                return Float.valueOf(MathUtils.lerp(0.0f, blurConfig.maxBlurRadiusPx, fFloatValue));
        }
    }
}
