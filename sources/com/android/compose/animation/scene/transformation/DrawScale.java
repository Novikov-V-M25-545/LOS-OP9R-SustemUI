package com.android.compose.animation.scene.transformation;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.PropertyTransformationScopeImpl;
import com.android.compose.animation.scene.Scale;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DrawScale implements InterpolatedPropertyTransformation {
    public PropertyTransformation.Property.Scale property;
    public float scaleX;
    public float scaleY;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory implements Transformation.Factory {
        public float scaleX;
        public float scaleY;

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public final Transformation create() {
            float f = this.scaleX;
            float f2 = this.scaleY;
            DrawScale drawScale = new DrawScale();
            drawScale.scaleX = f;
            drawScale.scaleY = f2;
            drawScale.property = PropertyTransformation.Property.Scale.INSTANCE;
            VarHandle.storeStoreFence();
            return drawScale;
        }
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformation
    public final PropertyTransformation.Property getProperty() {
        return this.property;
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
    public final Object transform(PropertyTransformationScopeImpl propertyTransformationScopeImpl, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
        return new Scale(this.scaleX, this.scaleY, 9205357640488583168L);
    }
}
