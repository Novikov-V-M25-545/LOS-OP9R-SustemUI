package com.android.systemui.keyguard.ui.transitions;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlanceableHubBlurProvider$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BlurConfig f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        BlurConfig blurConfig = this.f$0;
        switch (i) {
            case 0:
                blurConfig.getClass();
                return Unit.INSTANCE;
            case 1:
                return Float.valueOf(blurConfig.maxBlurRadiusPx);
            case 2:
                blurConfig.getClass();
                return Float.valueOf(0.0f);
            case 3:
                blurConfig.getClass();
                return Unit.INSTANCE;
            case 4:
                blurConfig.getClass();
                return Float.valueOf(0.0f);
            default:
                return Float.valueOf(blurConfig.maxBlurRadiusPx);
        }
    }
}
