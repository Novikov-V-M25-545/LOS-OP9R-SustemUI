package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.compose.animation.scene.TransitionBuilderImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                TransitionBuilderImpl transitionBuilderImpl = (TransitionBuilderImpl) obj;
                transitionBuilderImpl.spec = AnimationSpecKt.tween$default(1000, 0, null, 6);
                transitionBuilderImpl.fade(AllElements.INSTANCE);
                break;
            default:
                SceneTransitions sceneTransitions = CommunalContainerKt.sceneTransitionsV2;
                break;
        }
        return unit;
    }
}
