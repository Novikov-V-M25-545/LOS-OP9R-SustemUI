package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.android.systemui.util.view.ViewTreeObserverExtKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SmallScreenCaptureRecordContent$Content$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Rect $detailsRect;
    final /* synthetic */ Rect $toolbarRect;
    int label;
    final /* synthetic */ SmallScreenCaptureRecordContent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallScreenCaptureRecordContent$Content$1$1(SmallScreenCaptureRecordContent smallScreenCaptureRecordContent, Rect rect, Rect rect2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = smallScreenCaptureRecordContent;
        this.$toolbarRect = rect;
        this.$detailsRect = rect2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SmallScreenCaptureRecordContent$Content$1$1(this.this$0, this.$toolbarRect, this.$detailsRect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SmallScreenCaptureRecordContent$Content$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
        Window window = this.this$0.window;
        if (window != null) {
            ViewTreeObserver viewTreeObserver = window.getDecorView().getViewTreeObserver();
            Rect rect = this.$toolbarRect;
            Rect rect2 = this.$detailsRect;
            SmallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0 smallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0 = new SmallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0();
            smallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0.f$0 = rect;
            smallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0.f$1 = rect2;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (ViewTreeObserverExtKt.listenToComputeInternalInsets(viewTreeObserver, smallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
