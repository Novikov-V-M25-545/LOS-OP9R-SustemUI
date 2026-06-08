package androidx.compose.ui.layout;

import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.MotionReferencePlacementDelegate;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Placeable {
    public int height;
    public long measuredSize;
    public int width;
    public long measurementConstraints = PlaceableKt.DefaultConstraints;
    public long apparentToRealOffset = 0;

    public Placeable() {
        long j = 0;
        this.measuredSize = (j & 4294967295L) | (j << 32);
    }

    public abstract int get(AlignmentLine alignmentLine);

    public int getMeasuredHeight() {
        return (int) (this.measuredSize & 4294967295L);
    }

    public int getMeasuredWidth() {
        return (int) (this.measuredSize >> 32);
    }

    public Object getParentData() {
        return null;
    }

    public final void onMeasuredSizeChanged() {
        this.width = RangesKt.coerceIn((int) (this.measuredSize >> 32), Constraints.m728getMinWidthimpl(this.measurementConstraints), Constraints.m726getMaxWidthimpl(this.measurementConstraints));
        int iCoerceIn = RangesKt.coerceIn((int) (this.measuredSize & 4294967295L), Constraints.m727getMinHeightimpl(this.measurementConstraints), Constraints.m725getMaxHeightimpl(this.measurementConstraints));
        this.height = iCoerceIn;
        int i = this.width;
        long j = this.measuredSize;
        this.apparentToRealOffset = (((long) ((i - ((int) (j >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iCoerceIn - ((int) (j & 4294967295L))) / 2)));
    }

    /* JADX INFO: renamed from: placeAt-f8xVGno, reason: not valid java name */
    public void mo564placeAtf8xVGno(long j, float f, GraphicsLayer graphicsLayer) {
        mo550placeAtf8xVGno(j, f, (Function1) null);
    }

    /* JADX INFO: renamed from: placeAt-f8xVGno */
    public abstract void mo550placeAtf8xVGno(long j, float f, Function1 function1);

    /* JADX INFO: renamed from: setMeasuredSize-ozmzZPI, reason: not valid java name */
    public final void m565setMeasuredSizeozmzZPI(long j) {
        if (IntSize.m762equalsimpl0(this.measuredSize, j)) {
            return;
        }
        this.measuredSize = j;
        onMeasuredSizeChanged();
    }

    /* JADX INFO: renamed from: setMeasurementConstraints-BRTryo0, reason: not valid java name */
    public final void m566setMeasurementConstraintsBRTryo0(long j) {
        if (Constraints.m720equalsimpl0(this.measurementConstraints, j)) {
            return;
        }
        this.measurementConstraints = j;
        onMeasuredSizeChanged();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class PlacementScope implements Density {
        public boolean motionFrameOfReferencePlacement;

        /* JADX WARN: Multi-variable type inference failed */
        public static final void access$handleMotionFrameOfReferencePlacement(PlacementScope placementScope, Placeable placeable) {
            placementScope.getClass();
            if (placeable instanceof MotionReferencePlacementDelegate) {
                ((MotionReferencePlacementDelegate) placeable).updatePlacedUnderMotionFrameOfReference(placementScope.motionFrameOfReferencePlacement);
            }
        }

        /* JADX INFO: renamed from: place-70tqf50$default, reason: not valid java name */
        public static void m567place70tqf50$default(PlacementScope placementScope, Placeable placeable, long j) {
            placementScope.getClass();
            access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
            placeable.mo550placeAtf8xVGno(IntOffset.m752plusqkQi6aY(j, placeable.apparentToRealOffset), 0.0f, (Function1) null);
        }

        public static /* synthetic */ void placeRelative$default(PlacementScope placementScope, Placeable placeable, int i, int i2, float f, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i3 & 4) != 0) {
                f = 0.0f;
            }
            placementScope.placeRelative(placeable, i, i2, f);
        }

        /* JADX INFO: renamed from: placeRelative-70tqf50$default, reason: not valid java name */
        public static void m568placeRelative70tqf50$default(PlacementScope placementScope, Placeable placeable, long j, float f, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            if (placementScope.getParentLayoutDirection() == LayoutDirection.Ltr || placementScope.getParentWidth() == 0) {
                access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo550placeAtf8xVGno(IntOffset.m752plusqkQi6aY(j, placeable.apparentToRealOffset), f, (Function1) null);
            } else {
                int parentWidth = (placementScope.getParentWidth() - placeable.width) - ((int) (j >> 32));
                access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo550placeAtf8xVGno(IntOffset.m752plusqkQi6aY((((long) ((int) (j & 4294967295L))) & 4294967295L) | (((long) parentWidth) << 32), placeable.apparentToRealOffset), f, (Function1) null);
            }
        }

        public static void placeRelativeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i, int i2, GraphicsLayer graphicsLayer, float f, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i3 & 8) != 0) {
                f = 0.0f;
            }
            long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
            if (placementScope.getParentLayoutDirection() == LayoutDirection.Ltr || placementScope.getParentWidth() == 0) {
                access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo564placeAtf8xVGno(IntOffset.m752plusqkQi6aY(j, placeable.apparentToRealOffset), f, graphicsLayer);
            } else {
                int parentWidth = (placementScope.getParentWidth() - placeable.width) - ((int) (j >> 32));
                access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo564placeAtf8xVGno(IntOffset.m752plusqkQi6aY((((long) parentWidth) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), placeable.apparentToRealOffset), f, graphicsLayer);
            }
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static void m570placeRelativeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j, GraphicsLayer graphicsLayer, float f, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i & 4) != 0) {
                f = 0.0f;
            }
            if (placementScope.getParentLayoutDirection() == LayoutDirection.Ltr || placementScope.getParentWidth() == 0) {
                access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo564placeAtf8xVGno(IntOffset.m752plusqkQi6aY(j, placeable.apparentToRealOffset), f, graphicsLayer);
            } else {
                int parentWidth = (placementScope.getParentWidth() - placeable.width) - ((int) (j >> 32));
                access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo564placeAtf8xVGno(IntOffset.m752plusqkQi6aY((((long) ((int) (j & 4294967295L))) & 4294967295L) | (((long) parentWidth) << 32), placeable.apparentToRealOffset), f, graphicsLayer);
            }
        }

        public static void placeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i, int i2, Function1 function1, int i3) {
            if ((i3 & 8) != 0) {
                function1 = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.getClass();
            access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
            placeable.mo550placeAtf8xVGno(IntOffset.m752plusqkQi6aY((((long) i2) & 4294967295L) | (((long) i) << 32), placeable.apparentToRealOffset), 0.0f, function1);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static void m571placeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j, Function1 function1, int i) {
            if ((i & 4) != 0) {
                function1 = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.getClass();
            access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
            placeable.mo550placeAtf8xVGno(IntOffset.m752plusqkQi6aY(j, placeable.apparentToRealOffset), 0.0f, function1);
        }

        public float current(Ruler ruler) {
            return Float.NaN;
        }

        public LayoutCoordinates getCoordinates() {
            return null;
        }

        @Override // androidx.compose.ui.unit.Density
        public float getDensity() {
            return 1.0f;
        }

        @Override // androidx.compose.ui.unit.Density
        public float getFontScale() {
            return 1.0f;
        }

        public abstract LayoutDirection getParentLayoutDirection();

        public abstract int getParentWidth();

        public final void place(Placeable placeable, int i, int i2, float f) {
            access$handleMotionFrameOfReferencePlacement(this, placeable);
            placeable.mo550placeAtf8xVGno(IntOffset.m752plusqkQi6aY((((long) i2) & 4294967295L) | (((long) i) << 32), placeable.apparentToRealOffset), f, (Function1) null);
        }

        public final void placeRelative(Placeable placeable, int i, int i2, float f) {
            long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo550placeAtf8xVGno(IntOffset.m752plusqkQi6aY(j, placeable.apparentToRealOffset), f, (Function1) null);
            } else {
                int parentWidth = (getParentWidth() - placeable.width) - ((int) (j >> 32));
                access$handleMotionFrameOfReferencePlacement(this, placeable);
                placeable.mo550placeAtf8xVGno(IntOffset.m752plusqkQi6aY((((long) parentWidth) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), placeable.apparentToRealOffset), f, (Function1) null);
            }
        }

        public static void placeRelativeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i, int i2, float f, Function1 function1, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 4) != 0) {
                    f = 0.0f;
                }
                if ((i3 & 8) != 0) {
                    function1 = PlaceableKt.DefaultLayerBlock;
                }
                long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
                if (placementScope.getParentLayoutDirection() != LayoutDirection.Ltr && placementScope.getParentWidth() != 0) {
                    int parentWidth = (placementScope.getParentWidth() - placeable.width) - ((int) (j >> 32));
                    access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                    placeable.mo550placeAtf8xVGno(IntOffset.m752plusqkQi6aY((((long) parentWidth) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), placeable.apparentToRealOffset), f, function1);
                    return;
                } else {
                    access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                    placeable.mo550placeAtf8xVGno(IntOffset.m752plusqkQi6aY(j, placeable.apparentToRealOffset), f, function1);
                    return;
                }
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static void m569placeRelativeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j, float f, Function1 function1, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    f = 0.0f;
                }
                if ((i & 4) != 0) {
                    function1 = PlaceableKt.DefaultLayerBlock;
                }
                if (placementScope.getParentLayoutDirection() != LayoutDirection.Ltr && placementScope.getParentWidth() != 0) {
                    int parentWidth = (placementScope.getParentWidth() - placeable.width) - ((int) (j >> 32));
                    access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                    placeable.mo550placeAtf8xVGno(IntOffset.m752plusqkQi6aY((((long) ((int) (j & 4294967295L))) & 4294967295L) | (((long) parentWidth) << 32), placeable.apparentToRealOffset), f, function1);
                    return;
                }
                access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo550placeAtf8xVGno(IntOffset.m752plusqkQi6aY(j, placeable.apparentToRealOffset), f, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
        }
    }
}
