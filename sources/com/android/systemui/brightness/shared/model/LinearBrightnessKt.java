package com.android.systemui.brightness.shared.model;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LinearBrightnessKt {
    public static final String formatBrightness(float f) {
        return String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
    }

    /* JADX INFO: renamed from: logDiffForTable-CVGC-8U, reason: not valid java name */
    public static final SafeFlow m946logDiffForTableCVGC8U(Flow flow, TableLogBuffer tableLogBuffer, String str) {
        LinearBrightnessKt$$ExternalSyntheticLambda0 linearBrightnessKt$$ExternalSyntheticLambda0 = new LinearBrightnessKt$$ExternalSyntheticLambda0();
        linearBrightnessKt$$ExternalSyntheticLambda0.f$0 = tableLogBuffer;
        linearBrightnessKt$$ExternalSyntheticLambda0.f$2 = str;
        VarHandle.storeStoreFence();
        return FlowKt.pairwiseBy(flow, (Function1) new LinearBrightnessKt$logDiffForTable$1(1, linearBrightnessKt$$ExternalSyntheticLambda0, Intrinsics.Kotlin.class, "suspendConversion0", "logDiffForTable_CVGC_8U$suspendConversion0(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), (Function3) new LinearBrightnessKt$logDiffForTable$2(tableLogBuffer, "linear", str, null));
    }
}
