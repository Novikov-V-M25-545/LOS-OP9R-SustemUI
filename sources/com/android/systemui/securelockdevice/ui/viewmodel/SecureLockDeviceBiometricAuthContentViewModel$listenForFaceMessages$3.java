package com.android.systemui.securelockdevice.ui.viewmodel;

import com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1;
import com.android.systemui.deviceentry.shared.model.FaceMessage;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$3 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;
        final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
            super(2, continuation);
            this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FaceMessage) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
        
            if (com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel.showTemporaryError$default(r1, r5, null, r4, 4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.throwOnFailure(r5)
                goto L43
            L10:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L18:
                java.lang.Object r1 = r4.L$0
                com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel r1 = (com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel) r1
                kotlin.ResultKt.throwOnFailure(r5)
                goto L30
            L20:
                kotlin.ResultKt.throwOnFailure(r5)
                com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel r1 = r4.this$0
                r4.L$0 = r1
                r4.label = r3
                java.lang.Object r5 = com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel.access$hasFingerprint(r1, r4)
                if (r5 != r0) goto L30
                goto L42
            L30:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                r3 = 0
                r4.L$0 = r3
                r4.label = r2
                r2 = 4
                java.lang.Object r4 = com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel.showTemporaryError$default(r1, r5, r3, r4, r2)
                if (r4 != r0) goto L43
            L42:
                return r0
            L43:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$3(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
            BiometricMessageInteractor$special$$inlined$map$1 biometricMessageInteractor$special$$inlined$map$1 = secureLockDeviceBiometricAuthContentViewModel.faceHelpMessage;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(secureLockDeviceBiometricAuthContentViewModel, null);
            this.label = 1;
            if (FlowKt.collectLatest(biometricMessageInteractor$special$$inlined$map$1, anonymousClass1, this) == coroutineSingletons) {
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
