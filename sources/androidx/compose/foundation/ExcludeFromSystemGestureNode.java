package androidx.compose.foundation;

import android.graphics.Rect;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNode_androidKt;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.List;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExcludeFromSystemGestureNode extends Modifier.Node implements GlobalPositionAwareModifierNode {
    public Rect androidRect;
    public Function1 rect;

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        replaceRect(null);
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void onGloballyPositioned(NodeCoordinator nodeCoordinator) {
        Rect rect;
        Function1 function1 = this.rect;
        if (function1 == null) {
            androidx.compose.ui.geometry.Rect rectLocalBoundingBoxOf = LayoutCoordinatesKt.findRootCoordinates(nodeCoordinator).localBoundingBoxOf(nodeCoordinator, true);
            rect = new Rect(MathKt.roundToInt(rectLocalBoundingBoxOf.left), MathKt.roundToInt(rectLocalBoundingBoxOf.top), MathKt.roundToInt(rectLocalBoundingBoxOf.right), MathKt.roundToInt(rectLocalBoundingBoxOf.bottom));
        } else {
            androidx.compose.ui.geometry.Rect rect2 = (androidx.compose.ui.geometry.Rect) function1.invoke(nodeCoordinator);
            LayoutCoordinates layoutCoordinatesFindRootCoordinates = LayoutCoordinatesKt.findRootCoordinates(nodeCoordinator);
            long jMo552localPositionOfR5De75A = layoutCoordinatesFindRootCoordinates.mo552localPositionOfR5De75A(nodeCoordinator, rect2.m393getTopLeftF1C5BW0());
            long jMo552localPositionOfR5De75A2 = layoutCoordinatesFindRootCoordinates.mo552localPositionOfR5De75A(nodeCoordinator, (((long) Float.floatToRawIntBits(rect2.top)) & 4294967295L) | (((long) Float.floatToRawIntBits(rect2.right)) << 32));
            long jMo552localPositionOfR5De75A3 = layoutCoordinatesFindRootCoordinates.mo552localPositionOfR5De75A(nodeCoordinator, (((long) Float.floatToRawIntBits(rect2.bottom)) & 4294967295L) | (((long) Float.floatToRawIntBits(rect2.left)) << 32));
            long jMo552localPositionOfR5De75A4 = layoutCoordinatesFindRootCoordinates.mo552localPositionOfR5De75A(nodeCoordinator, rect2.m390getBottomRightF1C5BW0());
            int i = (int) (jMo552localPositionOfR5De75A >> 32);
            float fIntBitsToFloat = Float.intBitsToFloat(i);
            int i2 = (int) (jMo552localPositionOfR5De75A2 >> 32);
            int i3 = (int) (jMo552localPositionOfR5De75A3 >> 32);
            int i4 = (int) (jMo552localPositionOfR5De75A4 >> 32);
            float[] fArr = {Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)};
            for (int i5 = 0; i5 < 3; i5++) {
                fIntBitsToFloat = Math.min(fIntBitsToFloat, fArr[i5]);
            }
            int i6 = (int) (jMo552localPositionOfR5De75A & 4294967295L);
            float fIntBitsToFloat2 = Float.intBitsToFloat(i6);
            int i7 = (int) (jMo552localPositionOfR5De75A2 & 4294967295L);
            int i8 = (int) (jMo552localPositionOfR5De75A3 & 4294967295L);
            int i9 = (int) (jMo552localPositionOfR5De75A4 & 4294967295L);
            float[] fArr2 = {Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)};
            float fMin = fIntBitsToFloat2;
            for (int i10 = 0; i10 < 3; i10++) {
                fMin = Math.min(fMin, fArr2[i10]);
            }
            rect = new Rect(MathKt.roundToInt(fIntBitsToFloat), MathKt.roundToInt(fMin), MathKt.roundToInt(ComparisonsKt___ComparisonsJvmKt.maxOf(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), MathKt.roundToInt(ComparisonsKt___ComparisonsJvmKt.maxOf(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9))));
        }
        replaceRect(rect);
    }

    public final void replaceRect(Rect rect) {
        MutableVector mutableVector = new MutableVector(0, new Rect[16]);
        mutableVector.addAll(mutableVector.size, (List) DelegatableNode_androidKt.requireView(this).getSystemGestureExclusionRects());
        Rect rect2 = this.androidRect;
        if (rect2 != null) {
            mutableVector.remove(rect2);
        }
        if (rect != null && !rect.isEmpty()) {
            mutableVector.add(rect);
        }
        DelegatableNode_androidKt.requireView(this).setSystemGestureExclusionRects(mutableVector.asMutableList());
        this.androidRect = rect;
    }
}
