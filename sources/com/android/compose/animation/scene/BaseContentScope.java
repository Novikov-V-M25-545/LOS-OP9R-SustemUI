package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface BaseContentScope {
    void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    Modifier element(Modifier modifier, ElementKey elementKey);

    SceneTransitionLayoutState getLayoutState();
}
