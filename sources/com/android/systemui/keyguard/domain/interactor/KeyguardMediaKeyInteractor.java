package com.android.systemui.keyguard.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.telephony.domain.interactor.TelephonyInteractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardMediaKeyInteractor extends ExclusiveActivatable {
    public final TelephonyInteractor telephonyInteractor;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            KeyguardMediaKeyInteractor.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            ((Boolean) obj).getClass();
            return Unit.INSTANCE;
        }
    }

    public KeyguardMediaKeyInteractor(TelephonyInteractor telephonyInteractor, AudioRepository audioRepository) {
        this.telephonyInteractor = telephonyInteractor;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor$onActivated$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor$onActivated$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L45
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.telephony.domain.interactor.TelephonyInteractor r4 = r4.telephonyInteractor
            kotlinx.coroutines.flow.ReadonlyStateFlow r4 = r4.isInCall
            r0.label = r3
            kotlinx.coroutines.flow.StateFlow r4 = r4.$$delegate_0
            com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor$onActivated$2 r5 = com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor.AnonymousClass2.INSTANCE
            java.lang.Object r4 = r4.collect(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
