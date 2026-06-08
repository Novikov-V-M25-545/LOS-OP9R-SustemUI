package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpec;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.Transformation;
import com.android.compose.animation.scene.transformation.TransformationMatcher;
import com.android.compose.animation.scene.transformation.TransformationRange;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TransitionSpecImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TransitionSpecImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TransformationRange transformationRange;
        TransformationSpecImpl transformationSpecImpl = (TransformationSpecImpl) this.f$0.transformationSpec.invoke((TransitionState.Transition) obj);
        AnimationSpec animationSpec = transformationSpecImpl.progressSpec;
        UserActionDistance userActionDistance = transformationSpecImpl.distance;
        List<TransformationMatcher> list = transformationSpecImpl.transformationMatchers;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (TransformationMatcher transformationMatcher : list) {
            ElementMatcher elementMatcher = transformationMatcher.matcher;
            Transformation.Factory factory = transformationMatcher.factory;
            TransformationRange transformationRange2 = transformationMatcher.range;
            if (transformationRange2 != null) {
                float f = transformationRange2.end;
                float f2 = TransformationRange.isSpecified(f) ? 1.0f - f : Float.MIN_VALUE;
                float f3 = transformationRange2.start;
                transformationRange = new TransformationRange(f2, TransformationRange.isSpecified(f3) ? 1.0f - f3 : Float.MIN_VALUE, transformationRange2.easing);
            } else {
                transformationRange = null;
            }
            arrayList.add(new TransformationMatcher(elementMatcher, factory, transformationRange));
        }
        return new TransformationSpecImpl(animationSpec, userActionDistance, arrayList);
    }
}
