package com.android.settingslib.volume.data.repository;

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
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingRepositoryImpl$special$$inlined$map$3 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ReadonlyStateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ AudioSharingRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            int I$2;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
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

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0098, code lost:
        
            if (r8.emit(r9, r0) == r1) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3$2$1 r0 = (com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3$2$1 r0 = new com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L51
                if (r2 == r4) goto L3b
                if (r2 != r3) goto L33
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3$2$1 r7 = (com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L9b
            L33:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3b:
                int r7 = r0.I$0
                java.lang.Object r8 = r0.L$5
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                java.lang.Object r8 = r0.L$4
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r2 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r2 = r0.L$1
                com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3$2$1 r2 = (com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r2
                kotlin.ResultKt.throwOnFailure(r9)
                goto L84
            L51:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                java.lang.Number r8 = (java.lang.Number) r8
                int r8 = r8.intValue()
                com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl r7 = r7.this$0
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r9
                r0.L$5 = r5
                r2 = 0
                r0.I$0 = r2
                r0.I$1 = r8
                r0.I$2 = r2
                r0.label = r4
                kotlin.coroutines.CoroutineContext r4 = r7.backgroundCoroutineContext
                com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$getCachedDeviceFromGroupId$2 r6 = new com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$getCachedDeviceFromGroupId$2
                r6.<init>(r7, r8, r5)
                java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r4, r6, r0)
                if (r7 != r1) goto L81
                goto L9a
            L81:
                r8 = r9
                r9 = r7
                r7 = r2
            L84:
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r5
                r0.L$5 = r5
                r0.I$0 = r7
                r0.label = r3
                java.lang.Object r7 = r8.emit(r9, r0)
                if (r7 != r1) goto L9b
            L9a:
                return r1
            L9b:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ AudioSharingRepositoryImpl$special$$inlined$map$3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                ReadonlyStateFlow readonlyStateFlow = this.$this_unsafeTransform$inlined;
                AudioSharingRepositoryImpl audioSharingRepositoryImpl = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = audioSharingRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                ReadonlyStateFlow readonlyStateFlow2 = this.$this_unsafeTransform$inlined;
                AudioSharingRepositoryImpl audioSharingRepositoryImpl2 = this.this$0;
                AudioSharingRepositoryImpl$special$$inlined$map$5$2 audioSharingRepositoryImpl$special$$inlined$map$5$2 = new AudioSharingRepositoryImpl$special$$inlined$map$5$2();
                audioSharingRepositoryImpl$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                audioSharingRepositoryImpl$special$$inlined$map$5$2.this$0 = audioSharingRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objCollect2 = readonlyStateFlow2.$$delegate_0.collect(audioSharingRepositoryImpl$special$$inlined$map$5$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
