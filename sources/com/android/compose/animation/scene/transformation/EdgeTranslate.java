package com.android.compose.animation.scene.transformation;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.Element;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.PropertyTransformationScopeImpl;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EdgeTranslate implements InterpolatedPropertyTransformation {
    public Edge edge;
    public PropertyTransformation.Property.Offset property;
    public boolean startsOutsideLayoutBounds;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory implements Transformation.Factory {
        public Edge edge;
        public boolean startsOutsideLayoutBounds;

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public final Transformation create() {
            Edge edge = this.edge;
            boolean z = this.startsOutsideLayoutBounds;
            EdgeTranslate edgeTranslate = new EdgeTranslate();
            edgeTranslate.edge = edge;
            edgeTranslate.startsOutsideLayoutBounds = z;
            edgeTranslate.property = PropertyTransformation.Property.Offset.INSTANCE;
            VarHandle.storeStoreFence();
            return edgeTranslate;
        }
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformation
    public final PropertyTransformation.Property getProperty() {
        return this.property;
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
    public final Object transform(PropertyTransformationScopeImpl propertyTransformationScopeImpl, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
        long jFloatToRawIntBits;
        int iFloatToRawIntBits;
        SnapshotStateMap snapshotStateMap;
        Element.State state;
        long jFloatToRawIntBits2 = ((Offset) obj).packedValue;
        boolean z = this.startsOutsideLayoutBounds;
        IntSize intSizeM833targetSizeGG5KONw = propertyTransformationScopeImpl.$$delegate_0.m833targetSizeGG5KONw(contentKey);
        if (intSizeM833targetSizeGG5KONw == null) {
            throw new IllegalStateException(("Content " + contentKey.debugName + " does not have a target size").toString());
        }
        long j = intSizeM833targetSizeGG5KONw.packedValue;
        Element element = (Element) propertyTransformationScopeImpl.$$delegate_0.layoutImpl.elements.get(elementKey);
        IntSize intSizeM760boximpl = (element == null || (snapshotStateMap = element.stateByContent) == null || (state = (Element.State) snapshotStateMap.get(contentKey)) == null) ? null : IntSize.m760boximpl(state.m831getTargetSizeYbymL2g());
        IntSize intSize = intSizeM760boximpl == null ? false : IntSize.m762equalsimpl0(intSizeM760boximpl.packedValue, Element.SizeUnspecified) ? null : intSizeM760boximpl;
        if (intSize != null) {
            long j2 = intSize.packedValue;
            int iOrdinal = this.edge.resolve(propertyTransformationScopeImpl.layoutImpl.layoutDirection).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (z) {
                            jFloatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)));
                            iFloatToRawIntBits = Float.floatToRawIntBits((int) (j & 4294967295L));
                        } else {
                            float f = ((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L));
                            jFloatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)));
                            iFloatToRawIntBits = Float.floatToRawIntBits(f);
                        }
                    } else if (z) {
                        float f2 = -((int) (j2 & 4294967295L));
                        jFloatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)));
                        iFloatToRawIntBits = Float.floatToRawIntBits(f2);
                    } else {
                        jFloatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)));
                        iFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                    }
                } else if (z) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L));
                    jFloatToRawIntBits = Float.floatToRawIntBits((int) (j >> 32));
                    iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
                } else {
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L));
                    jFloatToRawIntBits = Float.floatToRawIntBits(((int) (j >> 32)) - ((int) (j2 >> 32)));
                    iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat2);
                }
            } else if (z) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L));
                jFloatToRawIntBits = Float.floatToRawIntBits(-((int) (j2 >> 32)));
                iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat3);
            } else {
                jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)))) & 4294967295L);
            }
            jFloatToRawIntBits2 = (jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & 4294967295L);
        }
        return Offset.m379boximpl(jFloatToRawIntBits2);
    }
}
