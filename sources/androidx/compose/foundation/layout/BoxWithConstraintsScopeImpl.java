package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BoxWithConstraintsScopeImpl implements BoxScope {
    public /* synthetic */ BoxScopeInstance $$delegate_0;
    public long constraints;
    public SubcomposeMeasureScope density;

    @Override // androidx.compose.foundation.layout.BoxScope
    public final Modifier align(Modifier modifier, Alignment alignment) {
        return this.$$delegate_0.align(modifier, alignment);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxWithConstraintsScopeImpl)) {
            return false;
        }
        BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) obj;
        return Intrinsics.areEqual(this.density, boxWithConstraintsScopeImpl.density) && Constraints.m720equalsimpl0(this.constraints, boxWithConstraintsScopeImpl.constraints);
    }

    /* JADX INFO: renamed from: getMaxHeight-D9Ej5fM, reason: not valid java name */
    public final float m105getMaxHeightD9Ej5fM() {
        SubcomposeMeasureScope subcomposeMeasureScope = this.density;
        long j = this.constraints;
        return Constraints.m721getHasBoundedHeightimpl(j) ? subcomposeMeasureScope.mo55toDpu2uoSUM(Constraints.m725getMaxHeightimpl(j)) : Dp.Infinity;
    }

    /* JADX INFO: renamed from: getMaxWidth-D9Ej5fM, reason: not valid java name */
    public final float m106getMaxWidthD9Ej5fM() {
        SubcomposeMeasureScope subcomposeMeasureScope = this.density;
        long j = this.constraints;
        return Constraints.m722getHasBoundedWidthimpl(j) ? subcomposeMeasureScope.mo55toDpu2uoSUM(Constraints.m726getMaxWidthimpl(j)) : Dp.Infinity;
    }

    public final int hashCode() {
        return Long.hashCode(this.constraints) + (this.density.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.density + ", constraints=" + ((Object) Constraints.m729toStringimpl(this.constraints)) + ')';
    }
}
