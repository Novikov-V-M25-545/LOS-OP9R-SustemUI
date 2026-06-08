package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryForegroundViewModel$special$$inlined$flatMapLatest$3 extends SuspendLambda implements Function3 {
    final /* synthetic */ ConfigurationInteractor $configurationInteractor$inlined;
    final /* synthetic */ UdfpsOverlayInteractor $udfpsOverlayInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceEntryForegroundViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryForegroundViewModel$special$$inlined$flatMapLatest$3(Continuation continuation, UdfpsOverlayInteractor udfpsOverlayInteractor, DeviceEntryForegroundViewModel deviceEntryForegroundViewModel, ConfigurationInteractor configurationInteractor) {
        super(3, continuation);
        this.$udfpsOverlayInteractor$inlined = udfpsOverlayInteractor;
        this.this$0 = deviceEntryForegroundViewModel;
        this.$configurationInteractor$inlined = configurationInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceEntryForegroundViewModel$special$$inlined$flatMapLatest$3 deviceEntryForegroundViewModel$special$$inlined$flatMapLatest$3 = new DeviceEntryForegroundViewModel$special$$inlined$flatMapLatest$3((Continuation) obj3, this.$udfpsOverlayInteractor$inlined, this.this$0, this.$configurationInteractor$inlined);
        deviceEntryForegroundViewModel$special$$inlined$flatMapLatest$3.L$0 = (FlowCollector) obj;
        deviceEntryForegroundViewModel$special$$inlined$flatMapLatest$3.L$1 = obj2;
        return deviceEntryForegroundViewModel$special$$inlined$flatMapLatest$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowDebounce;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                flowDebounce = FlowKt.debounce(this.$udfpsOverlayInteractor$inlined.iconPadding, this.this$0.context.getResources().getInteger(R.integer.udfps_padding_debounce_duration));
            } else {
                StateFlow stateFlow = ((ConfigurationInteractorImpl) this.$configurationInteractor$inlined).scaleForResolution;
                DeviceEntryForegroundViewModel deviceEntryForegroundViewModel = this.this$0;
                DeviceEntryForegroundViewModel$padding$lambda$5$$inlined$map$1 deviceEntryForegroundViewModel$padding$lambda$5$$inlined$map$1 = new DeviceEntryForegroundViewModel$padding$lambda$5$$inlined$map$1();
                deviceEntryForegroundViewModel$padding$lambda$5$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
                deviceEntryForegroundViewModel$padding$lambda$5$$inlined$map$1.this$0 = deviceEntryForegroundViewModel;
                VarHandle.storeStoreFence();
                flowDebounce = deviceEntryForegroundViewModel$padding$lambda$5$$inlined$map$1;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowDebounce, this) == coroutineSingletons) {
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
