package com.android.systemui.navigationbar.gestural;

import android.util.MathUtils;
import android.view.VelocityTracker;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackPanelController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fSmoothStep;
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Float f = (Float) obj;
                return Float.valueOf(f != null ? f.floatValue() : 0.0f);
            default:
                BackPanelController backPanelController = (BackPanelController) obj;
                if (backPanelController.velocityTracker == null) {
                    backPanelController.velocityTracker = VelocityTracker.obtain();
                }
                VelocityTracker velocityTracker = backPanelController.velocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.computeCurrentVelocity(1);
                    fSmoothStep = MathUtils.smoothStep(0.5f, 1.0f, Math.abs(velocityTracker.getXVelocity()));
                } else {
                    fSmoothStep = 10.0f;
                }
                return Float.valueOf(MathUtils.lerp(10.0f, 100.0f, 1 - fSmoothStep));
        }
    }
}
