package com.android.systemui.brightness.ui.compose;

import androidx.compose.ui.draw.CacheDrawScope;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda20 implements Function1 {
    public /* synthetic */ long f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
        long jMo59toSizeXkaWNTQ = cacheDrawScope.mo59toSizeXkaWNTQ(Dimensions.SliderBackgroundFrameSize);
        float f = 2;
        int i = (int) (jMo59toSizeXkaWNTQ >> 32);
        int i2 = (int) (jMo59toSizeXkaWNTQ & 4294967295L);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((Float.intBitsToFloat(i) * f) + Float.intBitsToFloat((int) (cacheDrawScope.cacheParams.mo347getSizeNHjbRc() >> 32)))) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat(i2) * f) + Float.intBitsToFloat((int) (cacheDrawScope.cacheParams.mo347getSizeNHjbRc() & 4294967295L)))) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(-Float.intBitsToFloat(i))) << 32) | (((long) Float.floatToRawIntBits(-Float.intBitsToFloat(i2))) & 4294967295L);
        float density = cacheDrawScope.getDensity() * Dimensions.SliderBackgroundRoundedCorner;
        long jFloatToRawIntBits3 = Float.floatToRawIntBits(density);
        long jFloatToRawIntBits4 = Float.floatToRawIntBits(density);
        BrightnessSliderKt$$ExternalSyntheticLambda23 brightnessSliderKt$$ExternalSyntheticLambda23 = new BrightnessSliderKt$$ExternalSyntheticLambda23();
        brightnessSliderKt$$ExternalSyntheticLambda23.f$0 = j;
        brightnessSliderKt$$ExternalSyntheticLambda23.f$1 = jFloatToRawIntBits2;
        brightnessSliderKt$$ExternalSyntheticLambda23.f$2 = jFloatToRawIntBits;
        brightnessSliderKt$$ExternalSyntheticLambda23.f$3 = (jFloatToRawIntBits3 << 32) | (jFloatToRawIntBits4 & 4294967295L);
        VarHandle.storeStoreFence();
        return cacheDrawScope.onDrawBehind(brightnessSliderKt$$ExternalSyntheticLambda23);
    }
}
