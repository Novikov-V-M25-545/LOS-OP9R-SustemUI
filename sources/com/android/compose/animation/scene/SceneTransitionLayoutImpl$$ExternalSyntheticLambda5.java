package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.layout.LookaheadScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SceneTransitionLayoutImpl$$ExternalSyntheticLambda5 implements Function3 {
    public /* synthetic */ SceneTransitionLayoutImpl f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$0;
        LookaheadScope lookaheadScope = (LookaheadScope) obj;
        Composer composer = (Composer) obj2;
        ((Integer) obj3).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.compose.animation.scene.SceneTransitionLayoutImpl.Content.<anonymous>.<anonymous> (SceneTransitionLayoutImpl.kt:494)");
        }
        if (sceneTransitionLayoutImpl._lookaheadScope == null) {
            sceneTransitionLayoutImpl._lookaheadScope = lookaheadScope;
        }
        sceneTransitionLayoutImpl.BackHandler(composer, 0);
        sceneTransitionLayoutImpl.Scenes(composer, 0);
        sceneTransitionLayoutImpl.Overlays(composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
