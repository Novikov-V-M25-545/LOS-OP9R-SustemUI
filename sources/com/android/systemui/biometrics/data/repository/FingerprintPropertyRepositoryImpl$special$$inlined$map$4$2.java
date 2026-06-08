package com.android.systemui.biometrics.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FingerprintPropertyRepositoryImpl$special$$inlined$map$4$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$special$$inlined$map$4$2$1, reason: invalid class name */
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
            return FingerprintPropertyRepositoryImpl$special$$inlined$map$4$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$special$$inlined$map$4$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$special$$inlined$map$4$2$1 r0 = (com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$special$$inlined$map$4$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$special$$inlined$map$4$2$1 r0 = new com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$special$$inlined$map$4$2$1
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
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$special$$inlined$map$4$2$1 r5 = (com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$special$$inlined$map$4$2.AnonymousClass1) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L82
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
            android.hardware.fingerprint.FingerprintSensorPropertiesInternal r6 = (android.hardware.fingerprint.FingerprintSensorPropertiesInternal) r6
            java.util.List r6 = r6.getAllLocations()
            r7 = 10
            int r7 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r6, r7)
            int r7 = kotlin.collections.MapsKt__MapsJVMKt.mapCapacity(r7)
            r2 = 16
            if (r7 >= r2) goto L51
            r7 = r2
        L51:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>(r7)
            java.util.Iterator r6 = r6.iterator()
        L5a:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L6d
            java.lang.Object r7 = r6.next()
            r4 = r7
            android.hardware.biometrics.SensorLocationInternal r4 = (android.hardware.biometrics.SensorLocationInternal) r4
            java.lang.String r4 = r4.displayId
            r2.put(r4, r7)
            goto L5a
        L6d:
            r6 = 0
            r0.L$0 = r6
            r0.L$1 = r6
            r0.L$2 = r6
            r0.L$3 = r6
            r6 = 0
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r5 = r5.emit(r2, r0)
            if (r5 != r1) goto L82
            return r1
        L82:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$special$$inlined$map$4$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
