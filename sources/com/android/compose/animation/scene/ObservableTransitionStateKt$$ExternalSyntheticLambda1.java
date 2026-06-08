package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ObservableTransitionStateKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TransitionState.Transition.ChangeScene f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TransitionState.Transition.ChangeScene changeScene = this.f$0;
        switch (i) {
            case 0:
                return changeScene.getCurrentScene();
            case 1:
                return Float.valueOf(changeScene.getProgress());
            case 2:
                return Boolean.valueOf(changeScene.isUserInputOngoing());
            case 3:
                return Float.valueOf(changeScene.getPreviewProgress$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
            default:
                return Boolean.valueOf(changeScene.isInPreviewStage$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
        }
    }
}
