package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MinimumInteractiveBalancedPaddingNode extends Modifier.Node implements LayoutModifierNode {
    public FiniteAnimationSpec animationSpec;
    public boolean hasVisibleLeadingContent;
    public boolean hasVisibleTrailingContent;
    public Animatable paddingAnimation;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        float f;
        float f2;
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        if (this.hasVisibleLeadingContent && this.hasVisibleTrailingContent) {
            f = 0.0f;
            f2 = 0.0f;
        } else {
            float fFloatValue = ((Number) this.paddingAnimation.internalState.value$delegate.getValue()).floatValue();
            int i = placeableMo549measureBRTryo0.get(InteractiveComponentSizeKt.MinimumInteractiveTopAlignmentLine);
            f = i != Integer.MIN_VALUE ? i * fFloatValue : 0.0f;
            int i2 = placeableMo549measureBRTryo0.get(InteractiveComponentSizeKt.MinimumInteractiveLeftAlignmentLine);
            f2 = i2 != Integer.MIN_VALUE ? i2 * fFloatValue : 0.0f;
        }
        int i3 = placeableMo549measureBRTryo0.width;
        float f3 = 2;
        float f4 = (f - f2) * f3;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        int iRound = Math.round(f4) + i3;
        float f5 = (f2 - f) * f3;
        int iRound2 = Math.round(f5 >= 0.0f ? f5 : 0.0f) + placeableMo549measureBRTryo0.height;
        MinimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0 minimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0 = new MinimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0();
        minimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        minimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0.f$1 = iRound;
        minimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0.f$2 = iRound2;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iRound, iRound2, null, minimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0, 4, null);
    }
}
