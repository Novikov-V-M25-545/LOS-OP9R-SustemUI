package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.runtime.DerivedSnapshotState;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ResizingState {
    public AnchoredDraggableState anchoredDraggableState;
    public DerivedSnapshotState bounds$delegate;
    public DerivedSnapshotState finalResizeOperation$delegate;
    public DerivedSnapshotState temporaryResizeOperation$delegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class ResizeOperation {
        public final TileSpec spec;
        public final boolean toIcon;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class FinalResizeOperation extends ResizeOperation {
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class TemporaryResizeOperation extends ResizeOperation {
        }

        public ResizeOperation(TileSpec tileSpec, boolean z) {
            this.spec = tileSpec;
            this.toIcon = z;
        }
    }

    public final float progress() {
        AnchoredDraggableState anchoredDraggableState = this.anchoredDraggableState;
        QSDragAnchor qSDragAnchor = QSDragAnchor.Icon;
        QSDragAnchor qSDragAnchor2 = QSDragAnchor.Large;
        float fPositionOf = anchoredDraggableState.getAnchors().positionOf(qSDragAnchor);
        float fPositionOf2 = anchoredDraggableState.getAnchors().positionOf(qSDragAnchor2);
        float fCoerceIn = (RangesKt.coerceIn(anchoredDraggableState.offset$delegate.getFloatValue(), Math.min(fPositionOf, fPositionOf2), Math.max(fPositionOf, fPositionOf2)) - fPositionOf) / (fPositionOf2 - fPositionOf);
        if (Float.isNaN(fCoerceIn)) {
            return 1.0f;
        }
        if (fCoerceIn < 1.0E-6f) {
            return 0.0f;
        }
        if (fCoerceIn > 0.999999f) {
            return 1.0f;
        }
        return Math.abs(fCoerceIn);
    }
}
