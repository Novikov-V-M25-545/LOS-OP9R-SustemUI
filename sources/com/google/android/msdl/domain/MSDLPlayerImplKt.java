package com.google.android.msdl.domain;

import android.os.VibrationEffect;
import com.google.android.msdl.data.model.HapticComposition;
import com.google.android.msdl.data.model.HapticCompositionPrimitive;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MSDLPlayerImplKt {
    public static VibrationEffect composeIntoVibrationEffect$default(HapticComposition hapticComposition, Float f, int i) {
        if ((i & 1) != 0) {
            f = null;
        }
        VibrationEffect.Composition compositionStartComposition = VibrationEffect.startComposition();
        for (HapticCompositionPrimitive hapticCompositionPrimitive : hapticComposition.primitives) {
            compositionStartComposition.addPrimitive(hapticCompositionPrimitive.primitiveId, f != null ? f.floatValue() : hapticCompositionPrimitive.scale, hapticCompositionPrimitive.delayMillis);
        }
        return compositionStartComposition.compose();
    }
}
