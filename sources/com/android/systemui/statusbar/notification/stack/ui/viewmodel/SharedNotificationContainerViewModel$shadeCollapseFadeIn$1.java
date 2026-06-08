package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SharedNotificationContainerViewModel$shadeCollapseFadeIn$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SharedNotificationContainerViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$shadeCollapseFadeIn$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(!z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$shadeCollapseFadeIn$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$shadeCollapseFadeIn$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Object objEmit;
            return (((Boolean) obj).booleanValue() && (objEmit = this.$$this$flow.emit(Boolean.TRUE, continuation)) == CoroutineSingletons.COROUTINE_SUSPENDED) ? objEmit : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedNotificationContainerViewModel$shadeCollapseFadeIn$1(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = sharedNotificationContainerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SharedNotificationContainerViewModel$shadeCollapseFadeIn$1 sharedNotificationContainerViewModel$shadeCollapseFadeIn$1 = new SharedNotificationContainerViewModel$shadeCollapseFadeIn$1(this.this$0, continuation);
        sharedNotificationContainerViewModel$shadeCollapseFadeIn$1.L$0 = obj;
        return sharedNotificationContainerViewModel$shadeCollapseFadeIn$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SharedNotificationContainerViewModel$shadeCollapseFadeIn$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00bb -> B:15:0x002f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r13.label
            r3 = 4
            r4 = 3
            r5 = 0
            r6 = 1
            r7 = 2
            if (r2 == 0) goto L2c
            if (r2 == r6) goto L28
            if (r2 == r7) goto L24
            if (r2 == r4) goto L20
            if (r2 != r3) goto L18
            goto L2c
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L20:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L6e
        L24:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L5a
        L28:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4d
        L2c:
            kotlin.ResultKt.throwOnFailure(r14)
        L2f:
            kotlin.coroutines.CoroutineContext r14 = r13.getContext()
            boolean r14 = kotlinx.coroutines.JobKt.isActive(r14)
            if (r14 == 0) goto Lbe
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel r14 = r13.this$0
            kotlinx.coroutines.flow.SafeFlow r14 = r14.isShadeLocked
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$shadeCollapseFadeIn$1$1 r2 = new com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$shadeCollapseFadeIn$1$1
            r2.<init>(r7, r5)
            r13.L$0 = r0
            r13.label = r6
            java.lang.Object r14 = kotlinx.coroutines.flow.FlowKt.first(r14, r2, r13)
            if (r14 != r1) goto L4d
            goto Lbd
        L4d:
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            r13.L$0 = r0
            r13.label = r7
            java.lang.Object r14 = r0.emit(r14, r13)
            if (r14 != r1) goto L5a
            goto Lbd
        L5a:
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel r14 = r13.this$0
            kotlinx.coroutines.flow.SafeFlow r14 = r14.isShadeLocked
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$shadeCollapseFadeIn$1$2 r2 = new com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$shadeCollapseFadeIn$1$2
            r2.<init>(r7, r5)
            r13.L$0 = r0
            r13.label = r4
            java.lang.Object r14 = kotlinx.coroutines.flow.FlowKt.first(r14, r2, r13)
            if (r14 != r1) goto L6e
            goto Lbd
        L6e:
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel r14 = r13.this$0
            r14.getClass()
            kotlin.jvm.internal.Ref$BooleanRef r2 = new kotlin.jvm.internal.Ref$BooleanRef
            r2.<init>()
            r2.element = r6
            kotlinx.coroutines.flow.ReadonlyStateFlow r8 = r14.isOnLockscreenWithoutShade
            com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor r14 = r14.keyguardTransitionInteractor
            com.android.systemui.keyguard.shared.model.Edge$Companion r9 = com.android.systemui.keyguard.shared.model.Edge.Companion
            com.android.systemui.keyguard.shared.model.KeyguardState r9 = com.android.systemui.keyguard.shared.model.KeyguardState.LOCKSCREEN
            com.android.systemui.keyguard.shared.model.KeyguardState r10 = com.android.systemui.keyguard.shared.model.KeyguardState.AOD
            com.android.systemui.keyguard.shared.model.Edge$StateToState r11 = new com.android.systemui.keyguard.shared.model.Edge$StateToState
            r11.<init>(r9, r10)
            java.lang.String r10 = com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor.TAG
            kotlinx.coroutines.flow.Flow r10 = r14.isInTransition(r11, r5)
            com.android.systemui.keyguard.shared.model.KeyguardState r11 = com.android.systemui.keyguard.shared.model.KeyguardState.DREAMING
            com.android.systemui.keyguard.shared.model.Edge$StateToState r12 = new com.android.systemui.keyguard.shared.model.Edge$StateToState
            r12.<init>(r9, r11)
            kotlinx.coroutines.flow.Flow r14 = r14.isInTransition(r12, r5)
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$awaitCollapse$3 r9 = com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$awaitCollapse$3.INSTANCE
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 r14 = kotlinx.coroutines.flow.FlowKt.combine(r8, r10, r14, r9)
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$awaitCollapse$4 r8 = new com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$awaitCollapse$4
            r8.<init>(r2, r5)
            kotlinx.coroutines.flow.SafeFlow r14 = kotlinx.coroutines.flow.FlowKt.transformWhile(r14, r8)
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$shadeCollapseFadeIn$1$3 r2 = new com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$shadeCollapseFadeIn$1$3
            r2.<init>()
            r2.$$this$flow = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.L$0 = r0
            r13.label = r3
            java.lang.Object r14 = r14.collect(r2, r13)
            if (r14 != r1) goto L2f
        Lbd:
            return r1
        Lbe:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$shadeCollapseFadeIn$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
