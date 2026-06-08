package com.android.systemui.statusbar.featurepods.av.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AvControlsChipInteractorImpl$special$$inlined$map$1 implements Flow {
    public /* synthetic */ ReadonlyStateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ AvControlsChipInteractorImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractorImpl$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ AvControlsChipInteractorImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractorImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0084 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00c0 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractorImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractorImpl$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractorImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractorImpl$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractorImpl$special$$inlined$map$1$2$1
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
                com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractorImpl$special$$inlined$map$1$2$1 r6 = (com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractorImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto Lc1
            L30:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
                java.util.List r7 = (java.util.List) r7
                r8 = 0
                if (r7 == 0) goto L4a
                boolean r2 = r7.isEmpty()
                if (r2 == 0) goto L4a
            L48:
                r2 = r8
                goto L61
            L4a:
                java.util.Iterator r2 = r7.iterator()
            L4e:
                boolean r4 = r2.hasNext()
                if (r4 == 0) goto L48
                java.lang.Object r4 = r2.next()
                com.android.systemui.privacy.PrivacyItem r4 = (com.android.systemui.privacy.PrivacyItem) r4
                com.android.systemui.privacy.PrivacyType r4 = r4.privacyType
                com.android.systemui.privacy.PrivacyType r5 = com.android.systemui.privacy.PrivacyType.TYPE_CAMERA
                if (r4 != r5) goto L4e
                r2 = r3
            L61:
                if (r7 == 0) goto L6b
                boolean r4 = r7.isEmpty()
                if (r4 == 0) goto L6b
            L69:
                r7 = r8
                goto L82
            L6b:
                java.util.Iterator r7 = r7.iterator()
            L6f:
                boolean r4 = r7.hasNext()
                if (r4 == 0) goto L69
                java.lang.Object r4 = r7.next()
                com.android.systemui.privacy.PrivacyItem r4 = (com.android.systemui.privacy.PrivacyItem) r4
                com.android.systemui.privacy.PrivacyType r4 = r4.privacyType
                com.android.systemui.privacy.PrivacyType r5 = com.android.systemui.privacy.PrivacyType.TYPE_MICROPHONE
                if (r4 != r5) goto L6f
                r7 = r3
            L82:
                if (r2 != 0) goto L8e
                if (r7 == 0) goto L8e
                com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel$Active r7 = new com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel$Active
                com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel$Active$Sensors r2 = com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel.Active.Sensors.MICROPHONE
                r7.<init>(r2)
                goto La8
            L8e:
                if (r2 == 0) goto L9a
                if (r7 != 0) goto L9a
                com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel$Active r7 = new com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel$Active
                com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel$Active$Sensors r2 = com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel.Active.Sensors.CAMERA
                r7.<init>(r2)
                goto La8
            L9a:
                if (r2 == 0) goto La6
                if (r7 == 0) goto La6
                com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel$Active r7 = new com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel$Active
                com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel$Active$Sensors r2 = com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel.Active.Sensors.CAMERA_AND_MICROPHONE
                r7.<init>(r2)
                goto La8
            La6:
                com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel$Inactive r7 = com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel.Inactive.INSTANCE
            La8:
                com.android.systemui.statusbar.featurepods.av.shared.model.AvControlsChipModel r2 = new com.android.systemui.statusbar.featurepods.av.shared.model.AvControlsChipModel
                r2.<init>(r7)
                r7 = 0
                r0.L$0 = r7
                r0.L$1 = r7
                r0.L$2 = r7
                r0.L$3 = r7
                r0.I$0 = r8
                r0.label = r3
                java.lang.Object r6 = r6.emit(r2, r0)
                if (r6 != r1) goto Lc1
                return r1
            Lc1:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractorImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        ReadonlyStateFlow readonlyStateFlow = this.$this_unsafeTransform$inlined;
        AvControlsChipInteractorImpl avControlsChipInteractorImpl = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = avControlsChipInteractorImpl;
        VarHandle.storeStoreFence();
        Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
