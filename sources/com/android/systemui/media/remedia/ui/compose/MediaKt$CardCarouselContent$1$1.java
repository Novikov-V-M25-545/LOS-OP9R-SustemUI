package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.pager.PagerState;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaKt$CardCarouselContent$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ MediaViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaKt$CardCarouselContent$1$1(MediaViewModel mediaViewModel, PagerState pagerState, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = mediaViewModel;
        this.$pagerState = pagerState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaKt$CardCarouselContent$1$1(this.$viewModel, this.$pagerState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaKt$CardCarouselContent$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Number) this.$viewModel.currentIndex$delegate.getValue()).intValue() != this.$pagerState.getCurrentPage()) {
                PagerState pagerState = this.$pagerState;
                int iIntValue = ((Number) this.$viewModel.currentIndex$delegate.getValue()).intValue();
                this.label = 1;
                if (PagerState.scrollToPage$default(pagerState, iIntValue, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
