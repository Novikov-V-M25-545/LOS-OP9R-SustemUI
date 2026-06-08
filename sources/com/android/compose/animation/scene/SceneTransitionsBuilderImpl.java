package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SceneTransitionsBuilderImpl implements SceneTransitionsBuilder {
    public DefaultInterruptionHandler interruptionHandler;
    public List transitionSpecs;

    public static final TransformationSpecImpl transition$transformationSpec(TransitionState.Transition transition, Function1 function1) {
        TransitionBuilderImpl transitionBuilderImpl = new TransitionBuilderImpl();
        ArrayList arrayList = new ArrayList();
        transitionBuilderImpl.transformationMatchers = arrayList;
        transitionBuilderImpl.transition = transition;
        TransitionBuilderImpl$$ExternalSyntheticLambda0 transitionBuilderImpl$$ExternalSyntheticLambda0 = new TransitionBuilderImpl$$ExternalSyntheticLambda0();
        transitionBuilderImpl$$ExternalSyntheticLambda0.f$0 = transitionBuilderImpl;
        VarHandle.storeStoreFence();
        transitionBuilderImpl.durationMillis$delegate = LazyKt__LazyJVMKt.lazy(transitionBuilderImpl$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        function1.invoke(transitionBuilderImpl);
        return new TransformationSpecImpl(transitionBuilderImpl.spec, transitionBuilderImpl.distance, arrayList);
    }

    public final void transition(ContentKey contentKey, ContentKey contentKey2, TransitionKey transitionKey, Integer num, Function1 function1, Function1 function12) {
        SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0;
        if (function1 != null) {
            SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 sceneTransitionsBuilderImpl$$ExternalSyntheticLambda02 = new SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0(0);
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda02.f$0 = function1;
            VarHandle.storeStoreFence();
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 = sceneTransitionsBuilderImpl$$ExternalSyntheticLambda02;
        } else {
            sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 = null;
        }
        SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 sceneTransitionsBuilderImpl$$ExternalSyntheticLambda03 = new SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0(1);
        sceneTransitionsBuilderImpl$$ExternalSyntheticLambda03.f$0 = function12;
        VarHandle.storeStoreFence();
        this.transitionSpecs.add(new TransitionSpecImpl(transitionKey, contentKey, contentKey2, num, null, sceneTransitionsBuilderImpl$$ExternalSyntheticLambda0, sceneTransitionsBuilderImpl$$ExternalSyntheticLambda03));
    }
}
