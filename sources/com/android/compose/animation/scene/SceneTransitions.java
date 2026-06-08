package com.android.compose.animation.scene;

import com.android.compose.animation.scene.TransformationSpec;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SceneTransitions {
    public static final SceneTransitions Empty = null;
    public final DefaultInterruptionHandler interruptionHandler;
    public final Map transitionCache = new LinkedHashMap();
    public final List transitionSpecs;

    static {
        new SceneTransitions(EmptyList.INSTANCE, DefaultInterruptionHandler.INSTANCE);
    }

    public SceneTransitions(List list, DefaultInterruptionHandler defaultInterruptionHandler) {
        this.transitionSpecs = list;
        this.interruptionHandler = defaultInterruptionHandler;
    }

    public final TransitionSpecImpl findSpec(ContentKey contentKey, ContentKey contentKey2, TransitionKey transitionKey) {
        SceneTransitions$$ExternalSyntheticLambda0 sceneTransitions$$ExternalSyntheticLambda0 = new SceneTransitions$$ExternalSyntheticLambda0(0);
        sceneTransitions$$ExternalSyntheticLambda0.f$0 = contentKey;
        sceneTransitions$$ExternalSyntheticLambda0.f$1 = contentKey2;
        VarHandle.storeStoreFence();
        TransitionSpecImpl transitionSpecImplTransition = transition(contentKey, contentKey2, transitionKey, sceneTransitions$$ExternalSyntheticLambda0);
        if (transitionSpecImplTransition != null) {
            return transitionSpecImplTransition;
        }
        SceneTransitions$$ExternalSyntheticLambda0 sceneTransitions$$ExternalSyntheticLambda02 = new SceneTransitions$$ExternalSyntheticLambda0(1);
        sceneTransitions$$ExternalSyntheticLambda02.f$0 = contentKey2;
        sceneTransitions$$ExternalSyntheticLambda02.f$1 = contentKey;
        VarHandle.storeStoreFence();
        TransitionSpecImpl transitionSpecImplTransition2 = transition(contentKey, contentKey2, transitionKey, sceneTransitions$$ExternalSyntheticLambda02);
        if (transitionSpecImplTransition2 != null) {
            TransitionKey transitionKey2 = transitionSpecImplTransition2.key;
            ContentKey contentKey3 = transitionSpecImplTransition2.to;
            ContentKey contentKey4 = transitionSpecImplTransition2.from;
            Integer num = transitionSpecImplTransition2.cuj;
            Function1 function1 = transitionSpecImplTransition2.reversePreviewTransformationSpec;
            Function1 function12 = transitionSpecImplTransition2.previewTransformationSpec;
            TransitionSpecImpl$$ExternalSyntheticLambda0 transitionSpecImpl$$ExternalSyntheticLambda0 = new TransitionSpecImpl$$ExternalSyntheticLambda0();
            transitionSpecImpl$$ExternalSyntheticLambda0.f$0 = transitionSpecImplTransition2;
            VarHandle.storeStoreFence();
            return new TransitionSpecImpl(transitionKey2, contentKey3, contentKey4, num, function1, function12, transitionSpecImpl$$ExternalSyntheticLambda0);
        }
        SceneTransitions$$ExternalSyntheticLambda0 sceneTransitions$$ExternalSyntheticLambda03 = new SceneTransitions$$ExternalSyntheticLambda0(2);
        sceneTransitions$$ExternalSyntheticLambda03.f$0 = contentKey;
        sceneTransitions$$ExternalSyntheticLambda03.f$1 = contentKey2;
        VarHandle.storeStoreFence();
        TransitionSpecImpl transitionSpecImplTransition3 = transition(contentKey, contentKey2, transitionKey, sceneTransitions$$ExternalSyntheticLambda03);
        if (transitionSpecImplTransition3 != null) {
            return transitionSpecImplTransition3;
        }
        SceneTransitions$$ExternalSyntheticLambda0 sceneTransitions$$ExternalSyntheticLambda04 = new SceneTransitions$$ExternalSyntheticLambda0(3);
        sceneTransitions$$ExternalSyntheticLambda04.f$0 = contentKey2;
        sceneTransitions$$ExternalSyntheticLambda04.f$1 = contentKey;
        VarHandle.storeStoreFence();
        TransitionSpecImpl transitionSpecImplTransition4 = transition(contentKey, contentKey2, transitionKey, sceneTransitions$$ExternalSyntheticLambda04);
        if (transitionSpecImplTransition4 == null) {
            if (transitionKey != null) {
                return findSpec(contentKey, contentKey2, null);
            }
            TransformationSpec.Companion.getClass();
            return new TransitionSpecImpl(null, contentKey, contentKey2, null, null, null, TransformationSpec.Companion.EmptyProvider);
        }
        TransitionKey transitionKey3 = transitionSpecImplTransition4.key;
        ContentKey contentKey5 = transitionSpecImplTransition4.to;
        ContentKey contentKey6 = transitionSpecImplTransition4.from;
        Integer num2 = transitionSpecImplTransition4.cuj;
        Function1 function13 = transitionSpecImplTransition4.reversePreviewTransformationSpec;
        Function1 function14 = transitionSpecImplTransition4.previewTransformationSpec;
        TransitionSpecImpl$$ExternalSyntheticLambda0 transitionSpecImpl$$ExternalSyntheticLambda02 = new TransitionSpecImpl$$ExternalSyntheticLambda0();
        transitionSpecImpl$$ExternalSyntheticLambda02.f$0 = transitionSpecImplTransition4;
        VarHandle.storeStoreFence();
        return new TransitionSpecImpl(transitionKey3, contentKey5, contentKey6, num2, function13, function14, transitionSpecImpl$$ExternalSyntheticLambda02);
    }

    public final TransitionSpecImpl transition(ContentKey contentKey, ContentKey contentKey2, TransitionKey transitionKey, Function1 function1) {
        List list = this.transitionSpecs;
        int size = list.size();
        TransitionSpecImpl transitionSpecImpl = null;
        for (int i = 0; i < size; i++) {
            TransitionSpecImpl transitionSpecImpl2 = (TransitionSpecImpl) list.get(i);
            if (Intrinsics.areEqual(transitionSpecImpl2.key, transitionKey) && ((Boolean) function1.invoke(transitionSpecImpl2)).booleanValue()) {
                if (transitionSpecImpl != null) {
                    throw new IllegalStateException(("Found multiple transition specs for transition " + contentKey + " => " + contentKey2).toString());
                }
                transitionSpecImpl = transitionSpecImpl2;
            }
        }
        return transitionSpecImpl;
    }
}
