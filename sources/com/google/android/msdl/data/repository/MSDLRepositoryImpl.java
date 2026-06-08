package com.google.android.msdl.data.repository;

import com.google.android.msdl.data.model.HapticToken;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MSDLRepositoryImpl {
    public static final Map HAPTIC_DATA;
    public static final int[] SPIN_WAVEFORM_AMPLITUDES;
    public static final long[] SPIN_WAVEFORM_TIMINGS;

    static {
        long[] jArr = {20, 20, 3, 43, 20, 20, 3};
        int[] iArr = {40, 80, 40, 0, 40, 80, 40};
        long[] jArrCopyOf = Arrays.copyOf(jArr, 8);
        jArrCopyOf[7] = 56;
        int length = jArrCopyOf.length;
        long[] jArrCopyOf2 = Arrays.copyOf(jArrCopyOf, length + 7);
        System.arraycopy(jArr, 0, jArrCopyOf2, length, 7);
        int length2 = jArrCopyOf2.length;
        long[] jArrCopyOf3 = Arrays.copyOf(jArrCopyOf2, length2 + 1);
        jArrCopyOf3[length2] = 56;
        int length3 = jArrCopyOf3.length;
        long[] jArrCopyOf4 = Arrays.copyOf(jArrCopyOf3, length3 + 7);
        System.arraycopy(jArr, 0, jArrCopyOf4, length3, 7);
        SPIN_WAVEFORM_TIMINGS = jArrCopyOf4;
        int[] iArrCopyOf = Arrays.copyOf(iArr, 8);
        iArrCopyOf[7] = 10;
        int length4 = iArrCopyOf.length;
        int[] iArrCopyOf2 = Arrays.copyOf(iArrCopyOf, length4 + 7);
        System.arraycopy(iArr, 0, iArrCopyOf2, length4, 7);
        int length5 = iArrCopyOf2.length;
        int[] iArrCopyOf3 = Arrays.copyOf(iArrCopyOf2, length5 + 1);
        iArrCopyOf3[length5] = 10;
        int length6 = iArrCopyOf3.length;
        int[] iArrCopyOf4 = Arrays.copyOf(iArrCopyOf3, length6 + 7);
        System.arraycopy(iArr, 0, iArrCopyOf4, length6, 7);
        SPIN_WAVEFORM_AMPLITUDES = iArrCopyOf4;
        HAPTIC_DATA = MapsKt.mapOf(new Pair(HapticToken.NEGATIVE_CONFIRMATION_HIGH_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE), new Pair(HapticToken.NEGATIVE_CONFIRMATION_MEDIUM_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$11), new Pair(HapticToken.POSITIVE_CONFIRMATION_HIGH_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$12), new Pair(HapticToken.POSITIVE_CONFIRMATION_MEDIUM_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$13), new Pair(HapticToken.POSITIVE_CONFIRMATION_LOW_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$14), new Pair(HapticToken.NEUTRAL_CONFIRMATION_HIGH_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$15), new Pair(HapticToken.NEUTRAL_CONFIRMATION_MEDIUM_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$16), new Pair(HapticToken.LONG_PRESS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$17), new Pair(HapticToken.SWIPE_THRESHOLD_INDICATOR, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$18), new Pair(HapticToken.TAP_HIGH_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$1), new Pair(HapticToken.TAP_MEDIUM_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$2), new Pair(HapticToken.DRAG_THRESHOLD_INDICATOR, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$3), new Pair(HapticToken.DRAG_INDICATOR_CONTINUOUS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$4), new Pair(HapticToken.DRAG_INDICATOR_DISCRETE, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$5), new Pair(HapticToken.TAP_LOW_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$6), new Pair(HapticToken.KEYPRESS_STANDARD, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$7), new Pair(HapticToken.KEYPRESS_SPACEBAR, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$8), new Pair(HapticToken.KEYPRESS_RETURN, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$9), new Pair(HapticToken.KEYPRESS_DELETE, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE$10));
    }
}
