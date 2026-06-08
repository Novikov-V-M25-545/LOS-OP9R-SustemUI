package com.android.systemui.deviceentry.domain.interactor;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.statusbar.phone.DozeScrimController;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntrySourceInteractor$special$$inlined$combine$1 implements Flow {
    public /* synthetic */ Object $authController$inlined;
    public /* synthetic */ Flow[] $flows$inlined;
    public /* synthetic */ KeyguardUpdateMonitor $keyguardUpdateMonitor$inlined;
    public final /* synthetic */ int $r8$classId;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntrySourceInteractor$special$$inlined$combine$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flows;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    return new Object[this.$flows.length];
                default:
                    return new Object[this.$flows.length];
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntrySourceInteractor$special$$inlined$combine$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ AuthController $authController$inlined;
        final /* synthetic */ KeyguardUpdateMonitor $keyguardUpdateMonitor$inlined;
        int I$0;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, KeyguardUpdateMonitor keyguardUpdateMonitor, AuthController authController) {
            super(3, continuation);
            this.$keyguardUpdateMonitor$inlined = keyguardUpdateMonitor;
            this.$authController$inlined = authController;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3((Continuation) obj3, this.$keyguardUpdateMonitor$inlined, this.$authController$inlined);
            anonymousClass3.L$0 = (FlowCollector) obj;
            anonymousClass3.L$1 = (Object[]) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00b2 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = r14.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = r14.L$1
                java.lang.Object[] r1 = (java.lang.Object[]) r1
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r14.label
                r4 = 1
                if (r3 == 0) goto L1e
                if (r3 != r4) goto L16
                kotlin.ResultKt.throwOnFailure(r15)
                goto Lb3
            L16:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1e:
                kotlin.ResultKt.throwOnFailure(r15)
                r15 = 0
                r3 = r1[r15]
                r5 = r1[r4]
                r6 = 2
                r7 = r1[r6]
                r8 = 3
                r9 = r1[r8]
                r10 = 4
                r11 = r1[r10]
                r12 = 5
                r1 = r1[r12]
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                com.android.compose.animation.scene.SceneKey r11 = (com.android.compose.animation.scene.SceneKey) r11
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                com.android.keyguard.KeyguardUpdateMonitor r13 = r14.$keyguardUpdateMonitor$inlined
                boolean r7 = r13.isUnlockingWithBiometricAllowed(r7)
                if (r5 != 0) goto L69
                com.android.systemui.biometrics.AuthController r5 = r14.$authController$inlined
                com.android.systemui.biometrics.UdfpsController r5 = r5.mUdfpsController
                if (r5 != 0) goto L62
                r5 = r15
                goto L64
            L62:
                boolean r5 = r5.mOnFingerDown
            L64:
                if (r5 == 0) goto L67
                goto L69
            L67:
                r5 = r15
                goto L6a
            L69:
                r5 = r4
            L6a:
                com.android.keyguard.KeyguardUpdateMonitor r13 = r14.$keyguardUpdateMonitor$inlined
                boolean r13 = r13.mDeviceInteractive
                if (r13 != 0) goto L7c
                if (r7 != 0) goto L76
                if (r5 == 0) goto La0
            L74:
                r15 = r8
                goto La0
            L76:
                if (r5 == 0) goto L7a
                r15 = r6
                goto La0
            L7a:
                r15 = r10
                goto La0
            L7c:
                if (r7 == 0) goto L8a
                com.android.compose.animation.scene.SceneKey r6 = com.android.systemui.scene.shared.model.Scenes.Dream
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r6)
                if (r6 == 0) goto L8a
                if (r5 == 0) goto L7a
                r15 = 6
                goto La0
            L8a:
                if (r7 == 0) goto L90
                if (r9 == 0) goto L90
            L8e:
                r15 = r12
                goto La0
            L90:
                if (r1 != 0) goto L94
                if (r3 == 0) goto L98
            L94:
                if (r7 == 0) goto L98
                r15 = 7
                goto La0
            L98:
                if (r7 == 0) goto L9d
                if (r5 == 0) goto L9d
                goto L8e
            L9d:
                if (r5 == 0) goto La0
                goto L74
            La0:
                java.lang.Integer r1 = new java.lang.Integer
                r1.<init>(r15)
                r15 = 0
                r14.L$0 = r15
                r14.L$1 = r15
                r14.label = r4
                java.lang.Object r14 = r0.emit(r1, r14)
                if (r14 != r2) goto Lb3
                return r2
            Lb3:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceEntrySourceInteractor$special$$inlined$combine$1.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ DeviceEntrySourceInteractor$special$$inlined$combine$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Flow[] flowArr = this.$flows$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
                anonymousClass2.$flows = flowArr;
                VarHandle.storeStoreFence();
                Object objCombineInternal = CombineKt.combineInternal(continuation, anonymousClass2, new AnonymousClass3(null, this.$keyguardUpdateMonitor$inlined, (AuthController) this.$authController$inlined), flowCollector, flowArr);
                return objCombineInternal == CoroutineSingletons.COROUTINE_SUSPENDED ? objCombineInternal : unit;
            default:
                Flow[] flowArr2 = this.$flows$inlined;
                AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
                anonymousClass22.$flows = flowArr2;
                VarHandle.storeStoreFence();
                Object objCombineInternal2 = CombineKt.combineInternal(continuation, anonymousClass22, new DeviceEntrySourceInteractor$special$$inlined$combine$2$3(null, this.$keyguardUpdateMonitor$inlined, (DozeScrimController) this.$authController$inlined), flowCollector, flowArr2);
                return objCombineInternal2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCombineInternal2 : unit;
        }
    }
}
