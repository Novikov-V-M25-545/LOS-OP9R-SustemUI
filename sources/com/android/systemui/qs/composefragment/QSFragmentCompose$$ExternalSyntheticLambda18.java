package com.android.systemui.qs.composefragment;

import com.android.compose.animation.scene.SceneTransitionLayoutState;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda18 implements Function0 {
    public /* synthetic */ SceneTransitionLayoutState f$0;
    public /* synthetic */ QSFragmentComposeViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf((this.f$0.getTransitionState() instanceof TransitionState.Idle) && ((Boolean) this.f$1.isNotTransitioning$delegate.getValue()).booleanValue());
    }
}
