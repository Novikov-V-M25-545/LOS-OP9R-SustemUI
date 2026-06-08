package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SceneTransitionLayoutKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SceneTransitionLayoutState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ SwipeSourceDetector f$2;
    public /* synthetic */ SwipeDetector f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SceneTransitionLayoutState sceneTransitionLayoutState = this.f$0;
        Modifier modifier = this.f$1;
        SwipeSourceDetector swipeSourceDetector = this.f$2;
        SwipeDetector swipeDetector = this.f$3;
        float f = this.f$4;
        Function1 function1 = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).getClass();
        SceneTransitionLayoutKt.SceneTransitionLayout(sceneTransitionLayoutState, modifier, swipeSourceDetector, swipeDetector, f, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
