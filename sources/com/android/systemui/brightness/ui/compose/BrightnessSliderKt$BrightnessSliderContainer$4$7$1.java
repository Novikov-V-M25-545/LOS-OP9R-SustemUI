package com.android.systemui.brightness.ui.compose;

import com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BrightnessSliderKt$BrightnessSliderContainer$4$7$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ BrightnessSliderViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrightnessSliderKt$BrightnessSliderContainer$4$7$1(BrightnessSliderViewModel brightnessSliderViewModel, Continuation continuation) {
        super(1, continuation);
        this.$viewModel = brightnessSliderViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new BrightnessSliderKt$BrightnessSliderContainer$4$7$1(this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BrightnessSliderKt$BrightnessSliderContainer$4$7$1 brightnessSliderKt$BrightnessSliderContainer$4$7$1 = (BrightnessSliderKt$BrightnessSliderContainer$4$7$1) create((Continuation) obj);
        Unit unit = Unit.INSTANCE;
        brightnessSliderKt$BrightnessSliderContainer$4$7$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ScreenBrightnessDisplayManagerRepository screenBrightnessDisplayManagerRepository = this.$viewModel.screenBrightnessInteractor.screenBrightnessRepository;
        screenBrightnessDisplayManagerRepository.systemSettings.putInt(!screenBrightnessDisplayManagerRepository.isAutoBrightnessEnabled() ? 1 : 0, "screen_brightness_mode");
        return Unit.INSTANCE;
    }
}
