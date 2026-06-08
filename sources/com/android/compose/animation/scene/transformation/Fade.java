package com.android.compose.animation.scene.transformation;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.PropertyTransformationScopeImpl;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Fade implements InterpolatedPropertyTransformation {
    public static final Fade INSTANCE = new Fade();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory implements Transformation.Factory {
        public static final Factory INSTANCE = new Factory();

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public final Transformation create() {
            return Fade.INSTANCE;
        }
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformation
    public final /* bridge */ /* synthetic */ PropertyTransformation.Property getProperty() {
        return PropertyTransformation.Property.Alpha.INSTANCE;
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
    public final /* bridge */ /* synthetic */ Object transform(PropertyTransformationScopeImpl propertyTransformationScopeImpl, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
        ((Number) obj).floatValue();
        return Float.valueOf(0.0f);
    }
}
