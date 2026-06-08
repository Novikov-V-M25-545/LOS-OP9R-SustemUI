package com.android.systemui.volume.panel.component.spatial.domain.interactor;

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
public final class SpatialAudioComponentInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ ReadonlyStateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ SpatialAudioComponentInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ SpatialAudioComponentInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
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

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0093, code lost:
        
            if (r7.emit(r8, r0) == r1) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$special$$inlined$map$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L55
                if (r2 == r4) goto L3b
                if (r2 != r3) goto L33
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$special$$inlined$map$1$2$1 r6 = (com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L96
            L33:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3b:
                int r6 = r0.I$0
                java.lang.Object r7 = r0.L$6
                com.android.systemui.volume.domain.model.AudioOutputDevice r7 = (com.android.systemui.volume.domain.model.AudioOutputDevice) r7
                java.lang.Object r7 = r0.L$5
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                java.lang.Object r7 = r0.L$4
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r2 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r2 = r0.L$1
                com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$special$$inlined$map$1$2$1 r2 = (com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7d
            L55:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                com.android.systemui.volume.domain.model.AudioOutputDevice r7 = (com.android.systemui.volume.domain.model.AudioOutputDevice) r7
                com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor r6 = r6.this$0
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r8
                r0.L$5 = r5
                r0.L$6 = r5
                r2 = 0
                r0.I$0 = r2
                r0.I$1 = r2
                r0.label = r4
                java.lang.Object r6 = com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.access$getAudioDeviceAttributes(r6, r7, r0)
                if (r6 != r1) goto L7a
                goto L95
            L7a:
                r7 = r8
                r8 = r6
                r6 = r2
            L7d:
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r5
                r0.L$5 = r5
                r0.L$6 = r5
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r6 = r7.emit(r8, r0)
                if (r6 != r1) goto L96
            L95:
                return r1
            L96:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        ReadonlyStateFlow readonlyStateFlow = this.$this_unsafeTransform$inlined;
        SpatialAudioComponentInteractor spatialAudioComponentInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = spatialAudioComponentInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
