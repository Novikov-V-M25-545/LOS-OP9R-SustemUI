package com.android.systemui.brightness.shared.model;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class GammaBrightnessKt {
    /* JADX INFO: renamed from: logDiffForTable-GAU2kQA, reason: not valid java name */
    public static final SafeFlow m943logDiffForTableGAU2kQA(FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1, TableLogBuffer tableLogBuffer) {
        GammaBrightnessKt$$ExternalSyntheticLambda0 gammaBrightnessKt$$ExternalSyntheticLambda0 = new GammaBrightnessKt$$ExternalSyntheticLambda0();
        gammaBrightnessKt$$ExternalSyntheticLambda0.f$0 = tableLogBuffer;
        VarHandle.storeStoreFence();
        return FlowKt.pairwiseBy((Flow) flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1, (Function1) new GammaBrightnessKt$logDiffForTable$1(1, gammaBrightnessKt$$ExternalSyntheticLambda0, Intrinsics.Kotlin.class, "suspendConversion0", "logDiffForTable_GAU2kQA$suspendConversion0(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), (Function3) new GammaBrightnessKt$logDiffForTable$2(tableLogBuffer, "gamma", "brightness", null));
    }
}
