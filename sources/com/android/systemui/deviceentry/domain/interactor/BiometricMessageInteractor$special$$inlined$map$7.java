package com.android.systemui.deviceentry.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricMessageInteractor$special$$inlined$map$7 implements Flow {
    public /* synthetic */ DeviceEntryFaceAuthInteractor $faceAuthInteractor$inlined;
    public /* synthetic */ FaceHelpMessageDeferralInteractor $faceHelpMessageDeferralInteractor$inlined;
    public /* synthetic */ BiometricMessageInteractor$special$$inlined$filter$1 $this_unsafeTransform$inlined;
    public /* synthetic */ BiometricMessageInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ DeviceEntryFaceAuthInteractor $faceAuthInteractor$inlined;
        public /* synthetic */ FaceHelpMessageDeferralInteractor $faceHelpMessageDeferralInteractor$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ BiometricMessageInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7$2$1, reason: invalid class name */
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
                boolean r0 = r8 instanceof com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7$2$1 r0 = (com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7$2$1 r0 = new com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7$2$1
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
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7$2$1 r6 = (com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto Lc0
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
                com.android.systemui.deviceentry.shared.model.ErrorFaceAuthenticationStatus r7 = (com.android.systemui.deviceentry.shared.model.ErrorFaceAuthenticationStatus) r7
                int r2 = r7.msgId
                java.lang.String r4 = r7.msg
                r5 = 3
                if (r2 != r5) goto L6b
                com.android.systemui.deviceentry.domain.interactor.FaceHelpMessageDeferralInteractor r6 = r6.$faceHelpMessageDeferralInteractor$inlined
                com.android.systemui.biometrics.FaceHelpMessageDeferral r6 = r6.faceHelpMessageDeferral
                java.lang.CharSequence r6 = r6.getDeferredMessage()
                if (r6 == 0) goto L60
                com.android.systemui.deviceentry.shared.model.FaceMessage r7 = new com.android.systemui.deviceentry.shared.model.FaceMessage
                java.lang.String r6 = r6.toString()
                r7.<init>(r6)
                goto Lab
            L60:
                com.android.systemui.deviceentry.shared.model.FaceTimeoutMessage r7 = new com.android.systemui.deviceentry.shared.model.FaceTimeoutMessage
                r7.<init>(r4)
                r7.faceTimeoutMessage = r4
                java.lang.invoke.VarHandle.storeStoreFence()
                goto Lab
            L6b:
                boolean r2 = r7.isLockoutError()
                if (r2 == 0) goto L7c
                com.android.systemui.deviceentry.shared.model.FaceLockoutMessage r7 = new com.android.systemui.deviceentry.shared.model.FaceLockoutMessage
                r7.<init>(r4)
                r7.msg = r4
                java.lang.invoke.VarHandle.storeStoreFence()
                goto Lab
            L7c:
                int r7 = r7.msgId
                if (r7 == r3) goto L83
                r2 = 2
                if (r7 != r2) goto La6
            L83:
                com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor r7 = r6.$faceAuthInteractor$inlined
                kotlinx.coroutines.flow.StateFlow r7 = r7.isCameraPrivacyInterfering()
                java.lang.Object r7 = r7.getValue()
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto La6
                com.android.systemui.deviceentry.shared.model.FaceMessage r7 = new com.android.systemui.deviceentry.shared.model.FaceMessage
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor r6 = r6.this$0
                android.content.res.Resources r6 = r6.resources
                r2 = 2131953141(0x7f1305f5, float:1.9542745E38)
                java.lang.String r6 = r6.getString(r2)
                r7.<init>(r6)
                goto Lab
            La6:
                com.android.systemui.deviceentry.shared.model.FaceMessage r7 = new com.android.systemui.deviceentry.shared.model.FaceMessage
                r7.<init>(r4)
            Lab:
                r6 = 0
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r6 = r8.emit(r7, r0)
                if (r6 != r1) goto Lc0
                return r1
            Lc0:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$1 = this.$this_unsafeTransform$inlined;
        FaceHelpMessageDeferralInteractor faceHelpMessageDeferralInteractor = this.$faceHelpMessageDeferralInteractor$inlined;
        DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor = this.$faceAuthInteractor$inlined;
        BiometricMessageInteractor biometricMessageInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$faceHelpMessageDeferralInteractor$inlined = faceHelpMessageDeferralInteractor;
        anonymousClass2.$faceAuthInteractor$inlined = deviceEntryFaceAuthInteractor;
        anonymousClass2.this$0 = biometricMessageInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = biometricMessageInteractor$special$$inlined$filter$1.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
