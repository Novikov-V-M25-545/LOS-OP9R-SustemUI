package com.android.systemui.util.kotlin;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.CancellableFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Utils {
    public static final Companion Companion = new Companion();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static Utils$Companion$sampleFilter$$inlined$map$1 sampleFilter(Flow flow, Flow flow2, Function1 function1) {
            SafeFlow safeFlowSample = FlowKt.sample(flow, flow2, Utils$Companion$sampleFilter$3.INSTANCE);
            Utils$Companion$sampleFilter$$inlined$filter$1 utils$Companion$sampleFilter$$inlined$filter$1 = new Utils$Companion$sampleFilter$$inlined$filter$1();
            utils$Companion$sampleFilter$$inlined$filter$1.$this_unsafeTransform$inlined = safeFlowSample;
            utils$Companion$sampleFilter$$inlined$filter$1.$predicate$inlined$1 = function1;
            VarHandle.storeStoreFence();
            Utils$Companion$sampleFilter$$inlined$map$1 utils$Companion$sampleFilter$$inlined$map$1 = new Utils$Companion$sampleFilter$$inlined$map$1();
            utils$Companion$sampleFilter$$inlined$map$1.$this_unsafeTransform$inlined = utils$Companion$sampleFilter$$inlined$filter$1;
            VarHandle.storeStoreFence();
            return utils$Companion$sampleFilter$$inlined$map$1;
        }

        public final SafeFlow sample(ReadonlyStateFlow readonlyStateFlow, FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1, StateFlow stateFlow) {
            return FlowKt.sample(readonlyStateFlow, kotlinx.coroutines.flow.FlowKt.flowCombine(flowKt__ZipKt$combine$$inlined$unsafeFlow$1, stateFlow, Utils$Companion$sample$3.INSTANCE), new Utils$Companion$sample$4(3, this, Companion.class, "toTriple", "toTriple(Ljava/lang/Object;Lkotlin/Pair;)Lkotlin/Triple;", 4));
        }

        public final SafeFlow sample(Flow flow, CancellableFlow cancellableFlow, Flow flow2, Flow flow3, ReadonlyStateFlow readonlyStateFlow) {
            return FlowKt.sample(flow, kotlinx.coroutines.flow.FlowKt.combine(cancellableFlow, flow2, flow3, readonlyStateFlow, Utils$Companion$sample$11.INSTANCE), new Utils$Companion$sample$12(3, this, Companion.class, "toQuint", "toQuint(Ljava/lang/Object;Lcom/android/systemui/util/kotlin/Quad;)Lcom/android/systemui/util/kotlin/Quint;", 4));
        }
    }
}
