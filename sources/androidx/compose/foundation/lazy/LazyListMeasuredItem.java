package androidx.compose.foundation.lazy;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyListMeasuredItem implements LazyLayoutMeasuredItem {
    public int afterContentPadding;
    public LazyLayoutItemAnimator animator;
    public int beforeContentPadding;
    public long constraints;
    public Object contentType;
    public int crossAxisSize;
    public Alignment.Horizontal horizontalAlignment;
    public int index;
    public Object key;
    public LayoutDirection layoutDirection;
    public int mainAxisLayoutSize;
    public int mainAxisSizeWithSpacings;
    public int maxMainAxisOffset;
    public int minMainAxisOffset;
    public boolean nonScrollableItem;
    public int offset;
    public int[] placeableOffsets;
    public List placeables;
    public int size;
    public int spacing;
    public long visualOffset;

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: getConstraints-msEJaDk, reason: not valid java name */
    public final long mo153getConstraintsmsEJaDk() {
        return this.constraints;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final int getLane() {
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: getOffset-Bjo55l4, reason: not valid java name */
    public final long mo154getOffsetBjo55l4(int i) {
        int[] iArr = this.placeableOffsets;
        int i2 = i * 2;
        int i3 = iArr[i2];
        return (((long) iArr[i2 + 1]) & 4294967295L) | (((long) i3) << 32);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final Object getParentData(int i) {
        return ((Placeable) this.placeables.get(i)).getParentData();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final int getPlaceablesCount() {
        return this.placeables.size();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final int getSpan() {
        return 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final boolean isVertical() {
        return true;
    }

    public final void place(Placeable.PlacementScope placementScope, boolean z) {
        GraphicsLayer graphicsLayer;
        if (this.mainAxisLayoutSize == Integer.MIN_VALUE) {
            InlineClassHelperKt.throwIllegalArgumentException("position() should be called first");
        }
        int size = this.placeables.size();
        for (int i = 0; i < size; i++) {
            Placeable placeable = (Placeable) this.placeables.get(i);
            int i2 = this.minMainAxisOffset - placeable.height;
            int i3 = this.maxMainAxisOffset;
            long jMo154getOffsetBjo55l4 = mo154getOffsetBjo55l4(i);
            LazyLayoutItemAnimation animation = this.animator.getAnimation(i, this.key);
            if (animation != null) {
                if (z) {
                    animation.lookaheadOffset = jMo154getOffsetBjo55l4;
                } else {
                    if (!IntOffset.m750equalsimpl0(animation.lookaheadOffset, LazyLayoutItemAnimation.NotInitialized)) {
                        jMo154getOffsetBjo55l4 = animation.lookaheadOffset;
                    }
                    long jM752plusqkQi6aY = IntOffset.m752plusqkQi6aY(jMo154getOffsetBjo55l4, ((IntOffset) animation.placementDelta$delegate.getValue()).packedValue);
                    int i4 = (int) (jMo154getOffsetBjo55l4 & 4294967295L);
                    if ((i4 <= i2 && ((int) (jM752plusqkQi6aY & 4294967295L)) <= i2) || (i4 >= i3 && ((int) (jM752plusqkQi6aY & 4294967295L)) >= i3)) {
                        animation.cancelPlacementAnimation();
                    }
                    jMo154getOffsetBjo55l4 = jM752plusqkQi6aY;
                }
                graphicsLayer = animation.layer;
            } else {
                graphicsLayer = null;
            }
            long jM752plusqkQi6aY2 = IntOffset.m752plusqkQi6aY(jMo154getOffsetBjo55l4, this.visualOffset);
            if (!z && animation != null) {
                animation.finalOffset = jM752plusqkQi6aY2;
            }
            if (graphicsLayer != null) {
                placementScope.getClass();
                Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo564placeAtf8xVGno(IntOffset.m752plusqkQi6aY(jM752plusqkQi6aY2, placeable.apparentToRealOffset), 0.0f, graphicsLayer);
            } else {
                Placeable.PlacementScope.m571placeWithLayeraW9wM$default(placementScope, placeable, jM752plusqkQi6aY2, null, 6);
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final void position(int i, int i2, int i3, int i4) {
        position(i, i3, i4);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public final void setNonScrollableItem() {
        this.nonScrollableItem = true;
    }

    public final void position(int i, int i2, int i3) {
        int[] iArr = this.placeableOffsets;
        this.offset = i;
        this.mainAxisLayoutSize = i3;
        List list = this.placeables;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            Placeable placeable = (Placeable) list.get(i4);
            int i5 = i4 * 2;
            Alignment.Horizontal horizontal = this.horizontalAlignment;
            if (horizontal == null) {
                InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null horizontalAlignment when isVertical == true");
                throw new KotlinNothingValueException();
            }
            iArr[i5] = horizontal.align(placeable.width, i2, this.layoutDirection);
            iArr[i5 + 1] = i;
            i += placeable.height;
        }
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }
}
