package com.android.systemui.inputdevice.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PointerDeviceRepositoryImpl$special$$inlined$map$1 implements Flow {
    public /* synthetic */ ReadonlySharedFlow $this_unsafeTransform$inlined;
    public /* synthetic */ PointerDeviceRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ PointerDeviceRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:34:0x00a5 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl$special$$inlined$map$1$2$1 r0 = (com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl$special$$inlined$map$1$2$1 r0 = new com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl$special$$inlined$map$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl$special$$inlined$map$1$2$1 r6 = (com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto La6
            L30:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                kotlin.Pair r7 = (kotlin.Pair) r7
                java.lang.Object r7 = r7.component1()
                java.util.Collection r7 = (java.util.Collection) r7
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                boolean r2 = r7 instanceof java.util.Collection
                r4 = 0
                if (r2 == 0) goto L57
                r2 = r7
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r2 = r2.isEmpty()
                if (r2 == 0) goto L57
            L55:
                r6 = r4
                goto L8e
            L57:
                java.util.Iterator r7 = r7.iterator()
            L5b:
                boolean r2 = r7.hasNext()
                if (r2 == 0) goto L55
                java.lang.Object r2 = r7.next()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl r5 = r6.this$0
                android.hardware.input.InputManager r5 = r5.inputManager
                android.view.InputDevice r2 = r5.getInputDevice(r2)
                if (r2 != 0) goto L76
                goto L5b
            L76:
                boolean r5 = r2.isEnabled()
                if (r5 == 0) goto L5b
                r5 = 8194(0x2002, float:1.1482E-41)
                boolean r5 = r2.supportsSource(r5)
                if (r5 != 0) goto L8d
                r5 = 1048584(0x100008, float:1.469379E-39)
                boolean r2 = r2.supportsSource(r5)
                if (r2 == 0) goto L5b
            L8d:
                r6 = r3
            L8e:
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                r7 = 0
                r0.L$0 = r7
                r0.L$1 = r7
                r0.L$2 = r7
                r0.L$3 = r7
                r0.I$0 = r4
                r0.label = r3
                java.lang.Object r6 = r8.emit(r6, r0)
                if (r6 != r1) goto La6
                return r1
            La6:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        ReadonlySharedFlow readonlySharedFlow = this.$this_unsafeTransform$inlined;
        PointerDeviceRepositoryImpl pointerDeviceRepositoryImpl = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = pointerDeviceRepositoryImpl;
        VarHandle.storeStoreFence();
        Object objCollect = readonlySharedFlow.$$delegate_0.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
