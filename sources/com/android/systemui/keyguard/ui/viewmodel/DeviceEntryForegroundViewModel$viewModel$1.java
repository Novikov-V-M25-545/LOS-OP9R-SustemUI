package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryForegroundViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceEntryForegroundViewModel$viewModel$1 extends SuspendLambda implements Function5 {
    /* synthetic */ int I$0;
    /* synthetic */ int I$1;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int iIntValue = ((Number) obj3).intValue();
        int iIntValue2 = ((Number) obj4).intValue();
        DeviceEntryForegroundViewModel$viewModel$1 deviceEntryForegroundViewModel$viewModel$1 = new DeviceEntryForegroundViewModel$viewModel$1(5, (Continuation) obj5);
        deviceEntryForegroundViewModel$viewModel$1.L$0 = (DeviceEntryIconView.IconType) obj;
        deviceEntryForegroundViewModel$viewModel$1.Z$0 = zBooleanValue;
        deviceEntryForegroundViewModel$viewModel$1.I$0 = iIntValue;
        deviceEntryForegroundViewModel$viewModel$1.I$1 = iIntValue2;
        return deviceEntryForegroundViewModel$viewModel$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DeviceEntryIconView.IconType iconType = (DeviceEntryIconView.IconType) this.L$0;
        boolean z = this.Z$0;
        int i = this.I$0;
        int i2 = this.I$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return new DeviceEntryForegroundViewModel.ForegroundIconViewModel(iconType, z, i, i2);
    }
}
