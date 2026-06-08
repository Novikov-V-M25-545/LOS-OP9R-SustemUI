package com.android.systemui.statusbar.phone;

import android.util.Log;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.internal.util.function.TriConsumer;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrimController$$ExternalSyntheticLambda6 implements TriConsumer {
    public /* synthetic */ LightBarControllerImpl f$0;

    public final void accept(Object obj, Object obj2, Object obj3) {
        LightBarControllerImpl lightBarControllerImpl = this.f$0;
        ScrimState scrimState = (ScrimState) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        ColorExtractor.GradientColors gradientColors = (ColorExtractor.GradientColors) obj3;
        boolean z = lightBarControllerImpl.mBouncerVisible;
        boolean z2 = lightBarControllerImpl.mForceDarkForScrim;
        boolean z3 = lightBarControllerImpl.mForceLightForScrim;
        boolean z4 = scrimState == ScrimState.BOUNCER || scrimState == ScrimState.BOUNCER_SCRIMMED;
        lightBarControllerImpl.mBouncerVisible = z4;
        boolean z5 = z4 || fFloatValue >= 0.1f;
        boolean zSupportsDarkText = gradientColors.supportsDarkText();
        boolean z6 = z5 && !zSupportsDarkText;
        lightBarControllerImpl.mForceDarkForScrim = z6;
        boolean z7 = z5 && zSupportsDarkText;
        lightBarControllerImpl.mForceLightForScrim = z7;
        if (lightBarControllerImpl.mBouncerVisible != z) {
            lightBarControllerImpl.reevaluate();
        } else if (lightBarControllerImpl.mHasLightNavigationBar) {
            if (z6 != z2) {
                lightBarControllerImpl.reevaluate();
            }
        } else if (z7 != z3) {
            lightBarControllerImpl.reevaluate();
        }
        if (lightBarControllerImpl.mLogStringBuilder == null) {
            lightBarControllerImpl.mLogStringBuilder = new StringBuilder();
        }
        lightBarControllerImpl.mLogStringBuilder.setLength(0);
        StringBuilder sb = lightBarControllerImpl.mLogStringBuilder;
        sb.append("setScrimState()");
        sb.append(" scrimState=");
        sb.append(scrimState);
        sb.append(" scrimBehindAlpha=");
        sb.append(fFloatValue);
        sb.append(" scrimInFrontColor=");
        sb.append(gradientColors);
        sb.append(" forceForScrim=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(" scrimColorIsLight=", " mHasLightNavigationBar=", sb, z5, zSupportsDarkText);
        sb.append(lightBarControllerImpl.mHasLightNavigationBar);
        sb.append(" mBouncerVisible=");
        sb.append(lightBarControllerImpl.mBouncerVisible);
        sb.append(" mForceDarkForScrim=");
        sb.append(lightBarControllerImpl.mForceDarkForScrim);
        sb.append(" mForceLightForScrim=");
        sb.append(lightBarControllerImpl.mForceLightForScrim);
        sb.append(" timestamp=");
        sb.append(System.currentTimeMillis());
        String string = sb.toString();
        lightBarControllerImpl.mLastSetScrimStateLog = string;
        if (LightBarControllerImpl.DEBUG_LOGS) {
            Log.d("LightBarController", string);
        }
    }
}
