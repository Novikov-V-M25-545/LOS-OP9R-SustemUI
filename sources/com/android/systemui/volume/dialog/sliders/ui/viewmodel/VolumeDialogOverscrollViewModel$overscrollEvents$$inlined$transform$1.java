package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ float $direction$inlined;
    final /* synthetic */ Ref$ObjectRef $startPosition$inlined;
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VolumeDialogOverscrollViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;
        public /* synthetic */ float $direction$inlined;
        public /* synthetic */ Ref$ObjectRef $startPosition$inlined;
        public /* synthetic */ VolumeDialogOverscrollViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C04981 extends ContinuationImpl {
            float F$0;
            float F$1;
            float F$2;
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public C04981(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x006c, code lost:
        
            if (r12.emit(r10, r2) == r3) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00dc, code lost:
        
            if (r12.emit(r10, r2) == r3) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00de, code lost:
        
            return r3;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
            /*
                Method dump skipped, instruction units count: 226
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1(Flow flow, Continuation continuation, Ref$ObjectRef ref$ObjectRef, VolumeDialogOverscrollViewModel volumeDialogOverscrollViewModel, float f) {
        super(2, continuation);
        this.$this_transform = flow;
        this.$startPosition$inlined = ref$ObjectRef;
        this.this$0 = volumeDialogOverscrollViewModel;
        this.$direction$inlined = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1 volumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1 = new VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1(this.$this_transform, continuation, this.$startPosition$inlined, this.this$0, this.$direction$inlined);
        volumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1.L$0 = obj;
        return volumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.$this_transform;
            Ref$ObjectRef ref$ObjectRef = this.$startPosition$inlined;
            VolumeDialogOverscrollViewModel volumeDialogOverscrollViewModel = this.this$0;
            float f = this.$direction$inlined;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$startPosition$inlined = ref$ObjectRef;
            anonymousClass1.this$0 = volumeDialogOverscrollViewModel;
            anonymousClass1.$direction$inlined = f;
            anonymousClass1.$$this$flow = flowCollector;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutineSingletons) {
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
