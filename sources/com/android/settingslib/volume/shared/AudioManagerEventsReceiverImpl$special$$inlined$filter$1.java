package com.android.settingslib.volume.shared;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioManagerEventsReceiverImpl$special$$inlined$filter$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ AudioManagerEventsReceiverImpl this$0;

    /* JADX INFO: renamed from: com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$filter$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ AudioManagerEventsReceiverImpl this$0;

        /* JADX INFO: renamed from: com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$filter$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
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
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
            /*
                r10 = this;
                boolean r0 = r12 instanceof com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r12
                com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$filter$1$2$1 r0 = (com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$filter$1$2$1 r0 = new com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$filter$1$2$1
                r0.<init>(r12)
            L18:
                java.lang.Object r12 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r10 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.Object r10 = r0.L$1
                com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$filter$1$2$1 r10 = (com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r10
                kotlin.ResultKt.throwOnFailure(r12)
                goto L76
            L2f:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L37:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlinx.coroutines.flow.FlowCollector r10 = r10.$this_unsafeFlow
                r12 = r11
                android.content.Intent r12 = (android.content.Intent) r12
                java.lang.String r8 = "android.media.STREAM_DEVICES_CHANGED_ACTION"
                java.lang.String r9 = "android.media.VOLUME_CHANGED_ACTION"
                java.lang.String r4 = "android.media.STREAM_MUTE_CHANGED_ACTION"
                java.lang.String r5 = "android.media.MASTER_MUTE_CHANGED_ACTION"
                java.lang.String r6 = "android.media.VOLUME_CHANGED_ACTION"
                java.lang.String r7 = "android.media.INTERNAL_RINGER_MODE_CHANGED_ACTION"
                java.lang.String[] r2 = new java.lang.String[]{r4, r5, r6, r7, r8, r9}
                java.util.Set r2 = kotlin.collections.ArraysKt.toSet(r2)
                java.util.Collection r2 = (java.util.Collection) r2
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.lang.String r12 = r12.getAction()
                boolean r12 = kotlin.collections.CollectionsKt.contains(r2, r12)
                if (r12 == 0) goto L76
                r12 = 0
                r0.L$0 = r12
                r0.L$1 = r12
                r0.L$2 = r12
                r0.L$3 = r12
                r12 = 0
                r0.I$0 = r12
                r0.label = r3
                java.lang.Object r10 = r10.emit(r11, r0)
                if (r10 != r1) goto L76
                return r1
            L76:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ AudioManagerEventsReceiverImpl$special$$inlined$filter$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = (FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                AudioManagerEventsReceiverImpl$special$$inlined$filter$1 audioManagerEventsReceiverImpl$special$$inlined$filter$1 = (AudioManagerEventsReceiverImpl$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                AudioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2 audioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2 = new AudioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2();
                audioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = audioManagerEventsReceiverImpl$special$$inlined$filter$1.collect(audioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
