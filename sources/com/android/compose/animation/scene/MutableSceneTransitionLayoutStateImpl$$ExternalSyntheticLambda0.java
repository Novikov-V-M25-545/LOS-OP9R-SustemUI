package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.SharedElementTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import com.android.compose.animation.scene.transformation.TransformationMatcher;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MutableSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MutableSceneTransitionLayoutStateImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout = this.f$0.getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size = transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
        for (int i = 0; i < size; i++) {
            TransitionState transitionState = (TransitionState) transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i);
            if (transitionState instanceof TransitionState.Transition) {
                List list = ((TransitionState.Transition) transitionState).transformationSpec.transformationMatchers;
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Transformation.Factory factory = ((TransformationMatcher) list.get(i2)).factory;
                    if ((factory instanceof SharedElementTransformation.Factory) && ((SharedElementTransformation.Factory) factory).elevateInContent != null) {
                        listBuilderCreateListBuilder.add(factory);
                    }
                }
            }
        }
        return listBuilderCreateListBuilder.build();
    }
}
