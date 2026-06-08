package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.Density;
import com.android.compose.animation.scene.Edge;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FixedSizeEdgeDetector implements SwipeSourceDetector {
    public final float size;

    public FixedSizeEdgeDetector(float f) {
        this.size = f;
    }

    @Override // com.android.compose.animation.scene.SwipeSourceDetector
    /* JADX INFO: renamed from: source-NDhlJko, reason: not valid java name */
    public final Edge.Resolved mo834sourceNDhlJko(long j, long j2, Density density, Orientation orientation) {
        int i;
        int i2;
        Edge.Resolved resolved;
        Edge.Resolved resolved2;
        int iOrdinal = orientation.ordinal();
        if (iOrdinal == 0) {
            i = (int) (j & 4294967295L);
            i2 = (int) (j2 & 4294967295L);
            resolved = Edge.Resolved.Top;
            resolved2 = Edge.Resolved.Bottom;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i = (int) (j >> 32);
            i2 = (int) (j2 >> 32);
            resolved = Edge.Resolved.Left;
            resolved2 = Edge.Resolved.Right;
        }
        float fMo58toPx0680j_4 = density.mo58toPx0680j_4(this.size);
        float f = i2;
        if (f <= fMo58toPx0680j_4) {
            return resolved;
        }
        if (f >= i - fMo58toPx0680j_4) {
            return resolved2;
        }
        return null;
    }
}
