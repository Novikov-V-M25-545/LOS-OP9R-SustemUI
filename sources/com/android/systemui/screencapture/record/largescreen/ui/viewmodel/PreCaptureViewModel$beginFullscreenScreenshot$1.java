package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import com.android.internal.util.ScreenshotRequest;
import com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class PreCaptureViewModel$beginFullscreenScreenshot$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ PreCaptureViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreCaptureViewModel$beginFullscreenScreenshot$1(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = preCaptureViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PreCaptureViewModel$beginFullscreenScreenshot$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PreCaptureViewModel$beginFullscreenScreenshot$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        PreCaptureViewModel preCaptureViewModel = this.this$0;
        ScreenshotInteractor screenshotInteractor = preCaptureViewModel.screenshotInteractor;
        int i2 = preCaptureViewModel.displayId;
        this.label = 1;
        screenshotInteractor.getClass();
        ScreenshotRequest screenshotRequestBuild = new ScreenshotRequest.Builder(1, 7).setDisplayId(i2).build();
        screenshotRequestBuild.getClass();
        Object objTakeScreenshot = screenshotInteractor.takeScreenshot(screenshotRequestBuild, this);
        if (objTakeScreenshot != coroutineSingletons) {
            objTakeScreenshot = unit;
        }
        return objTakeScreenshot == coroutineSingletons ? coroutineSingletons : unit;
    }
}
