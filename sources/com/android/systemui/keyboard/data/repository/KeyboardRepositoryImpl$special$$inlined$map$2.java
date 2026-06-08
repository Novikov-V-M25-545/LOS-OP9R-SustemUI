package com.android.systemui.keyboard.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardRepositoryImpl$special$$inlined$map$2 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ KeyboardRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ KeyboardRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$2$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$2$2$1 r0 = (com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$2$2$1 r0 = new com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$2$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$2$2$1 r7 = (com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L7b
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                java.util.Collection r8 = (java.util.Collection) r8
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.Iterator r8 = r8.iterator()
            L49:
                boolean r4 = r8.hasNext()
                if (r4 == 0) goto L66
                java.lang.Object r4 = r8.next()
                r5 = r4
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl r6 = r7.this$0
                boolean r5 = com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl.access$isPhysicalFullKeyboard(r6, r5)
                if (r5 == 0) goto L49
                r2.add(r4)
                goto L49
            L66:
                r7 = 0
                r0.L$0 = r7
                r0.L$1 = r7
                r0.L$2 = r7
                r0.L$3 = r7
                r7 = 0
                r0.I$0 = r7
                r0.label = r3
                java.lang.Object r7 = r9.emit(r2, r0)
                if (r7 != r1) goto L7b
                return r1
            L7b:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ KeyboardRepositoryImpl$special$$inlined$map$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                KeyboardRepositoryImpl$special$$inlined$map$1 keyboardRepositoryImpl$special$$inlined$map$1 = (KeyboardRepositoryImpl$special$$inlined$map$1) this.$this_unsafeTransform$inlined;
                KeyboardRepositoryImpl keyboardRepositoryImpl = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = keyboardRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = keyboardRepositoryImpl$special$$inlined$map$1.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                ReadonlySharedFlow readonlySharedFlow = (ReadonlySharedFlow) this.$this_unsafeTransform$inlined;
                KeyboardRepositoryImpl keyboardRepositoryImpl2 = this.this$0;
                KeyboardRepositoryImpl$special$$inlined$map$4$2 keyboardRepositoryImpl$special$$inlined$map$4$2 = new KeyboardRepositoryImpl$special$$inlined$map$4$2();
                keyboardRepositoryImpl$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                keyboardRepositoryImpl$special$$inlined$map$4$2.this$0 = keyboardRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objCollect2 = readonlySharedFlow.$$delegate_0.collect(keyboardRepositoryImpl$special$$inlined$map$4$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            default:
                FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 = (FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                KeyboardRepositoryImpl keyboardRepositoryImpl3 = this.this$0;
                KeyboardRepositoryImpl$special$$inlined$mapNotNull$1$2 keyboardRepositoryImpl$special$$inlined$mapNotNull$1$2 = new KeyboardRepositoryImpl$special$$inlined$mapNotNull$1$2();
                keyboardRepositoryImpl$special$$inlined$mapNotNull$1$2.$this_unsafeFlow = flowCollector;
                keyboardRepositoryImpl$special$$inlined$mapNotNull$1$2.this$0 = keyboardRepositoryImpl3;
                VarHandle.storeStoreFence();
                Object objCollect3 = flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1.collect(keyboardRepositoryImpl$special$$inlined$mapNotNull$1$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
        }
    }
}
