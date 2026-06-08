package com.android.compose.animation.scene;

import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SceneTransitionLayoutKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ SceneTransitionLayoutState f$0;
    public /* synthetic */ SceneTransitionLayoutImpl f$1;
    public /* synthetic */ DecayAnimationSpecImpl f$10;
    public /* synthetic */ Map f$2;
    public /* synthetic */ List f$3;
    public /* synthetic */ LookaheadScope f$4;
    public /* synthetic */ Density f$5;
    public /* synthetic */ LayoutDirection f$6;
    public /* synthetic */ SwipeSourceDetector f$7;
    public /* synthetic */ SwipeDetector f$8;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SceneTransitionLayoutState sceneTransitionLayoutState = this.f$0;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$1;
        Map map = this.f$2;
        List list = this.f$3;
        LookaheadScope lookaheadScope = this.f$4;
        Density density = this.f$5;
        LayoutDirection layoutDirection = this.f$6;
        SwipeSourceDetector swipeSourceDetector = this.f$7;
        SwipeDetector swipeDetector = this.f$8;
        DecayAnimationSpecImpl decayAnimationSpecImpl = this.f$10;
        if (!Intrinsics.areEqual(sceneTransitionLayoutState, sceneTransitionLayoutImpl.state)) {
            throw new IllegalStateException("This SceneTransitionLayout was bound to a different SceneTransitionLayoutState that was used when creating it, which is not supported");
        }
        if (!Intrinsics.areEqual(sceneTransitionLayoutImpl.elements, map)) {
            throw new IllegalStateException("This SceneTransitionLayout was bound to a different elements map that was used when creating it, which is not supported");
        }
        if (!Intrinsics.areEqual(sceneTransitionLayoutImpl.ancestors, list)) {
            throw new IllegalStateException("This SceneTransitionLayout was bound to a different ancestors that was used when creating it, which is not supported");
        }
        if (lookaheadScope != null) {
            LookaheadScope lookaheadScope2 = sceneTransitionLayoutImpl._lookaheadScope;
            lookaheadScope2.getClass();
            if (!lookaheadScope2.equals(lookaheadScope)) {
                throw new IllegalStateException("This SceneTransitionLayout was bound to a different lookaheadScope that was used when creating it, which is not supported");
            }
        }
        sceneTransitionLayoutImpl.density = density;
        sceneTransitionLayoutImpl.layoutDirection = layoutDirection;
        sceneTransitionLayoutImpl.swipeSourceDetector = swipeSourceDetector;
        sceneTransitionLayoutImpl.swipeDetector = swipeDetector;
        sceneTransitionLayoutImpl.decayAnimationSpec = decayAnimationSpecImpl;
        return Unit.INSTANCE;
    }
}
