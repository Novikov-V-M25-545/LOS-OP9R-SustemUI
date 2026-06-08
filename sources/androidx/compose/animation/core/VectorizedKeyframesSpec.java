package androidx.compose.animation.core;

import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.internal.RuntimeHelpersKt;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.ArcSpline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class VectorizedKeyframesSpec implements VectorizedDurationBasedAnimationSpec {
    public ArcSpline arcSpline;
    public Easing defaultEasing;
    public int durationMillis;
    public MutableIntObjectMap keyframes;
    public AnimationVector lastInitialValue;
    public AnimationVector lastTargetValue;
    public int[] modes;
    public float[] posArray;
    public float[] slopeArray;
    public float[] times;
    public MutableIntList timestamps;
    public AnimationVector valueVector;
    public AnimationVector velocityVector;

    public final int findEntryForTimeMillis(int i) {
        int i2;
        MutableIntList mutableIntList = this.timestamps;
        int i3 = mutableIntList._size;
        if (i3 <= 0) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("");
            throw null;
        }
        int i4 = i3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 <= i4) {
                i2 = (i5 + i4) >>> 1;
                int i6 = mutableIntList.content[i2];
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i4 = i2 - 1;
                } else {
                    i5 = i2 + 1;
                }
            } else {
                i2 = -(i5 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public final int getDelayMillis() {
        return 0;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public final int getDurationMillis() {
        return this.durationMillis;
    }

    public final float getEasedTimeFromIndex(int i, int i2, boolean z) {
        Easing easing;
        float f;
        MutableIntList mutableIntList = this.timestamps;
        if (i >= mutableIntList._size - 1) {
            f = i2;
        } else {
            int i3 = mutableIntList.get(i);
            int i4 = mutableIntList.get(i + 1);
            if (i2 != i3) {
                int i5 = i4 - i3;
                VectorizedKeyframeSpecElementInfo vectorizedKeyframeSpecElementInfo = (VectorizedKeyframeSpecElementInfo) this.keyframes.get(i3);
                if (vectorizedKeyframeSpecElementInfo == null || (easing = vectorizedKeyframeSpecElementInfo.easing) == null) {
                    easing = this.defaultEasing;
                }
                float f2 = i5;
                float fTransform = easing.transform((i2 - i3) / f2);
                return z ? fTransform : ((f2 * fTransform) + i3) / 1000;
            }
            f = i3;
        }
        return f / 1000;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        AnimationVector animationVector4;
        AnimationVector animationVector5;
        ArcSpline.Arc[][] arcArr;
        AnimationVector animationVector6 = animationVector;
        AnimationVector animationVector7 = animationVector2;
        MutableIntList mutableIntList = this.timestamps;
        int[] iArr = VectorizedAnimationSpecKt.EmptyIntArray;
        int i = 0;
        long j2 = (j / 1000000) - ((long) 0);
        int i2 = this.durationMillis;
        long j3 = i2;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        int i3 = (int) j3;
        MutableIntObjectMap mutableIntObjectMap = this.keyframes;
        VectorizedKeyframeSpecElementInfo vectorizedKeyframeSpecElementInfo = (VectorizedKeyframeSpecElementInfo) mutableIntObjectMap.get(i3);
        if (vectorizedKeyframeSpecElementInfo != null) {
            return vectorizedKeyframeSpecElementInfo.vectorValue;
        }
        if (i3 >= i2) {
            return animationVector7;
        }
        if (i3 <= 0) {
            return animationVector6;
        }
        init(animationVector6, animationVector7, animationVector3);
        AnimationVector animationVector8 = this.valueVector;
        animationVector8.getClass();
        if (this.arcSpline != VectorizedAnimationSpecKt.EmptyArcSpline) {
            float easedTimeFromIndex = getEasedTimeFromIndex(findEntryForTimeMillis(i3), i3, false);
            float[] fArr = this.posArray;
            ArcSpline.Arc[][] arcArr2 = this.arcSpline.arcs;
            int length = arcArr2.length - 1;
            float f = arcArr2[0][0].time1;
            float f2 = arcArr2[length][0].time2;
            int length2 = fArr.length;
            if (easedTimeFromIndex < f || easedTimeFromIndex > f2) {
                if (easedTimeFromIndex > f2) {
                    f = f2;
                } else {
                    length = 0;
                }
                float f3 = easedTimeFromIndex - f;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length2 - 1) {
                    ArcSpline.Arc arc = arcArr2[length][i5];
                    boolean z = arc.isLinear;
                    float f4 = arc.ellipseCenterY;
                    float f5 = arc.ellipseCenterX;
                    if (z) {
                        float f6 = arc.time1;
                        float f7 = arc.oneOverDeltaTime;
                        float f8 = arc.x1;
                        arcArr = arcArr2;
                        fArr[i4] = (f5 * f3) + AndroidFlingSpline$$ExternalSyntheticOutline0.m(arc.x2, f8, (f - f6) * f7, f8);
                        float f9 = (f - f6) * f7;
                        float f10 = arc.y1;
                        fArr[i4 + 1] = (f4 * f3) + AndroidFlingSpline$$ExternalSyntheticOutline0.m(arc.y2, f10, f9, f10);
                    } else {
                        arcArr = arcArr2;
                        arc.setPoint(f);
                        fArr[i4] = (arc.calcDX() * f3) + (arc.ellipseA * arc.tmpSinAngle) + f5;
                        fArr[i4 + 1] = (arc.calcDY() * f3) + (arc.ellipseB * arc.tmpCosAngle) + f4;
                    }
                    i4 += 2;
                    i5++;
                    arcArr2 = arcArr;
                }
            } else {
                int length3 = arcArr2.length;
                int i6 = 0;
                boolean z2 = false;
                while (i6 < length3) {
                    int i7 = i;
                    int i8 = i7;
                    while (i7 < length2 - 1) {
                        ArcSpline.Arc arc2 = arcArr2[i6][i8];
                        if (easedTimeFromIndex <= arc2.time2) {
                            if (arc2.isLinear) {
                                float f11 = arc2.time1;
                                float f12 = arc2.oneOverDeltaTime;
                                float f13 = arc2.x1;
                                fArr[i7] = AndroidFlingSpline$$ExternalSyntheticOutline0.m(arc2.x2, f13, (easedTimeFromIndex - f11) * f12, f13);
                                float f14 = arc2.y1;
                                fArr[i7 + 1] = AndroidFlingSpline$$ExternalSyntheticOutline0.m(arc2.y2, f14, (easedTimeFromIndex - f11) * f12, f14);
                            } else {
                                arc2.setPoint(easedTimeFromIndex);
                                fArr[i7] = (arc2.ellipseA * arc2.tmpSinAngle) + arc2.ellipseCenterX;
                                fArr[i7 + 1] = (arc2.ellipseB * arc2.tmpCosAngle) + arc2.ellipseCenterY;
                            }
                            z2 = true;
                        }
                        i7 += 2;
                        i8++;
                    }
                    if (z2) {
                        break;
                    }
                    i6++;
                    i = 0;
                }
            }
            int length4 = fArr.length;
            for (int i9 = 0; i9 < length4; i9++) {
                animationVector8.set$animation_core_release(fArr[i9], i9);
            }
        } else {
            int iFindEntryForTimeMillis = findEntryForTimeMillis(i3);
            float easedTimeFromIndex2 = getEasedTimeFromIndex(iFindEntryForTimeMillis, i3, true);
            VectorizedKeyframeSpecElementInfo vectorizedKeyframeSpecElementInfo2 = (VectorizedKeyframeSpecElementInfo) mutableIntObjectMap.get(mutableIntList.get(iFindEntryForTimeMillis));
            if (vectorizedKeyframeSpecElementInfo2 != null && (animationVector5 = vectorizedKeyframeSpecElementInfo2.vectorValue) != null) {
                animationVector6 = animationVector5;
            }
            VectorizedKeyframeSpecElementInfo vectorizedKeyframeSpecElementInfo3 = (VectorizedKeyframeSpecElementInfo) mutableIntObjectMap.get(mutableIntList.get(iFindEntryForTimeMillis + 1));
            if (vectorizedKeyframeSpecElementInfo3 != null && (animationVector4 = vectorizedKeyframeSpecElementInfo3.vectorValue) != null) {
                animationVector7 = animationVector4;
            }
            int size$animation_core_release = animationVector8.getSize$animation_core_release();
            for (int i10 = 0; i10 < size$animation_core_release; i10++) {
                animationVector8.set$animation_core_release((animationVector7.get$animation_core_release(i10) * easedTimeFromIndex2) + ((1 - easedTimeFromIndex2) * animationVector6.get$animation_core_release(i10)), i10);
            }
        }
        return animationVector8;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        int[] iArr = VectorizedAnimationSpecKt.EmptyIntArray;
        int i = 0;
        long j2 = (j / 1000000) - ((long) 0);
        long j3 = this.durationMillis;
        if (j2 < 0) {
            j2 = 0;
        }
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 < 0) {
            return animationVector3;
        }
        init(animationVector, animationVector2, animationVector3);
        AnimationVector animationVector4 = this.velocityVector;
        animationVector4.getClass();
        if (this.arcSpline != VectorizedAnimationSpecKt.EmptyArcSpline) {
            int i2 = (int) j4;
            float easedTimeFromIndex = getEasedTimeFromIndex(findEntryForTimeMillis(i2), i2, false);
            float[] fArr = this.slopeArray;
            ArcSpline.Arc[][] arcArr = this.arcSpline.arcs;
            float f = arcArr[0][0].time1;
            float f2 = arcArr[arcArr.length - 1][0].time2;
            if (easedTimeFromIndex < f) {
                easedTimeFromIndex = f;
            }
            if (easedTimeFromIndex <= f2) {
                f2 = easedTimeFromIndex;
            }
            int length = fArr.length;
            boolean z = false;
            for (ArcSpline.Arc[] arcArr2 : arcArr) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < length - 1) {
                    ArcSpline.Arc arc = arcArr2[i4];
                    if (f2 <= arc.time2) {
                        if (arc.isLinear) {
                            fArr[i3] = arc.ellipseCenterX;
                            fArr[i3 + 1] = arc.ellipseCenterY;
                        } else {
                            arc.setPoint(f2);
                            fArr[i3] = arc.calcDX();
                            fArr[i3 + 1] = arc.calcDY();
                        }
                        z = true;
                    }
                    i3 += 2;
                    i4++;
                }
                if (z) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i < length2) {
                animationVector4.set$animation_core_release(fArr[i], i);
                i++;
            }
        } else {
            AnimationVector valueFromNanos = getValueFromNanos((j4 - 1) * 1000000, animationVector, animationVector2, animationVector3);
            AnimationVector valueFromNanos2 = getValueFromNanos(j4 * 1000000, animationVector, animationVector2, animationVector3);
            int size$animation_core_release = valueFromNanos.getSize$animation_core_release();
            while (i < size$animation_core_release) {
                animationVector4.set$animation_core_release((valueFromNanos.get$animation_core_release(i) - valueFromNanos2.get$animation_core_release(i)) * 1000.0f, i);
                i++;
            }
        }
        return animationVector4;
    }

    public final void init(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        float[] fArr;
        MutableIntObjectMap mutableIntObjectMap = this.keyframes;
        MutableIntList mutableIntList = this.timestamps;
        boolean z = this.arcSpline != VectorizedAnimationSpecKt.EmptyArcSpline;
        if (this.valueVector == null) {
            this.valueVector = animationVector.newVector$animation_core_release();
            this.velocityVector = animationVector3.newVector$animation_core_release();
            int i = mutableIntList._size;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = mutableIntList.get(i2) / 1000;
            }
            this.times = fArr2;
            int i3 = mutableIntList._size;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = 0;
            }
            this.modes = iArr;
        }
        if (z) {
            if (this.arcSpline != VectorizedAnimationSpecKt.EmptyArcSpline && Intrinsics.areEqual(this.lastInitialValue, animationVector) && Intrinsics.areEqual(this.lastTargetValue, animationVector2)) {
                return;
            }
            this.lastInitialValue = animationVector;
            this.lastTargetValue = animationVector2;
            int size$animation_core_release = animationVector.getSize$animation_core_release() + (animationVector.getSize$animation_core_release() % 2);
            this.posArray = new float[size$animation_core_release];
            this.slopeArray = new float[size$animation_core_release];
            int i5 = mutableIntList._size;
            float[][] fArr3 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = mutableIntList.get(i6);
                VectorizedKeyframeSpecElementInfo vectorizedKeyframeSpecElementInfo = (VectorizedKeyframeSpecElementInfo) mutableIntObjectMap.get(i7);
                if (i7 == 0 && vectorizedKeyframeSpecElementInfo == null) {
                    fArr = new float[size$animation_core_release];
                    for (int i8 = 0; i8 < size$animation_core_release; i8++) {
                        fArr[i8] = animationVector.get$animation_core_release(i8);
                    }
                } else if (i7 == this.durationMillis && vectorizedKeyframeSpecElementInfo == null) {
                    fArr = new float[size$animation_core_release];
                    for (int i9 = 0; i9 < size$animation_core_release; i9++) {
                        fArr[i9] = animationVector2.get$animation_core_release(i9);
                    }
                } else {
                    vectorizedKeyframeSpecElementInfo.getClass();
                    AnimationVector animationVector4 = vectorizedKeyframeSpecElementInfo.vectorValue;
                    float[] fArr4 = new float[size$animation_core_release];
                    for (int i10 = 0; i10 < size$animation_core_release; i10++) {
                        fArr4[i10] = animationVector4.get$animation_core_release(i10);
                    }
                    fArr = fArr4;
                }
                fArr3[i6] = fArr;
            }
            this.arcSpline = new ArcSpline(this.modes, this.times, fArr3);
        }
    }
}
