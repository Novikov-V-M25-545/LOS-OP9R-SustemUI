package com.android.systemui.qs.tileimpl;

import android.animation.ValueAnimator;
import android.os.VibrationEffect;
import android.util.Log;
import com.android.systemui.haptics.qs.QSLongPressEffect;
import com.android.systemui.statusbar.VibratorHelper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileViewImpl$initLongPressEffectCallback$1 {
    public /* synthetic */ QSTileViewImpl this$0;

    public final void onReverseAnimator(boolean z) {
        QSLongPressEffect qSLongPressEffect;
        QSTileViewImpl qSTileViewImpl = this.this$0;
        ValueAnimator valueAnimator = qSTileViewImpl.longPressEffectAnimator;
        if (valueAnimator != null) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            if (z && (qSLongPressEffect = qSTileViewImpl.longPressEffect) != null && qSLongPressEffect.hasPrimitives) {
                int[] iArr = qSLongPressEffect.durations;
                int i = iArr != null ? iArr[0] : 0;
                float f = animatedFraction * qSLongPressEffect.effectDuration;
                VibrationEffect vibrationEffectCompose = null;
                if (f != 0.0f) {
                    if (i == 0) {
                        Log.d("LongPressHapticBuilder", "Cannot play reverse haptics because LOW_TICK is not supported");
                    } else {
                        int i2 = (int) (f / i);
                        if (i2 != 0) {
                            VibrationEffect.Composition compositionStartComposition = VibrationEffect.startComposition();
                            float f2 = 0.08f / i2;
                            for (int i3 = 0; i3 < i2; i3++) {
                                compositionStartComposition.addPrimitive(8, Math.max(0.08f - (i3 * f2), 0.0f), 0);
                            }
                            vibrationEffectCompose = compositionStartComposition.compose();
                        }
                    }
                }
                VibratorHelper vibratorHelper = qSLongPressEffect.vibratorHelper;
                if (vibratorHelper != null) {
                    vibratorHelper.cancel();
                }
                qSLongPressEffect.vibrate(vibrationEffectCompose);
            }
            valueAnimator.reverse();
        }
    }
}
