package com.android.systemui.scene.ui.viewmodel;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.Density;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.FixedSizeEdgeDetector;
import com.android.compose.animation.scene.SwipeSource;
import com.android.compose.animation.scene.SwipeSourceDetector;
import com.android.systemui.scene.ui.viewmodel.SceneContainerArea;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SceneContainerSwipeDetector implements SwipeSourceDetector {
    public FixedSizeEdgeDetector fixedEdgeDetector;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Edge.Resolved.values().length];
            try {
                Edge.Resolved resolved = Edge.Resolved.Left;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Edge.Resolved resolved2 = Edge.Resolved.Left;
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Edge.Resolved resolved3 = Edge.Resolved.Left;
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                Edge.Resolved resolved4 = Edge.Resolved.Left;
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.android.compose.animation.scene.SwipeSourceDetector
    /* JADX INFO: renamed from: source-NDhlJko */
    public final SwipeSource.Resolved mo834sourceNDhlJko(long j, long j2, Density density, Orientation orientation) {
        Edge.Resolved resolvedMo834sourceNDhlJko = this.fixedEdgeDetector.mo834sourceNDhlJko(j, j2, density, orientation);
        int i = resolvedMo834sourceNDhlJko == null ? -1 : WhenMappings.$EnumSwitchMapping$0[resolvedMo834sourceNDhlJko.ordinal()];
        if (i == -1) {
            return ((float) ((int) (j2 >> 32))) < ((float) ((int) (j >> 32))) * 0.5f ? SceneContainerArea.Resolved.LeftHalf.INSTANCE : SceneContainerArea.Resolved.RightHalf.INSTANCE;
        }
        if (i == 1) {
            return SceneContainerArea.Resolved.LeftEdge.INSTANCE;
        }
        if (i == 2) {
            return SceneContainerArea.Resolved.BottomEdge.INSTANCE;
        }
        if (i == 3) {
            return SceneContainerArea.Resolved.RightEdge.INSTANCE;
        }
        if (i == 4) {
            return ((float) ((int) (j2 >> 32))) < ((float) ((int) (j >> 32))) * 0.5f ? SceneContainerArea.Resolved.TopEdgeLeftHalf.INSTANCE : SceneContainerArea.Resolved.TopEdgeRightHalf.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
