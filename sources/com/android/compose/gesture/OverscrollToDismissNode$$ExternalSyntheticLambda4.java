package com.android.compose.gesture;

import androidx.collection.MutableIntLongMap;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.ui.unit.Dp;
import com.android.mechanics.MotionValue;
import com.android.mechanics.effects.MagneticDetach;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.builder.EffectPlacement;
import com.android.mechanics.spec.builder.MotionSpecBuilderImpl;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OverscrollToDismissNode$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OverscrollToDismissNode$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        int i;
        long j2;
        long j3;
        int i2;
        long[] jArr;
        long[] jArr2;
        int i3;
        int[] iArr;
        int i4 = 1;
        switch (this.$r8$classId) {
            case 0:
                MotionValue motionValue = (MotionValue) obj;
                Boolean bool = (Boolean) motionValue.impl.computedSemanticState(OverscrollToDismissNode.isDismissedState);
                return Boolean.valueOf(((bool != null ? bool.booleanValue() : false) && motionValue.impl.getComputedIsStable()) ? false : true);
            default:
                MotionSpecBuilderImpl motionSpecBuilderImpl = (MotionSpecBuilderImpl) obj;
                SemanticKey semanticKey = MagneticDetach.Defaults.AttachDetachState;
                SemanticKey semanticKey2 = MagneticDetach.Defaults.AttachedValue;
                float f = MagneticDetach.Defaults.DetachPosition;
                float f2 = MagneticDetach.Defaults.AttachPosition;
                long j4 = MagneticDetach.Defaults.Spring;
                MagneticDetach magneticDetach = new MagneticDetach();
                magneticDetach.semanticState = semanticKey;
                magneticDetach.semanticAttachedValue = semanticKey2;
                magneticDetach.detachPosition = f;
                magneticDetach.attachPosition = f2;
                magneticDetach.attachScale = (f2 / f) * 0.3f;
                magneticDetach.detachSpring = j4;
                magneticDetach.attachSpring = j4;
                float f3 = Dp.Hairline;
                if (Float.compare(f2, f) > 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                VarHandle.storeStoreFence();
                MutableIntObjectMap mutableIntObjectMap = motionSpecBuilderImpl.placedEffects;
                int i5 = mutableIntObjectMap._size + 1;
                mutableIntObjectMap.set(i5, magneticDetach);
                MutableIntLongMap mutableIntLongMap = motionSpecBuilderImpl.absoluteEffectPlacements;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L);
                EffectPlacement.m884constructorimpl(jFloatToRawIntBits);
                mutableIntLongMap.getClass();
                int i6 = -862048943;
                int iHashCode = Integer.hashCode(i5) * (-862048943);
                int i7 = iHashCode ^ (iHashCode << 16);
                int i8 = i7 >>> 7;
                int i9 = i7 & 127;
                int i10 = mutableIntLongMap._capacity;
                int i11 = i8 & i10;
                int i12 = 0;
                while (true) {
                    long[] jArr3 = mutableIntLongMap.metadata;
                    int i13 = i11 >> 3;
                    int i14 = (i11 & 7) << 3;
                    int i15 = i4;
                    long j5 = (((-i14) >> 63) & (jArr3[i13 + i4] << (64 - i14))) | (jArr3[i13] >>> i14);
                    long j6 = i9;
                    long j7 = j5 ^ (j6 * 72340172838076673L);
                    long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L);
                    while (true) {
                        if (j8 != 0) {
                            int iNumberOfTrailingZeros = (i11 + (Long.numberOfTrailingZeros(j8) >> 3)) & i10;
                            int i16 = i6;
                            if (mutableIntLongMap.keys[iNumberOfTrailingZeros] == i5) {
                                j = jFloatToRawIntBits;
                                i2 = iNumberOfTrailingZeros;
                                i = i5;
                            } else {
                                j8 &= j8 - 1;
                                i6 = i16;
                            }
                        } else {
                            int i17 = i6;
                            if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                                int iFindFirstAvailableSlot = mutableIntLongMap.findFirstAvailableSlot(i8);
                                long j9 = 255;
                                char c = 7;
                                if (mutableIntLongMap.growthLimit != 0 || ((mutableIntLongMap.metadata[iFindFirstAvailableSlot >> 3] >> ((iFindFirstAvailableSlot & 7) << 3)) & 255) == 254) {
                                    j = jFloatToRawIntBits;
                                    i = i5;
                                    j2 = 255;
                                    j3 = 128;
                                } else {
                                    int i18 = mutableIntLongMap._capacity;
                                    if (i18 > 8) {
                                        j = jFloatToRawIntBits;
                                        i = i5;
                                        if (Long.compareUnsigned(((long) mutableIntLongMap._size) * 32, ((long) i18) * 25) <= 0) {
                                            long[] jArr4 = mutableIntLongMap.metadata;
                                            int i19 = mutableIntLongMap._capacity;
                                            int[] iArr2 = mutableIntLongMap.keys;
                                            long[] jArr5 = mutableIntLongMap.values;
                                            int i20 = (i19 + 7) >> 3;
                                            int i21 = 0;
                                            while (i21 < i20) {
                                                long j10 = jArr4[i21] & (-9187201950435737472L);
                                                jArr4[i21] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
                                                i21++;
                                                j9 = j9;
                                            }
                                            j2 = j9;
                                            j3 = 128;
                                            int length = jArr4.length;
                                            int i22 = length - 1;
                                            int i23 = length - 2;
                                            long j11 = 72057594037927935L;
                                            jArr4[i23] = (jArr4[i23] & 72057594037927935L) | (-72057594037927936L);
                                            jArr4[i22] = jArr4[0];
                                            int i24 = 0;
                                            while (i24 != i19) {
                                                int i25 = i24 >> 3;
                                                int i26 = (i24 & 7) << 3;
                                                long j12 = (jArr4[i25] >> i26) & j2;
                                                if (j12 != 128 && j12 == 254) {
                                                    int iHashCode2 = Integer.hashCode(iArr2[i24]) * i17;
                                                    int i27 = iHashCode2 ^ (iHashCode2 << 16);
                                                    int i28 = i27 >>> 7;
                                                    int iFindFirstAvailableSlot2 = mutableIntLongMap.findFirstAvailableSlot(i28);
                                                    int i29 = i28 & i19;
                                                    char c2 = c;
                                                    if (((iFindFirstAvailableSlot2 - i29) & i19) / 8 == ((i24 - i29) & i19) / 8) {
                                                        long j13 = j11;
                                                        jArr4[i25] = (((long) (i27 & 127)) << i26) | (jArr4[i25] & (~(j2 << i26)));
                                                        jArr4[jArr4.length - 1] = (jArr4[0] & j13) | Long.MIN_VALUE;
                                                        i24++;
                                                        c = c2;
                                                        j11 = j13;
                                                    } else {
                                                        long j14 = j11;
                                                        int i30 = iFindFirstAvailableSlot2 >> 3;
                                                        long j15 = jArr4[i30];
                                                        int i31 = (iFindFirstAvailableSlot2 & 7) << 3;
                                                        if (((j15 >> i31) & j2) == 128) {
                                                            i3 = i19;
                                                            iArr = iArr2;
                                                            jArr4[i30] = ((~(j2 << i31)) & j15) | (((long) (i27 & 127)) << i31);
                                                            jArr4[i25] = (jArr4[i25] & (~(j2 << i26))) | (128 << i26);
                                                            iArr[iFindFirstAvailableSlot2] = iArr[i24];
                                                            iArr[i24] = 0;
                                                            jArr5[iFindFirstAvailableSlot2] = jArr5[i24];
                                                            jArr5[i24] = 0;
                                                        } else {
                                                            i3 = i19;
                                                            iArr = iArr2;
                                                            jArr4[i30] = ((~(j2 << i31)) & j15) | (((long) (i27 & 127)) << i31);
                                                            int i32 = iArr[iFindFirstAvailableSlot2];
                                                            iArr[iFindFirstAvailableSlot2] = iArr[i24];
                                                            iArr[i24] = i32;
                                                            long j16 = jArr5[iFindFirstAvailableSlot2];
                                                            jArr5[iFindFirstAvailableSlot2] = jArr5[i24];
                                                            jArr5[i24] = j16;
                                                            i24--;
                                                        }
                                                        jArr4[jArr4.length - 1] = (jArr4[0] & j14) | Long.MIN_VALUE;
                                                        i24++;
                                                        i19 = i3;
                                                        c = c2;
                                                        j11 = j14;
                                                        iArr2 = iArr;
                                                    }
                                                } else {
                                                    i24++;
                                                }
                                            }
                                            mutableIntLongMap.growthLimit = ScatterMapKt.loadedCapacity(mutableIntLongMap._capacity) - mutableIntLongMap._size;
                                        }
                                        iFindFirstAvailableSlot = mutableIntLongMap.findFirstAvailableSlot(i8);
                                    } else {
                                        j = jFloatToRawIntBits;
                                        i = i5;
                                    }
                                    j2 = 255;
                                    j3 = 128;
                                    int iNextCapacity = ScatterMapKt.nextCapacity(mutableIntLongMap._capacity);
                                    long[] jArr6 = mutableIntLongMap.metadata;
                                    int[] iArr3 = mutableIntLongMap.keys;
                                    long[] jArr7 = mutableIntLongMap.values;
                                    int i33 = mutableIntLongMap._capacity;
                                    mutableIntLongMap.initializeStorage(iNextCapacity);
                                    long[] jArr8 = mutableIntLongMap.metadata;
                                    int[] iArr4 = mutableIntLongMap.keys;
                                    long[] jArr9 = mutableIntLongMap.values;
                                    int i34 = mutableIntLongMap._capacity;
                                    int i35 = 0;
                                    while (i35 < i33) {
                                        if (((jArr6[i35 >> 3] >> ((i35 & 7) << 3)) & 255) < 128) {
                                            int i36 = iArr3[i35];
                                            int iHashCode3 = Integer.hashCode(i36) * i17;
                                            int i37 = iHashCode3 ^ (iHashCode3 << 16);
                                            int iFindFirstAvailableSlot3 = mutableIntLongMap.findFirstAvailableSlot(i37 >>> 7);
                                            jArr = jArr8;
                                            jArr2 = jArr6;
                                            long j17 = i37 & 127;
                                            int i38 = iFindFirstAvailableSlot3 >> 3;
                                            int i39 = (iFindFirstAvailableSlot3 & 7) << 3;
                                            long j18 = (jArr[i38] & (~(255 << i39))) | (j17 << i39);
                                            jArr[i38] = j18;
                                            jArr[(((iFindFirstAvailableSlot3 - 7) & i34) + (i34 & 7)) >> 3] = j18;
                                            iArr4[iFindFirstAvailableSlot3] = i36;
                                            jArr9[iFindFirstAvailableSlot3] = jArr7[i35];
                                        } else {
                                            jArr = jArr8;
                                            jArr2 = jArr6;
                                        }
                                        i35++;
                                        jArr6 = jArr2;
                                        jArr8 = jArr;
                                    }
                                    iFindFirstAvailableSlot = mutableIntLongMap.findFirstAvailableSlot(i8);
                                }
                                mutableIntLongMap._size++;
                                int i40 = mutableIntLongMap.growthLimit;
                                long[] jArr10 = mutableIntLongMap.metadata;
                                int i41 = iFindFirstAvailableSlot >> 3;
                                long j19 = jArr10[i41];
                                int i42 = (iFindFirstAvailableSlot & 7) << 3;
                                if (((j19 >> i42) & j2) != j3) {
                                    i15 = 0;
                                }
                                mutableIntLongMap.growthLimit = i40 - i15;
                                int i43 = mutableIntLongMap._capacity;
                                long j20 = (j19 & (~(j2 << i42))) | (j6 << i42);
                                jArr10[i41] = j20;
                                jArr10[(((iFindFirstAvailableSlot - 7) & i43) + (i43 & 7)) >> 3] = j20;
                                i2 = ~iFindFirstAvailableSlot;
                            } else {
                                i12 += 8;
                                i11 = (i11 + i12) & i10;
                                i6 = i17;
                                i4 = i15;
                            }
                        }
                    }
                }
                if (i2 < 0) {
                    i2 = ~i2;
                }
                mutableIntLongMap.keys[i2] = i;
                mutableIntLongMap.values[i2] = j;
                return Unit.INSTANCE;
        }
    }
}
