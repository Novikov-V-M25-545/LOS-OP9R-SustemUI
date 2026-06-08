package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class PreCaptureViewModel$beginPartialScreenshot$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Rect $regionBoxRect;
    int label;
    final /* synthetic */ PreCaptureViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreCaptureViewModel$beginPartialScreenshot$1(PreCaptureViewModel preCaptureViewModel, Rect rect, Continuation continuation) {
        super(2, continuation);
        this.this$0 = preCaptureViewModel;
        this.$regionBoxRect = rect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PreCaptureViewModel$beginPartialScreenshot$1(this.this$0, this.$regionBoxRect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PreCaptureViewModel$beginPartialScreenshot$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r1.requestPartialScreenshot(r3, r6, r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3b
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L18:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L2a
        L1c:
            kotlin.ResultKt.throwOnFailure(r6)
            r5.label = r3
            r3 = 100
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)
            if (r6 != r0) goto L2a
            goto L3a
        L2a:
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel r6 = r5.this$0
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor r1 = r6.screenshotInteractor
            android.graphics.Rect r3 = r5.$regionBoxRect
            int r6 = r6.displayId
            r5.label = r2
            java.lang.Object r5 = r1.requestPartialScreenshot(r3, r6, r5)
            if (r5 != r0) goto L3b
        L3a:
            return r0
        L3b:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$beginPartialScreenshot$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
