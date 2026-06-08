package com.android.systemui.screencapture.common.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenCaptureThumbnailRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1(ScreenCaptureThumbnailRepositoryImpl screenCaptureThumbnailRepositoryImpl, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = screenCaptureThumbnailRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        Object objM2539loadThumbnailgIAlus = this.this$0.m2539loadThumbnailgIAlus(0, this);
        return objM2539loadThumbnailgIAlus == CoroutineSingletons.COROUTINE_SUSPENDED ? objM2539loadThumbnailgIAlus : Result.m2648boximpl(objM2539loadThumbnailgIAlus);
    }
}
