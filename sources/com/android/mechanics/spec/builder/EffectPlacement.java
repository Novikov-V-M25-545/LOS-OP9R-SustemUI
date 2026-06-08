package com.android.mechanics.spec.builder;

import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class EffectPlacement {
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static void m884constructorimpl(long j) {
        if (Math.abs(m889getStartimpl(j)) > Float.MAX_VALUE) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX INFO: renamed from: getEnd-impl, reason: not valid java name */
    public static final float m885getEndimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: getSortOrder-impl$frameworks__libs__systemui__mechanics__android_common__mechanics, reason: not valid java name */
    public static final float m888x4534d3bc(long j) {
        int iOrdinal = m890getTypeimpl(j).ordinal();
        if (iOrdinal == 0) {
            return m889getStartimpl(j);
        }
        if (iOrdinal == 1) {
            return Math.nextAfter(m889getStartimpl(j), Double.NEGATIVE_INFINITY);
        }
        if (iOrdinal == 2) {
            return Math.nextUp(m889getStartimpl(j));
        }
        if (iOrdinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return (m885getEndimpl(j) + m889getStartimpl(j)) / 2;
    }

    /* JADX INFO: renamed from: getStart-impl, reason: not valid java name */
    public static final float m889getStartimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX INFO: renamed from: getType-impl, reason: not valid java name */
    public static final EffectPlacemenType m890getTypeimpl(long j) {
        return Float.isNaN(m885getEndimpl(j)) ? EffectPlacemenType.At : m885getEndimpl(j) == Float.NEGATIVE_INFINITY ? EffectPlacemenType.Before : m885getEndimpl(j) == Float.POSITIVE_INFINITY ? EffectPlacemenType.After : EffectPlacemenType.Between;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m891toStringimpl(long j) {
        return AppCompatTextHelper$$ExternalSyntheticOutline0.m("EffectPlacement(start=", m889getStartimpl(j), ", end=", m885getEndimpl(j), ")");
    }
}
