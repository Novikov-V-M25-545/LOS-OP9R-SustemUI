package com.android.systemui.biometrics.ui.viewmodel;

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
public final class BiometricAuthIconViewModel$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00a3  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00b8 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$map$1$2$1 r0 = (com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$map$1$2$1 r0 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$map$1$2$1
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
                com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$map$1$2$1 r6 = (com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto Lb9
            L30:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
                com.android.systemui.biometrics.shared.model.BiometricModalities r7 = (com.android.systemui.biometrics.shared.model.BiometricModalities) r7
                boolean r8 = r7.getHasSfps()
                com.android.systemui.biometrics.shared.model.FingerprintSensorInfo r2 = r7.fingerprintSensorInfo
                r4 = 0
                if (r8 == 0) goto L5b
                if (r2 == 0) goto L4d
                com.android.systemui.biometrics.shared.model.SensorStrength r8 = r2.strength
                goto L4e
            L4d:
                r8 = r4
            L4e:
                com.android.systemui.biometrics.shared.model.SensorStrength r5 = com.android.systemui.biometrics.shared.model.SensorStrength.STRONG
                if (r8 != r5) goto L5b
                boolean r8 = r7.isFaceStrong()
                if (r8 == 0) goto L5b
                com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$BiometricAuthModalities r7 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.BiometricAuthModalities.SfpsCoex
                goto La5
            L5b:
                boolean r8 = r7.getHasUdfps()
                if (r8 == 0) goto L74
                if (r2 == 0) goto L66
                com.android.systemui.biometrics.shared.model.SensorStrength r8 = r2.strength
                goto L67
            L66:
                r8 = r4
            L67:
                com.android.systemui.biometrics.shared.model.SensorStrength r5 = com.android.systemui.biometrics.shared.model.SensorStrength.STRONG
                if (r8 != r5) goto L74
                boolean r8 = r7.isFaceStrong()
                if (r8 == 0) goto L74
                com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$BiometricAuthModalities r7 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.BiometricAuthModalities.NonSfpsCoex
                goto La5
            L74:
                boolean r8 = r7.isFaceStrong()
                if (r8 == 0) goto L7d
                com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$BiometricAuthModalities r7 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.BiometricAuthModalities.Face
                goto La5
            L7d:
                boolean r8 = r7.getHasSfps()
                if (r8 == 0) goto L90
                if (r2 == 0) goto L88
                com.android.systemui.biometrics.shared.model.SensorStrength r8 = r2.strength
                goto L89
            L88:
                r8 = r4
            L89:
                com.android.systemui.biometrics.shared.model.SensorStrength r5 = com.android.systemui.biometrics.shared.model.SensorStrength.STRONG
                if (r8 != r5) goto L90
                com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$BiometricAuthModalities r7 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.BiometricAuthModalities.Sfps
                goto La5
            L90:
                boolean r7 = r7.getHasUdfps()
                if (r7 == 0) goto La3
                if (r2 == 0) goto L9b
                com.android.systemui.biometrics.shared.model.SensorStrength r7 = r2.strength
                goto L9c
            L9b:
                r7 = r4
            L9c:
                com.android.systemui.biometrics.shared.model.SensorStrength r8 = com.android.systemui.biometrics.shared.model.SensorStrength.STRONG
                if (r7 != r8) goto La3
                com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$BiometricAuthModalities r7 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.BiometricAuthModalities.NonSfps
                goto La5
            La3:
                com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$BiometricAuthModalities r7 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.BiometricAuthModalities.None
            La5:
                r0.L$0 = r4
                r0.L$1 = r4
                r0.L$2 = r4
                r0.L$3 = r4
                r8 = 0
                r0.I$0 = r8
                r0.label = r3
                java.lang.Object r6 = r6.emit(r7, r0)
                if (r6 != r1) goto Lb9
                return r1
            Lb9:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ BiometricAuthIconViewModel$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                BiometricAuthIconViewModel$special$$inlined$map$3$2 biometricAuthIconViewModel$special$$inlined$map$3$2 = new BiometricAuthIconViewModel$special$$inlined$map$3$2();
                biometricAuthIconViewModel$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(biometricAuthIconViewModel$special$$inlined$map$3$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            case 2:
                Flow flow3 = this.$this_unsafeTransform$inlined;
                BiometricAuthIconViewModel$special$$inlined$map$5$2 biometricAuthIconViewModel$special$$inlined$map$5$2 = new BiometricAuthIconViewModel$special$$inlined$map$5$2();
                biometricAuthIconViewModel$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = flow3.collect(biometricAuthIconViewModel$special$$inlined$map$5$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
            default:
                Flow flow4 = this.$this_unsafeTransform$inlined;
                BiometricAuthIconViewModel$special$$inlined$map$6$2 biometricAuthIconViewModel$special$$inlined$map$6$2 = new BiometricAuthIconViewModel$special$$inlined$map$6$2();
                biometricAuthIconViewModel$special$$inlined$map$6$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = flow4.collect(biometricAuthIconViewModel$special$$inlined$map$6$2, continuation);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : unit;
        }
    }
}
