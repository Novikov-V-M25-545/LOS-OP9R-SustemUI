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
public final class BiometricMessageInteractor$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1$2$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1$2$1 r5 = (com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L7a
            L2f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L37:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
                kotlin.Pair r6 = (kotlin.Pair) r6
                java.lang.Object r6 = r6.component1()
                com.android.systemui.keyguard.shared.model.ErrorFingerprintAuthenticationStatus r6 = (com.android.systemui.keyguard.shared.model.ErrorFingerprintAuthenticationStatus) r6
                int r7 = r6.msgId
                r2 = 7
                r4 = 0
                if (r7 == r2) goto L51
                r2 = 9
                if (r7 != r2) goto L4f
                goto L51
            L4f:
                r7 = r4
                goto L52
            L51:
                r7 = r3
            L52:
                java.lang.String r6 = r6.msg
                if (r7 == 0) goto L61
                com.android.systemui.deviceentry.shared.model.FingerprintLockoutMessage r7 = new com.android.systemui.deviceentry.shared.model.FingerprintLockoutMessage
                r7.<init>(r6)
                r7.fingerprintLockoutMessage = r6
                java.lang.invoke.VarHandle.storeStoreFence()
                goto L66
            L61:
                com.android.systemui.deviceentry.shared.model.FingerprintMessage r7 = new com.android.systemui.deviceentry.shared.model.FingerprintMessage
                r7.<init>(r6)
            L66:
                r6 = 0
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r0.I$0 = r4
                r0.label = r3
                java.lang.Object r5 = r5.emit(r7, r0)
                if (r5 != r1) goto L7a
                return r1
            L7a:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ BiometricMessageInteractor$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$1 = (BiometricMessageInteractor$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = biometricMessageInteractor$special$$inlined$filter$1.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                BiometricMessageInteractor$special$$inlined$map$3 biometricMessageInteractor$special$$inlined$map$3 = (BiometricMessageInteractor$special$$inlined$map$3) this.$this_unsafeTransform$inlined;
                BiometricMessageInteractor$filterConditionForFaceHelpMessages$lambda$17$$inlined$map$1$2 biometricMessageInteractor$filterConditionForFaceHelpMessages$lambda$17$$inlined$map$1$2 = new BiometricMessageInteractor$filterConditionForFaceHelpMessages$lambda$17$$inlined$map$1$2();
                biometricMessageInteractor$filterConditionForFaceHelpMessages$lambda$17$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = biometricMessageInteractor$special$$inlined$map$3.collect(biometricMessageInteractor$filterConditionForFaceHelpMessages$lambda$17$$inlined$map$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            case 2:
                BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$12 = (BiometricMessageInteractor$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                BiometricMessageInteractor$special$$inlined$filter$4$2 biometricMessageInteractor$special$$inlined$filter$4$2 = new BiometricMessageInteractor$special$$inlined$filter$4$2();
                biometricMessageInteractor$special$$inlined$filter$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = biometricMessageInteractor$special$$inlined$filter$12.collect(biometricMessageInteractor$special$$inlined$filter$4$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
            case 3:
                BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$13 = (BiometricMessageInteractor$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                BiometricMessageInteractor$special$$inlined$map$2$2 biometricMessageInteractor$special$$inlined$map$2$2 = new BiometricMessageInteractor$special$$inlined$map$2$2();
                biometricMessageInteractor$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = biometricMessageInteractor$special$$inlined$filter$13.collect(biometricMessageInteractor$special$$inlined$map$2$2, continuation);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : unit;
            default:
                BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$14 = (BiometricMessageInteractor$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                BiometricMessageInteractor$special$$inlined$map$5$2 biometricMessageInteractor$special$$inlined$map$5$2 = new BiometricMessageInteractor$special$$inlined$map$5$2();
                biometricMessageInteractor$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect5 = biometricMessageInteractor$special$$inlined$filter$14.collect(biometricMessageInteractor$special$$inlined$map$5$2, continuation);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : unit;
        }
    }
}
