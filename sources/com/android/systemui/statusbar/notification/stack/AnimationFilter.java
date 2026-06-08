package com.android.systemui.statusbar.notification.stack;

import android.util.Property;
import androidx.collection.ArraySet;
import java.util.ConcurrentModificationException;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class AnimationFilter {
    public boolean animateAlpha;
    public boolean animateHeight;
    public boolean animateHideSensitive;
    public boolean animateTopInset;
    public boolean animateX;
    public boolean animateY;
    public boolean animateZ;
    public long customDelay;
    public boolean hasDelays;
    public boolean hasGoToFullShadeEvent;
    public final ArraySet mAnimatedProperties = new ArraySet(0);

    public final void combineFilter(AnimationFilter animationFilter) {
        this.animateAlpha |= animationFilter.animateAlpha;
        this.animateX |= animationFilter.animateX;
        this.animateY |= animationFilter.animateY;
        this.animateZ |= animationFilter.animateZ;
        this.animateHeight |= animationFilter.animateHeight;
        this.animateTopInset |= animationFilter.animateTopInset;
        this.animateHideSensitive |= animationFilter.animateHideSensitive;
        this.hasDelays |= animationFilter.hasDelays;
        ArraySet arraySet = animationFilter.mAnimatedProperties;
        ArraySet arraySet2 = this.mAnimatedProperties;
        arraySet2.getClass();
        int i = arraySet._size;
        arraySet2.ensureCapacity(arraySet2._size + i);
        if (arraySet2._size != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                arraySet2.add(arraySet.array[i2]);
            }
        } else if (i > 0) {
            ArraysKt.copyInto$default(0, i, 6, arraySet.hashes, arraySet2.hashes);
            ArraysKt.copyInto$default(0, i, 6, arraySet.array, arraySet2.array);
            if (arraySet2._size != 0) {
                throw new ConcurrentModificationException();
            }
            arraySet2._size = i;
        }
    }

    public final void reset() {
        this.animateAlpha = false;
        this.animateX = false;
        this.animateY = false;
        this.animateZ = false;
        this.animateHeight = false;
        this.animateTopInset = false;
        this.animateHideSensitive = false;
        this.hasDelays = false;
        this.hasGoToFullShadeEvent = false;
        this.customDelay = -1L;
        this.mAnimatedProperties.clear();
    }

    public boolean shouldAnimateProperty(Property property) {
        return this.mAnimatedProperties.contains(property);
    }
}
