package com.android.systemui.screencapture.record.largescreen.domain.interactor;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenshotInteractor$requestPartialScreenshot$bitmap$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $displayId;
    final /* synthetic */ Rect $regionBounds;
    int label;
    final /* synthetic */ ScreenshotInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotInteractor$requestPartialScreenshot$bitmap$1(ScreenshotInteractor screenshotInteractor, int i, Rect rect, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenshotInteractor;
        this.$displayId = i;
        this.$regionBounds = rect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenshotInteractor$requestPartialScreenshot$bitmap$1(this.this$0, this.$displayId, this.$regionBounds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenshotInteractor$requestPartialScreenshot$bitmap$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Bitmap bitmapCaptureDisplay = this.this$0.imageCapture.captureDisplay(this.$displayId, this.$regionBounds);
        if (bitmapCaptureDisplay != null) {
            return bitmapCaptureDisplay;
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
