package com.android.compose.animation.scene;

import androidx.compose.material3.MotionScheme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SceneTransitionLayoutStateKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ MutableSceneTransitionLayoutStateImpl f$0;
    public /* synthetic */ SceneTransitions f$1;
    public /* synthetic */ MotionScheme f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ Function1 f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = this.f$0;
        SceneTransitions sceneTransitions = this.f$1;
        MotionScheme motionScheme = this.f$2;
        Function1 function1 = this.f$3;
        Function1 function12 = this.f$4;
        Function1 function13 = this.f$5;
        Function1 function14 = this.f$7;
        Function1 function15 = this.f$8;
        boolean z = this.f$9;
        mutableSceneTransitionLayoutStateImpl.transitions = sceneTransitions;
        mutableSceneTransitionLayoutStateImpl.motionScheme = motionScheme;
        mutableSceneTransitionLayoutStateImpl.canChangeScene = function1;
        mutableSceneTransitionLayoutStateImpl.canShowOverlay = function12;
        mutableSceneTransitionLayoutStateImpl.canHideOverlay = function13;
        mutableSceneTransitionLayoutStateImpl.onTransitionStart = function14;
        mutableSceneTransitionLayoutStateImpl.onTransitionEnd = function15;
        mutableSceneTransitionLayoutStateImpl.deferTransitionProgress = z;
        return Unit.INSTANCE;
    }
}
