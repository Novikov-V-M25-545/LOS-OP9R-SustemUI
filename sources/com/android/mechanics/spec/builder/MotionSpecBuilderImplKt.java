package com.android.mechanics.spec.builder;

import com.android.mechanics.effects.MagneticDetach;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MotionSpecBuilderImplKt {
    /* JADX INFO: renamed from: access$measureEffect-VYxtfWs, reason: not valid java name */
    public static final long m893access$measureEffectVYxtfWs(MotionSpecBuilderImpl motionSpecBuilderImpl, Effect effect, long j) {
        int iOrdinal = EffectPlacement.m890getTypeimpl(j).ordinal();
        if (iOrdinal == 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                if (!(effect instanceof MagneticDetach)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                float fIntrinsicSize = ((MagneticDetach) effect).intrinsicSize(motionSpecBuilderImpl);
                if (Math.abs(fIntrinsicSize) <= Float.MAX_VALUE) {
                    if (fIntrinsicSize < 0.0f) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    float fM889getStartimpl = EffectPlacement.m889getStartimpl(j);
                    float fM889getStartimpl2 = EffectPlacement.m889getStartimpl(j) + fIntrinsicSize;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fM889getStartimpl)) << 32) | (((long) Float.floatToRawIntBits(fM889getStartimpl2)) & 4294967295L);
                    EffectPlacement.m884constructorimpl(jFloatToRawIntBits);
                    return jFloatToRawIntBits;
                }
            }
        } else {
            if (!(effect instanceof MagneticDetach)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            float fIntrinsicSize2 = ((MagneticDetach) effect).intrinsicSize(motionSpecBuilderImpl);
            if (Math.abs(fIntrinsicSize2) <= Float.MAX_VALUE) {
                if (fIntrinsicSize2 < 0.0f) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                float fM889getStartimpl3 = EffectPlacement.m889getStartimpl(j);
                float fM889getStartimpl4 = EffectPlacement.m889getStartimpl(j) - fIntrinsicSize2;
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fM889getStartimpl3)) << 32) | (((long) Float.floatToRawIntBits(fM889getStartimpl4)) & 4294967295L);
                EffectPlacement.m884constructorimpl(jFloatToRawIntBits2);
                return jFloatToRawIntBits2;
            }
        }
        return j;
    }
}
