package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubToLockscreenTransitionViewModel$keyguardAlpha$1$1 implements Function1 {
    public /* synthetic */ CommunalSceneInteractor $communalSceneInteractor;
    public /* synthetic */ boolean $willRotate;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        if (this.$willRotate) {
            return Float.valueOf(!((Boolean) this.$communalSceneInteractor.rotatedToPortrait.$$delegate_0.getValue()).booleanValue() ? 0.0f : 1.0f);
        }
        return Float.valueOf(fFloatValue);
    }
}
