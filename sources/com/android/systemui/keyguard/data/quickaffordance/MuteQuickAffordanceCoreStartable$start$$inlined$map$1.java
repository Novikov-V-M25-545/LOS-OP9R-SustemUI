package com.android.systemui.keyguard.data.quickaffordance;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuteQuickAffordanceCoreStartable$start$$inlined$map$1 implements Flow {
    public /* synthetic */ ReadonlyStateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ MuteQuickAffordanceCoreStartable this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ MuteQuickAffordanceCoreStartable this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable r0 = r8.this$0
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$observer$1 r1 = r0.observer
                com.android.systemui.util.RingerModeTrackerImpl r0 = r0.ringerModeTracker
                boolean r2 = r10 instanceof com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r2 == 0) goto L19
                r2 = r10
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1$2$1 r2 = (com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L19
                int r3 = r3 - r4
                r2.label = r3
                goto L1e
            L19:
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1$2$1 r2 = new com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1$2$1
                r2.<init>(r10)
            L1e:
                java.lang.Object r10 = r2.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r4 = r2.label
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                r6 = 1
                if (r4 == 0) goto L3f
                if (r4 != r6) goto L37
                java.lang.Object r8 = r2.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r2.L$1
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1$2$1 r8 = (com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                return r5
            L37:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3f:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r8 = r8.$this_unsafeFlow
                java.util.Map r9 = (java.util.Map) r9
                java.util.Collection r9 = r9.values()
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                boolean r10 = r9 instanceof java.util.Collection
                if (r10 == 0) goto L5a
                r10 = r9
                java.util.Collection r10 = (java.util.Collection) r10
                boolean r10 = r10.isEmpty()
                if (r10 == 0) goto L5a
                goto L95
            L5a:
                java.util.Iterator r9 = r9.iterator()
            L5e:
                boolean r10 = r9.hasNext()
                if (r10 == 0) goto L95
                java.lang.Object r10 = r9.next()
                java.util.List r10 = (java.util.List) r10
                if (r10 == 0) goto L73
                boolean r4 = r10.isEmpty()
                if (r4 == 0) goto L73
                goto L5e
            L73:
                java.util.Iterator r10 = r10.iterator()
            L77:
                boolean r4 = r10.hasNext()
                if (r4 == 0) goto L5e
                java.lang.Object r4 = r10.next()
                com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig r4 = (com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig) r4
                java.lang.String r4 = r4.getKey()
                java.lang.String r7 = "mute"
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r7)
                if (r4 == 0) goto L77
                com.android.systemui.util.RingerModeLiveData r9 = r0.ringerModeInternal
                r9.observeForever(r1)
                goto L9a
            L95:
                com.android.systemui.util.RingerModeLiveData r9 = r0.ringerModeInternal
                r9.removeObserver(r1)
            L9a:
                r9 = 0
                r2.L$0 = r9
                r2.L$1 = r9
                r2.L$2 = r9
                r2.L$3 = r9
                r9 = 0
                r2.I$0 = r9
                r2.label = r6
                java.lang.Object r8 = r8.emit(r5, r2)
                if (r8 != r3) goto Laf
                return r3
            Laf:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        ReadonlyStateFlow readonlyStateFlow = this.$this_unsafeTransform$inlined;
        MuteQuickAffordanceCoreStartable muteQuickAffordanceCoreStartable = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = muteQuickAffordanceCoreStartable;
        VarHandle.storeStoreFence();
        Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
