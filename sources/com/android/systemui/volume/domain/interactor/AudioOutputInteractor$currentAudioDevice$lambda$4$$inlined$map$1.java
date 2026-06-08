package com.android.systemui.volume.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ AudioOutputInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ AudioOutputInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                Method dump skipped, instruction units count: 283
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                ReadonlyStateFlow readonlyStateFlow = (ReadonlyStateFlow) this.$this_unsafeTransform$inlined;
                AudioOutputInteractor audioOutputInteractor = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = audioOutputInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                AudioOutputInteractor audioOutputInteractor2 = this.this$0;
                AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2 audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2 = new AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2();
                audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2.this$0 = audioOutputInteractor2;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow.collect(audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            default:
                Flow flow = this.$this_unsafeTransform$inlined;
                AudioOutputInteractor audioOutputInteractor3 = this.this$0;
                AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2 audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2 = new AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2();
                audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.this$0 = audioOutputInteractor3;
                VarHandle.storeStoreFence();
                Object objCollect3 = flow.collect(audioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
        }
    }
}
