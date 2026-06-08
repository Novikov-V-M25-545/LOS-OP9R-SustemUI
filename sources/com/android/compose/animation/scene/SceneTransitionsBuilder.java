package com.android.compose.animation.scene;

import androidx.compose.foundation.lazy.LazyListIntervalContent$$ExternalSyntheticLambda0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface SceneTransitionsBuilder {
    static void from$default(SceneTransitionsBuilder sceneTransitionsBuilder, ContentKey contentKey, ContentKey contentKey2, TransitionKey transitionKey, Integer num, LazyListIntervalContent$$ExternalSyntheticLambda0 lazyListIntervalContent$$ExternalSyntheticLambda0, Function1 function1, int i) {
        if ((i & 2) != 0) {
            contentKey2 = null;
        }
        if ((i & 4) != 0) {
            transitionKey = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 32) != 0) {
            lazyListIntervalContent$$ExternalSyntheticLambda0 = null;
        }
        ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).transition(contentKey, contentKey2, transitionKey, num, lazyListIntervalContent$$ExternalSyntheticLambda0, function1);
    }
}
