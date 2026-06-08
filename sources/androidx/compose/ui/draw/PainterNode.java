package androidx.compose.ui.draw;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.ScaleFactorKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PainterNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode {
    public Alignment alignment;
    public float alpha;
    public BlendModeColorFilter colorFilter;
    public ContentScale contentScale;
    public Painter painter;
    public boolean sizeToIntrinsics;

    /* JADX INFO: renamed from: hasSpecifiedAndFiniteHeight-uvyYCjk, reason: not valid java name */
    public static boolean m349hasSpecifiedAndFiniteHeightuvyYCjk(long j) {
        return !Size.m399equalsimpl0(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    /* JADX INFO: renamed from: hasSpecifiedAndFiniteWidth-uvyYCjk, reason: not valid java name */
    public static boolean m350hasSpecifiedAndFiniteWidthuvyYCjk(long j) {
        return !Size.m399equalsimpl0(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(ContentDrawScope contentDrawScope) {
        long jMo510getIntrinsicSizeNHjbRc = this.painter.mo510getIntrinsicSizeNHjbRc();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(m350hasSpecifiedAndFiniteWidthuvyYCjk(jMo510getIntrinsicSizeNHjbRc) ? Float.intBitsToFloat((int) (jMo510getIntrinsicSizeNHjbRc >> 32)) : Float.intBitsToFloat((int) (((LayoutNodeDrawScope) contentDrawScope).canvasDrawScope.mo504getSizeNHjbRc() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(m349hasSpecifiedAndFiniteHeightuvyYCjk(jMo510getIntrinsicSizeNHjbRc) ? Float.intBitsToFloat((int) (jMo510getIntrinsicSizeNHjbRc & 4294967295L)) : Float.intBitsToFloat((int) (((LayoutNodeDrawScope) contentDrawScope).canvasDrawScope.mo504getSizeNHjbRc() & 4294967295L)))) & 4294967295L);
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        long jM572timesUQTWf7w = (Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32)) == 0.0f || Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() & 4294967295L)) == 0.0f) ? 0L : ScaleFactorKt.m572timesUQTWf7w(jFloatToRawIntBits, this.contentScale.mo547computeScaleFactorH7hwNQA(jFloatToRawIntBits, canvasDrawScope.mo504getSizeNHjbRc()));
        long jMo342alignKFBX0sM = this.alignment.mo342alignKFBX0sM((((long) Math.round(Float.intBitsToFloat((int) (jM572timesUQTWf7w >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jM572timesUQTWf7w & 4294967295L)))) & 4294967295L), (((long) Math.round(Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() & 4294967295L)))) & 4294967295L), layoutNodeDrawScope.getLayoutDirection());
        float f = (int) (jMo342alignKFBX0sM >> 32);
        float f2 = (int) (jMo342alignKFBX0sM & 4294967295L);
        canvasDrawScope.drawContext.transform.translate(f, f2);
        try {
            this.painter.m511drawx_KDEd0(contentDrawScope, jM572timesUQTWf7w, this.alpha, this.colorFilter);
            canvasDrawScope.drawContext.transform.translate(-f, -f2);
            layoutNodeDrawScope.drawContent();
        } catch (Throwable th) {
            canvasDrawScope.drawContext.transform.translate(-f, -f2);
            throw th;
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    public final boolean getUseIntrinsicSize() {
        return this.sizeToIntrinsics && this.painter.mo510getIntrinsicSizeNHjbRc() != 9205357640488583168L;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (!getUseIntrinsicSize()) {
            return measurable.maxIntrinsicHeight(i);
        }
        long jM351modifyConstraintsZezNO4M = m351modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, i, 0, 0, 13));
        return Math.max(Constraints.m727getMinHeightimpl(jM351modifyConstraintsZezNO4M), measurable.maxIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (!getUseIntrinsicSize()) {
            return measurable.maxIntrinsicWidth(i);
        }
        long jM351modifyConstraintsZezNO4M = m351modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, 0, 0, i, 7));
        return Math.max(Constraints.m728getMinWidthimpl(jM351modifyConstraintsZezNO4M), measurable.maxIntrinsicWidth(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(m351modifyConstraintsZezNO4M(j));
        return MeasureScope.layout$default(measureScope, placeableMo549measureBRTryo0.width, placeableMo549measureBRTryo0.height, null, new Function1() { // from class: androidx.compose.ui.draw.PainterNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, placeableMo549measureBRTryo0, 0, 0, 0.0f, 4, null);
                return Unit.INSTANCE;
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (!getUseIntrinsicSize()) {
            return measurable.minIntrinsicHeight(i);
        }
        long jM351modifyConstraintsZezNO4M = m351modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, i, 0, 0, 13));
        return Math.max(Constraints.m727getMinHeightimpl(jM351modifyConstraintsZezNO4M), measurable.minIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (!getUseIntrinsicSize()) {
            return measurable.minIntrinsicWidth(i);
        }
        long jM351modifyConstraintsZezNO4M = m351modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, 0, 0, i, 7));
        return Math.max(Constraints.m728getMinWidthimpl(jM351modifyConstraintsZezNO4M), measurable.minIntrinsicWidth(i));
    }

    /* JADX INFO: renamed from: modifyConstraints-ZezNO4M, reason: not valid java name */
    public final long m351modifyConstraintsZezNO4M(long j) {
        boolean z = false;
        boolean z2 = Constraints.m722getHasBoundedWidthimpl(j) && Constraints.m721getHasBoundedHeightimpl(j);
        if (Constraints.m724getHasFixedWidthimpl(j) && Constraints.m723getHasFixedHeightimpl(j)) {
            z = true;
        }
        if ((!getUseIntrinsicSize() && z2) || z) {
            return Constraints.m719copyZbe2FdA$default(j, Constraints.m726getMaxWidthimpl(j), 0, Constraints.m725getMaxHeightimpl(j), 0, 10, null);
        }
        long jMo510getIntrinsicSizeNHjbRc = this.painter.mo510getIntrinsicSizeNHjbRc();
        int iRound = m350hasSpecifiedAndFiniteWidthuvyYCjk(jMo510getIntrinsicSizeNHjbRc) ? Math.round(Float.intBitsToFloat((int) (jMo510getIntrinsicSizeNHjbRc >> 32))) : Constraints.m728getMinWidthimpl(j);
        int iRound2 = m349hasSpecifiedAndFiniteHeightuvyYCjk(jMo510getIntrinsicSizeNHjbRc) ? Math.round(Float.intBitsToFloat((int) (jMo510getIntrinsicSizeNHjbRc & 4294967295L))) : Constraints.m727getMinHeightimpl(j);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(ConstraintsKt.m734constrainHeightK40F9xA(iRound2, j))) & 4294967295L) | (((long) Float.floatToRawIntBits(ConstraintsKt.m735constrainWidthK40F9xA(iRound, j))) << 32);
        if (getUseIntrinsicSize()) {
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(!m350hasSpecifiedAndFiniteWidthuvyYCjk(this.painter.mo510getIntrinsicSizeNHjbRc()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.painter.mo510getIntrinsicSizeNHjbRc() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!m349hasSpecifiedAndFiniteHeightuvyYCjk(this.painter.mo510getIntrinsicSizeNHjbRc()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.painter.mo510getIntrinsicSizeNHjbRc() & 4294967295L)))) & 4294967295L);
            jFloatToRawIntBits = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) == 0.0f) ? 0L : ScaleFactorKt.m572timesUQTWf7w(jFloatToRawIntBits2, this.contentScale.mo547computeScaleFactorH7hwNQA(jFloatToRawIntBits2, jFloatToRawIntBits));
        }
        return Constraints.m719copyZbe2FdA$default(j, ConstraintsKt.m735constrainWidthK40F9xA(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))), j), 0, ConstraintsKt.m734constrainHeightK40F9xA(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))), j), 0, 10, null);
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }
}
