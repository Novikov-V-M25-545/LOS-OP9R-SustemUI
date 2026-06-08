package com.android.compose.animation.scene;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TransitionDslKt {
    public static final SceneTransitions transitions(Function1 function1) {
        SceneTransitionsBuilderImpl sceneTransitionsBuilderImpl = new SceneTransitionsBuilderImpl();
        sceneTransitionsBuilderImpl.interruptionHandler = DefaultInterruptionHandler.INSTANCE;
        ArrayList arrayList = new ArrayList();
        sceneTransitionsBuilderImpl.transitionSpecs = arrayList;
        VarHandle.storeStoreFence();
        function1.invoke(sceneTransitionsBuilderImpl);
        return new SceneTransitions(arrayList, sceneTransitionsBuilderImpl.interruptionHandler);
    }
}
