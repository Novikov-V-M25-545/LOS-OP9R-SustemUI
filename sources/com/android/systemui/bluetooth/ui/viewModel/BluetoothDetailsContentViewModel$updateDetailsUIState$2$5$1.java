package com.android.systemui.bluetooth.ui.viewModel;

import android.content.Context;
import com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonState;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1(BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, Context context, Continuation continuation) {
        super(2, continuation);
        this.$detailsUIState = detailsUIState;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1 bluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1 = new BluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1(this.$detailsUIState, this.$context, continuation);
        bluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1.L$0 = obj;
        return bluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1 bluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1 = (BluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1) create((AudioSharingButtonState) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        bluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AudioSharingButtonState audioSharingButtonState = (AudioSharingButtonState) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (audioSharingButtonState instanceof AudioSharingButtonState.Visible) {
            AudioSharingButtonState.Visible visible = (AudioSharingButtonState.Visible) audioSharingButtonState;
            this.$detailsUIState.audioSharingButton.updateState(null, new BluetoothDetailsContentViewModel.AudioSharingButton(0, this.$context.getString(visible.resId), visible.isActive));
        } else {
            if (!(audioSharingButtonState instanceof AudioSharingButtonState.Gone)) {
                throw new NoWhenBranchMatchedException();
            }
            this.$detailsUIState.audioSharingButton.updateState(null, new BluetoothDetailsContentViewModel.AudioSharingButton(8, null, false));
        }
        return Unit.INSTANCE;
    }
}
