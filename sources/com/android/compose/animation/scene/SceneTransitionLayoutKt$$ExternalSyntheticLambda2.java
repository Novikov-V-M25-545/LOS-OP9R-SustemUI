package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LookaheadScope;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SceneTransitionLayoutKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ SceneTransitionLayoutState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function1 f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ SwipeSourceDetector f$2;
    public /* synthetic */ SwipeDetector f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ Map f$6;
    public /* synthetic */ List f$7;
    public /* synthetic */ LookaheadScope f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SceneTransitionLayoutState sceneTransitionLayoutState = this.f$0;
        Modifier modifier = this.f$1;
        SwipeSourceDetector swipeSourceDetector = this.f$2;
        SwipeDetector swipeDetector = this.f$3;
        float f = this.f$4;
        Map map = this.f$6;
        List list = this.f$7;
        LookaheadScope lookaheadScope = this.f$8;
        boolean z = this.f$9;
        Function1 function1 = this.f$10;
        int i = this.f$11;
        int i2 = this.f$12;
        int i3 = this.f$13;
        ((Integer) obj2).getClass();
        SceneTransitionLayoutKt.SceneTransitionLayoutForTesting(sceneTransitionLayoutState, modifier, swipeSourceDetector, swipeDetector, f, map, list, lookaheadScope, z, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
