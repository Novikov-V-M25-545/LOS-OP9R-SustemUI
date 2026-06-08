package com.android.systemui.statusbar.notification;

import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface Roundable {
    default void applyRoundnessAndInvalidate() {
        getRoundableState().targetView.invalidate();
    }

    default float getBottomCornerRadius() {
        RoundableState roundableState = getRoundableState();
        int clipHeight = roundableState.roundable.getClipHeight();
        float f = roundableState.topRoundness;
        float f2 = roundableState.maxRadius;
        float f3 = f * f2;
        float f4 = roundableState.bottomRoundness;
        float f5 = f2 * f4;
        if (clipHeight == 0) {
            return 0.0f;
        }
        float f6 = f3 + f5;
        float f7 = clipHeight;
        return f6 > f7 ? f5 - (((f6 - f7) * f4) / (f + f4)) : f5;
    }

    int getClipHeight();

    RoundableState getRoundableState();

    default float getTopCornerRadius() {
        RoundableState roundableState = getRoundableState();
        int clipHeight = roundableState.roundable.getClipHeight();
        float f = roundableState.topRoundness;
        float f2 = roundableState.maxRadius;
        float f3 = f * f2;
        float f4 = roundableState.bottomRoundness;
        float f5 = f2 * f4;
        if (clipHeight == 0) {
            return 0.0f;
        }
        float f6 = f5 + f3;
        float f7 = clipHeight;
        return f6 > f7 ? f3 - (((f6 - f7) * f) / (f + f4)) : f3;
    }

    default boolean hasRoundedCorner() {
        return (getRoundableState().topRoundness == 0.0f && getRoundableState().bottomRoundness == 0.0f) ? false : true;
    }

    default boolean requestBottomRoundness(float f, SourceType$Companion$from$1 sourceType$Companion$from$1, boolean z) {
        Map map = getRoundableState().bottomRoundnessMap;
        Float fM2652maxOrNull = CollectionsKt.m2652maxOrNull((Iterable) map.values());
        float fFloatValue = fM2652maxOrNull != null ? fM2652maxOrNull.floatValue() : 0.0f;
        if (f == 0.0f) {
            map.remove(sourceType$Companion$from$1);
        } else {
            map.put(sourceType$Companion$from$1, Float.valueOf(f));
        }
        Float fM2652maxOrNull2 = CollectionsKt.m2652maxOrNull((Iterable) map.values());
        float fFloatValue2 = fM2652maxOrNull2 != null ? fM2652maxOrNull2.floatValue() : 0.0f;
        if (fFloatValue == fFloatValue2) {
            return false;
        }
        RoundableState roundableState = getRoundableState();
        boolean z2 = roundableState.targetView.getTag(roundableState.bottomAnimatable.getAnimatorTag()) != null && Math.abs(fFloatValue2 - fFloatValue) > 0.5f;
        RoundableState roundableState2 = getRoundableState();
        PropertyAnimator.setProperty(roundableState2.targetView, roundableState2.bottomAnimatable, fFloatValue2, RoundableState.DURATION, z2 || z);
        return true;
    }

    default boolean requestRoundness(float f, float f2, SourceType$Companion$from$1 sourceType$Companion$from$1, boolean z) {
        return requestTopRoundness(f, sourceType$Companion$from$1, z) || requestBottomRoundness(f2, sourceType$Companion$from$1, z);
    }

    default void requestRoundnessReset(SourceType$Companion$from$1 sourceType$Companion$from$1) {
        requestRoundness(0.0f, 0.0f, sourceType$Companion$from$1, getRoundableState().targetView.isShown());
    }

    default boolean requestTopRoundness(float f, SourceType$Companion$from$1 sourceType$Companion$from$1, boolean z) {
        Map map = getRoundableState().topRoundnessMap;
        Float fM2652maxOrNull = CollectionsKt.m2652maxOrNull((Iterable) map.values());
        float fFloatValue = fM2652maxOrNull != null ? fM2652maxOrNull.floatValue() : 0.0f;
        if (f == 0.0f) {
            map.remove(sourceType$Companion$from$1);
        } else {
            map.put(sourceType$Companion$from$1, Float.valueOf(f));
        }
        Float fM2652maxOrNull2 = CollectionsKt.m2652maxOrNull((Iterable) map.values());
        float fFloatValue2 = fM2652maxOrNull2 != null ? fM2652maxOrNull2.floatValue() : 0.0f;
        if (fFloatValue == fFloatValue2) {
            return false;
        }
        RoundableState roundableState = getRoundableState();
        boolean z2 = roundableState.targetView.getTag(roundableState.topAnimatable.getAnimatorTag()) != null && Math.abs(fFloatValue2 - fFloatValue) > 0.5f;
        RoundableState roundableState2 = getRoundableState();
        PropertyAnimator.setProperty(roundableState2.targetView, roundableState2.topAnimatable, fFloatValue2, RoundableState.DURATION, z2 || z);
        return true;
    }
}
