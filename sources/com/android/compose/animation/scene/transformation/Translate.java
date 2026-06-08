package com.android.compose.animation.scene.transformation;

import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.PropertyTransformationScopeImpl;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Translate implements InterpolatedPropertyTransformation {
    public PropertyTransformation.Property.Offset property;
    public float x;
    public float y;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory implements Transformation.Factory {
        public float x;
        public float y;

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public final Transformation create() {
            float f = this.x;
            float f2 = this.y;
            Translate translate = new Translate();
            translate.x = f;
            translate.y = f2;
            translate.property = PropertyTransformation.Property.Offset.INSTANCE;
            VarHandle.storeStoreFence();
            return translate;
        }
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformation
    public final PropertyTransformation.Property getProperty() {
        return this.property;
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
    public final Object transform(PropertyTransformationScopeImpl propertyTransformationScopeImpl, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
        long j = ((Offset) obj).packedValue;
        float density = (propertyTransformationScopeImpl.getDensity() * this.x) + Float.intBitsToFloat((int) (j >> 32));
        return Offset.m379boximpl((((long) Float.floatToRawIntBits((propertyTransformationScopeImpl.getDensity() * this.y) + Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(density) << 32));
    }
}
