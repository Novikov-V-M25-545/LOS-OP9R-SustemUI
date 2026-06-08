package com.android.compose.animation.scene.transformation;

import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.PropertyTransformationScopeImpl;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredTranslate implements InterpolatedPropertyTransformation {
    public ElementKey anchor;
    public PropertyTransformation.Property.Offset property;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory implements Transformation.Factory {
        public ElementKey anchor;

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public final Transformation create() {
            ElementKey elementKey = this.anchor;
            AnchoredTranslate anchoredTranslate = new AnchoredTranslate();
            anchoredTranslate.anchor = elementKey;
            anchoredTranslate.property = PropertyTransformation.Property.Offset.INSTANCE;
            VarHandle.storeStoreFence();
            return anchoredTranslate;
        }
    }

    public static final void transform_ahi2Abc$throwException(AnchoredTranslate anchoredTranslate, ContentKey contentKey) {
        throw new IllegalStateException(StringsKt__IndentKt.trimIndent("\n        Anchor " + anchoredTranslate.anchor.debugName + " does not have a target state in content " + (contentKey != null ? contentKey.debugName : null) + ".\n        This either means that it was not composed at all during the transition or that it was\n        composed too late, for instance during layout/subcomposition. To avoid flickers in\n        AnchoredTranslate, you should make sure that the composition and layout of anchor is *not*\n        deferred, for instance by moving it out of lazy layouts.\n    ").toString());
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformation
    public final PropertyTransformation.Property getProperty() {
        return this.property;
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
    public final Object transform(PropertyTransformationScopeImpl propertyTransformationScopeImpl, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
        long jFloatToRawIntBits;
        long j;
        long j2 = ((Offset) obj).packedValue;
        ElementKey elementKey2 = this.anchor;
        ContentKey contentKey2 = transition.fromContent;
        ContentKey contentKey3 = transition.toContent;
        Offset offsetM832targetOffsetGcwITfU = propertyTransformationScopeImpl.$$delegate_0.m832targetOffsetGcwITfU(elementKey2, contentKey2);
        if (offsetM832targetOffsetGcwITfU == null) {
            transform_ahi2Abc$throwException(this, transition.fromContent);
            throw null;
        }
        long j3 = offsetM832targetOffsetGcwITfU.packedValue;
        Offset offsetM832targetOffsetGcwITfU2 = propertyTransformationScopeImpl.$$delegate_0.m832targetOffsetGcwITfU(elementKey2, contentKey3);
        if (offsetM832targetOffsetGcwITfU2 == null) {
            transform_ahi2Abc$throwException(this, contentKey3);
            throw null;
        }
        long jM383minusMKHz9U = Offset.m383minusMKHz9U(offsetM832targetOffsetGcwITfU2.packedValue, j3);
        if (Intrinsics.areEqual(contentKey, contentKey3)) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) - Float.intBitsToFloat((int) (jM383minusMKHz9U >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) - Float.intBitsToFloat((int) (jM383minusMKHz9U & 4294967295L));
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat2);
            j = jFloatToRawIntBits2 << 32;
        } else {
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jM383minusMKHz9U >> 32)) + Float.intBitsToFloat((int) (j2 >> 32));
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jM383minusMKHz9U & 4294967295L)) + Float.intBitsToFloat((int) (j2 & 4294967295L));
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat3);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat4);
            j = jFloatToRawIntBits3 << 32;
        }
        return Offset.m379boximpl(j | (jFloatToRawIntBits & 4294967295L));
    }
}
