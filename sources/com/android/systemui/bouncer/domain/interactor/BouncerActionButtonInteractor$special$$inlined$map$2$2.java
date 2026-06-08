package com.android.systemui.bouncer.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerActionButtonInteractor$special$$inlined$map$2$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ BouncerActionButtonInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$2$2$1, reason: invalid class name */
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
            return BouncerActionButtonInteractor$special$$inlined$map$2$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor r0 = r6.this$0
            com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor r0 = r0.secureLockDeviceInteractor
            boolean r1 = r8 instanceof com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$2$2.AnonymousClass1
            if (r1 == 0) goto L17
            r1 = r8
            com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$2$2$1 r1 = (com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$2$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.label = r2
            goto L1c
        L17:
            com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$2$2$1 r1 = new com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$2$2$1
            r1.<init>(r8)
        L1c:
            java.lang.Object r8 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L3b
            if (r3 != r4) goto L33
            java.lang.Object r6 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r1.L$1
            com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$2$2$1 r6 = (com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$2$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto La6
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
            kotlin.Unit r7 = (kotlin.Unit) r7
            kotlinx.coroutines.flow.ReadonlyStateFlow r7 = r0.showConfirmBiometricAuthButton
            kotlinx.coroutines.flow.StateFlow r7 = r7.$$delegate_0
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r8 = 0
            if (r7 == 0) goto L6a
            com.android.systemui.bouncer.shared.model.SecureLockDeviceBouncerActionButtonModel$ConfirmStrongBiometricAuthButtonModel r7 = new com.android.systemui.bouncer.shared.model.SecureLockDeviceBouncerActionButtonModel$ConfirmStrongBiometricAuthButtonModel
            r0 = 2131951733(0x7f130075, float:1.9539889E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r5 = 2131952093(0x7f1301dd, float:1.954062E38)
            r7.<init>(r5, r3)
            r7.labelResourceId = r5
            r7.contentDescId = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            goto L92
        L6a:
            kotlinx.coroutines.flow.ReadonlyStateFlow r7 = r0.showTryAgainButton
            kotlinx.coroutines.flow.StateFlow r7 = r7.$$delegate_0
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L91
            com.android.systemui.bouncer.shared.model.SecureLockDeviceBouncerActionButtonModel$TryAgainButtonModel r7 = new com.android.systemui.bouncer.shared.model.SecureLockDeviceBouncerActionButtonModel$TryAgainButtonModel
            r0 = 2131951910(0x7f130126, float:1.9540248E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r5 = 2131952132(0x7f130204, float:1.9540698E38)
            r7.<init>(r5, r3)
            r7.labelResourceId = r5
            r7.contentDescId = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            goto L92
        L91:
            r7 = r8
        L92:
            r1.L$0 = r8
            r1.L$1 = r8
            r1.L$2 = r8
            r1.L$3 = r8
            r8 = 0
            r1.I$0 = r8
            r1.label = r4
            java.lang.Object r6 = r6.emit(r7, r1)
            if (r6 != r2) goto La6
            return r2
        La6:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$2$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
