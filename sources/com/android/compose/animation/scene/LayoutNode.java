package com.android.compose.animation.scene;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.ApproachMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutNode extends Modifier.Node implements ApproachLayoutModifierNode, LayoutAwareModifierNode {
    public SceneTransitionLayoutImpl layoutImpl;
    public TransitionState transitionState;

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: approachMeasure-3p2s80s */
    public final MeasureResult mo545approachMeasure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j) {
        int i;
        int i2;
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        TransitionState transitionState = this.transitionState;
        TransitionState.Transition.ChangeScene changeScene = transitionState instanceof TransitionState.Transition.ChangeScene ? (TransitionState.Transition.ChangeScene) transitionState : null;
        if (changeScene == null) {
            i = placeableMo549measureBRTryo0.width;
            i2 = placeableMo549measureBRTryo0.height;
        } else {
            long j2 = ((IntSize) this.layoutImpl.scene$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(changeScene.fromScene).targetSize$delegate.getValue()).packedValue;
            long j3 = ((IntSize) this.layoutImpl.scene$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(changeScene.toScene).targetSize$delegate.getValue()).packedValue;
            long j4 = Element.SizeUnspecified;
            if (IntSize.m762equalsimpl0(j2, j4)) {
                throw new IllegalStateException("fromSize is unspecified ");
            }
            if (IntSize.m762equalsimpl0(j3, j4)) {
                throw new IllegalStateException("toSize is unspecified");
            }
            if (IntSize.m762equalsimpl0(j2, j3)) {
                i = (int) (j2 >> 32);
                i2 = (int) (j2 & 4294967295L);
            } else {
                long jM856lerpe0twbBA = MathHelpersKt.m856lerpe0twbBA(changeScene.getProgress(), j2, j3);
                i = (int) (jM856lerpe0twbBA >> 32);
                i2 = 0;
                if (i < 0) {
                    i = 0;
                }
                int i3 = (int) (jM856lerpe0twbBA & 4294967295L);
                if (i3 >= 0) {
                    i2 = i3;
                }
            }
        }
        int i4 = i;
        int i5 = i2;
        LayoutNode$$ExternalSyntheticLambda0 layoutNode$$ExternalSyntheticLambda0 = new LayoutNode$$ExternalSyntheticLambda0();
        layoutNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(approachMeasureScope, i4, i5, null, layoutNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: isMeasurementApproachInProgress-ozmzZPI */
    public final boolean mo546isMeasurementApproachInProgressozmzZPI(long j) {
        return this.transitionState instanceof TransitionState.Transition.ChangeScene;
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI */
    public final void mo50onRemeasuredozmzZPI(long j) {
        this.layoutImpl.lastSize = j;
    }
}
