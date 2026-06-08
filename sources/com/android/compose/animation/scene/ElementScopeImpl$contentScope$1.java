package com.android.compose.animation.scene;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ElementScopeImpl$contentScope$1 implements ContentScope, BoxScope {
    public /* synthetic */ ContentScope $$delegate_0;

    @Override // com.android.compose.animation.scene.BaseContentScope
    public final void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        composer.startReplaceGroup(-1364958317);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.compose.animation.scene.ElementScopeImpl.contentScope.<no name provided>.Element (MovableElement.kt:0)");
        }
        this.$$delegate_0.Element(elementKey, modifier, function3, composer, i & 1022);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.android.compose.animation.scene.BaseContentScope
    public final void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i) {
        composer.startReplaceGroup(-623905685);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.compose.animation.scene.ElementScopeImpl.contentScope.<no name provided>.ElementWithValues (MovableElement.kt:0)");
        }
        this.$$delegate_0.ElementWithValues(elementKey, modifier, function3, composer, i & 1022);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.android.compose.animation.scene.ContentScope
    public final void NestedSceneTransitionLayout(SceneTransitionLayoutState sceneTransitionLayoutState, Modifier modifier, Function1 function1, Composer composer, int i) {
        composer.startReplaceGroup(-2053633071);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.compose.animation.scene.ElementScopeImpl.contentScope.<no name provided>.NestedSceneTransitionLayout (MovableElement.kt:0)");
        }
        this.$$delegate_0.NestedSceneTransitionLayout(sceneTransitionLayoutState, modifier, function1, composer, i & 1022);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    public final Modifier align(Modifier modifier, Alignment alignment) {
        return BoxScopeInstance.INSTANCE.align(modifier, alignment);
    }

    @Override // com.android.compose.animation.scene.BaseContentScope
    public final Modifier element(Modifier modifier, ElementKey elementKey) {
        return this.$$delegate_0.element(modifier, elementKey);
    }

    @Override // com.android.compose.animation.scene.BaseContentScope
    public final SceneTransitionLayoutState getLayoutState() {
        return this.$$delegate_0.getLayoutState();
    }
}
