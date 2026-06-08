package com.android.systemui.bluetooth.ui.viewModel;

import com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AudioSharingDialogViewModel$dialogState$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AudioSharingDialogViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingDialogViewModel$dialogState$2(AudioSharingDialogViewModel audioSharingDialogViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingDialogViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AudioSharingDialogViewModel$dialogState$2 audioSharingDialogViewModel$dialogState$2 = new AudioSharingDialogViewModel$dialogState$2(this.this$0, continuation);
        audioSharingDialogViewModel$dialogState$2.L$0 = obj;
        return audioSharingDialogViewModel$dialogState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSharingDialogViewModel$dialogState$2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AudioSharingDialogViewModel audioSharingDialogViewModel = this.this$0;
            AudioSharingDialogState.Show showAccess$createShowState = AudioSharingDialogViewModel.access$createShowState(audioSharingDialogViewModel, audioSharingDialogViewModel.cachedBluetoothDevice);
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(showAccess$createShowState, this) == coroutineSingletons) {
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
