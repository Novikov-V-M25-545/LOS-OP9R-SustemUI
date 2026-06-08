package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $calculateSpace$inlined;
    final /* synthetic */ Flow[] $flows;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ Flow[] $flows;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new Object[this.$flows.length];
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ Function2 $calculateSpace$inlined;
        float F$0;
        int I$0;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        boolean Z$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Continuation continuation, Function2 function2) {
            super(3, continuation);
            this.$calculateSpace$inlined = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2((Continuation) obj3, this.$calculateSpace$inlined);
            anonymousClass2.L$0 = (FlowCollector) obj;
            anonymousClass2.L$1 = (Object[]) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x008c, code lost:
        
            if (r0.emit(r4, r12) == r2) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x00b3, code lost:
        
            if (r0.emit(r5, r12) == r2) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x00b5, code lost:
        
            return r2;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = r12.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = r12.L$1
                java.lang.Object[] r1 = (java.lang.Object[]) r1
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r12.label
                r4 = 2
                r5 = 1
                if (r3 == 0) goto L2e
                if (r3 == r5) goto L1d
                if (r3 != r4) goto L15
                goto L1d
            L15:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1d:
                java.lang.Object r0 = r12.L$4
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r0 = r12.L$3
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                java.lang.Object r12 = r12.L$2
                kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
                kotlin.ResultKt.throwOnFailure(r13)
                goto Lb6
            L2e:
                kotlin.ResultKt.throwOnFailure(r13)
                r13 = 0
                r3 = r1[r13]
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                r6 = r1[r5]
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                r7 = r1[r4]
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                r8 = 3
                r8 = r1[r8]
                java.lang.Float r8 = (java.lang.Float) r8
                float r8 = r8.floatValue()
                r9 = 4
                r1 = r1[r9]
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r7 != 0) goto Lb6
                r9 = 0
                if (r3 == 0) goto L8f
                kotlin.jvm.functions.Function2 r4 = r12.$calculateSpace$inlined
                java.lang.Float r10 = new java.lang.Float
                r10.<init>(r8)
                java.lang.Boolean r11 = java.lang.Boolean.valueOf(r1)
                java.lang.Object r4 = r4.invoke(r10, r11)
                r12.L$0 = r9
                r12.L$1 = r9
                r12.L$2 = r9
                r12.L$3 = r9
                r12.L$4 = r9
                r12.I$0 = r13
                r12.Z$0 = r6
                r12.Z$1 = r3
                r12.Z$2 = r7
                r12.F$0 = r8
                r12.Z$3 = r1
                r12.label = r5
                java.lang.Object r12 = r0.emit(r4, r12)
                if (r12 != r2) goto Lb6
                goto Lb5
            L8f:
                if (r6 == 0) goto Lb6
                java.lang.Integer r5 = new java.lang.Integer
                r10 = -1
                r5.<init>(r10)
                r12.L$0 = r9
                r12.L$1 = r9
                r12.L$2 = r9
                r12.L$3 = r9
                r12.L$4 = r9
                r12.I$0 = r13
                r12.Z$0 = r6
                r12.Z$1 = r3
                r12.Z$2 = r7
                r12.F$0 = r8
                r12.Z$3 = r1
                r12.label = r4
                java.lang.Object r12 = r0.emit(r5, r12)
                if (r12 != r2) goto Lb6
            Lb5:
                return r2
            Lb6:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1(Flow[] flowArr, Continuation continuation, Function2 function2) {
        super(2, continuation);
        this.$flows = flowArr;
        this.$calculateSpace$inlined = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1 sharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1 = new SharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1(this.$flows, continuation, this.$calculateSpace$inlined);
        sharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1.L$0 = obj;
        return sharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow[] flowArr = this.$flows;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$flows = flowArr;
            VarHandle.storeStoreFence();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null, this.$calculateSpace$inlined);
            this.L$0 = null;
            this.label = 1;
            if (CombineKt.combineInternal(this, anonymousClass1, anonymousClass2, flowCollector, flowArr) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
