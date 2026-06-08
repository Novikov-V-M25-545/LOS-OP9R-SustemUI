package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class PreCaptureViewModel$captureRegionButtonViewModels$2 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ PreCaptureViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreCaptureViewModel$captureRegionButtonViewModels$2(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
        super(4, continuation);
        this.this$0 = preCaptureViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        PreCaptureViewModel$captureRegionButtonViewModels$2 preCaptureViewModel$captureRegionButtonViewModels$2 = new PreCaptureViewModel$captureRegionButtonViewModels$2(this.this$0, (Continuation) obj4);
        preCaptureViewModel$captureRegionButtonViewModels$2.L$0 = (ScreenCaptureRegion) obj;
        preCaptureViewModel$captureRegionButtonViewModels$2.L$1 = (ScreenCaptureType) obj2;
        preCaptureViewModel$captureRegionButtonViewModels$2.L$2 = (ScreenCaptureIcons) obj3;
        return preCaptureViewModel$captureRegionButtonViewModels$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenCaptureRegion screenCaptureRegion = (ScreenCaptureRegion) this.L$0;
        ScreenCaptureType screenCaptureType = (ScreenCaptureType) this.L$1;
        ScreenCaptureIcons screenCaptureIcons = (ScreenCaptureIcons) this.L$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PreCaptureViewModel preCaptureViewModel = this.this$0;
        KProperty[] kPropertyArr = PreCaptureViewModel.$$delegatedProperties;
        return preCaptureViewModel.generateCaptureRegionButtonViewModels(screenCaptureRegion, screenCaptureType, screenCaptureIcons);
    }
}
