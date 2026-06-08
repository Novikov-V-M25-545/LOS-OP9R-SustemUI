package com.android.systemui.unfold;

import android.os.SystemProperties;
import android.os.VibrationEffect;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnfoldHapticsPlayer$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ UnfoldHapticsPlayer f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UnfoldHapticsPlayer unfoldHapticsPlayer = this.f$0;
        VibrationEffect.Composition compositionAddPrimitive = VibrationEffect.startComposition().addPrimitive(7, 0.0f, 0);
        unfoldHapticsPlayer.getClass();
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(SystemProperties.get("persist.unfold.primitives_count", "18"));
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 18;
        for (int i = 0; i < iIntValue; i++) {
            Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(SystemProperties.get("persist.unfold.haptics_scale", "0.5"));
            compositionAddPrimitive.addPrimitive(8, floatOrNull != null ? floatOrNull.floatValue() : 0.5f, 0);
        }
        Float floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(SystemProperties.get("persist.unfold.haptics_scale_end_tick", "1.0"));
        return compositionAddPrimitive.addPrimitive(7, floatOrNull2 != null ? floatOrNull2.floatValue() : 1.0f).compose();
    }
}
