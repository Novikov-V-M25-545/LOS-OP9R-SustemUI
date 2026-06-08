package com.android.systemui.util.kotlin;

import android.util.IndentingPrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SimpleFlowDumper implements FlowDumper {
    public final ConcurrentHashMap stateFlowMap = new ConcurrentHashMap();
    public final ConcurrentHashMap sharedFlowMap = new ConcurrentHashMap();
    public final ConcurrentHashMap flowCollectionMap = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.SimpleFlowDumper$dumpWhileCollecting$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $dumpName;
        final /* synthetic */ Flow $this_dumpWhileCollecting;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SimpleFlowDumper this$0;

        /* JADX INFO: renamed from: com.android.systemui.util.kotlin.SimpleFlowDumper$dumpWhileCollecting$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C04931 implements FlowCollector {
            public /* synthetic */ FlowCollector $$this$flow;
            public /* synthetic */ Pair $mapKey;
            public /* synthetic */ SimpleFlowDumper this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                SimpleFlowDumper simpleFlowDumper = this.this$0;
                simpleFlowDumper.flowCollectionMap.put(this.$mapKey, obj == null ? "null" : obj);
                simpleFlowDumper.onMapKeysChanged(true);
                Object objEmit = this.$$this$flow.emit(obj, continuation);
                return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, SimpleFlowDumper simpleFlowDumper, Flow flow, Continuation continuation) {
            super(2, continuation);
            this.$dumpName = str;
            this.this$0 = simpleFlowDumper;
            this.$this_dumpWhileCollecting = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$dumpName, this.this$0, this.$this_dumpWhileCollecting, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Pair pair;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pair = (Pair) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.flowCollectionMap.remove(pair);
                    this.this$0.onMapKeysChanged(false);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    this.this$0.flowCollectionMap.remove(pair);
                    this.this$0.onMapKeysChanged(false);
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$dumpName;
            this.this$0.getClass();
            Pair pair2 = new Pair(str, Integer.toHexString(System.identityHashCode(flowCollector)));
            try {
                Flow flow = this.$this_dumpWhileCollecting;
                SimpleFlowDumper simpleFlowDumper = this.this$0;
                C04931 c04931 = new C04931();
                c04931.this$0 = simpleFlowDumper;
                c04931.$mapKey = pair2;
                c04931.$$this$flow = flowCollector;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = pair2;
                this.label = 1;
                if (flow.collect(c04931, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                pair = pair2;
                this.this$0.flowCollectionMap.remove(pair);
                this.this$0.onMapKeysChanged(false);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                pair = pair2;
                this.this$0.flowCollectionMap.remove(pair);
                this.this$0.onMapKeysChanged(false);
                throw th;
            }
        }
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public final void dumpFlows(IndentingPrintWriter indentingPrintWriter) {
        Set<Map.Entry> setEntrySet = new TreeMap(this.stateFlowMap).entrySet();
        indentingPrintWriter.append("StateFlow (value)").append((CharSequence) ": ").println(setEntrySet.size());
        indentingPrintWriter.increaseIndent();
        try {
            for (Map.Entry entry : setEntrySet) {
                indentingPrintWriter.append((String) entry.getKey()).append('=').println(((StateFlow) entry.getValue()).getValue());
            }
            indentingPrintWriter.decreaseIndent();
            Set<Map.Entry> setEntrySet2 = new TreeMap(this.sharedFlowMap).entrySet();
            indentingPrintWriter.append("SharedFlow (replayCache)").append((CharSequence) ": ").println(setEntrySet2.size());
            indentingPrintWriter.increaseIndent();
            try {
                for (Map.Entry entry2 : setEntrySet2) {
                    indentingPrintWriter.append((String) entry2.getKey()).append('=').println(((SharedFlow) entry2.getValue()).getReplayCache());
                }
                indentingPrintWriter.decreaseIndent();
                SimpleFlowDumper$dumpFlows$$inlined$compareBy$1 simpleFlowDumper$dumpFlows$$inlined$compareBy$1 = new SimpleFlowDumper$dumpFlows$$inlined$compareBy$1();
                SimpleFlowDumper$dumpFlows$$inlined$thenBy$1 simpleFlowDumper$dumpFlows$$inlined$thenBy$1 = new SimpleFlowDumper$dumpFlows$$inlined$thenBy$1();
                simpleFlowDumper$dumpFlows$$inlined$thenBy$1.$this_thenBy = simpleFlowDumper$dumpFlows$$inlined$compareBy$1;
                VarHandle.storeStoreFence();
                ConcurrentHashMap concurrentHashMap = this.flowCollectionMap;
                TreeMap treeMap = new TreeMap(simpleFlowDumper$dumpFlows$$inlined$thenBy$1);
                treeMap.putAll(concurrentHashMap);
                Set<Map.Entry> setEntrySet3 = treeMap.entrySet();
                indentingPrintWriter.append("Flow (latest)").append((CharSequence) ": ").println(setEntrySet3.size());
                indentingPrintWriter.increaseIndent();
                try {
                    for (Map.Entry entry3 : setEntrySet3) {
                        Pair pair = (Pair) entry3.getKey();
                        indentingPrintWriter.append((CharSequence) pair.getFirst()).append('=').println(entry3.getValue());
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final StateFlow dumpValue(String str, StateFlow stateFlow) {
        this.stateFlowMap.put(str, stateFlow);
        onMapKeysChanged(true);
        return stateFlow;
    }

    public final Flow dumpWhileCollecting(Flow flow, String str) {
        return kotlinx.coroutines.flow.FlowKt.flow(new AnonymousClass1(str, this, flow, null));
    }

    public void onMapKeysChanged(boolean z) {
    }
}
