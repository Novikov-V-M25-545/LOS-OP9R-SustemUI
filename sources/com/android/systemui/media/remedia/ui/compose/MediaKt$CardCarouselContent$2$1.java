package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaKt$CardCarouselContent$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ MediaViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaKt$CardCarouselContent$2$1(MediaViewModel mediaViewModel, PagerState pagerState, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = mediaViewModel;
        this.$pagerState = pagerState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaKt$CardCarouselContent$2$1(this.$viewModel, this.$pagerState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MediaKt$CardCarouselContent$2$1 mediaKt$CardCarouselContent$2$1 = (MediaKt$CardCarouselContent$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        mediaKt$CardCarouselContent$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MediaViewModel mediaViewModel = this.$viewModel;
        int currentPage = this.$pagerState.getCurrentPage();
        if (currentPage >= 0) {
            DerivedSnapshotState derivedSnapshotState = mediaViewModel.cards$delegate;
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = mediaViewModel.selectedCardIndex$delegate;
            if (currentPage < ((List) derivedSnapshotState.getValue()).size()) {
                parcelableSnapshotMutableIntState.setIntValue(currentPage);
                MediaInteractorImpl mediaInteractorImpl = mediaViewModel.interactor;
                mediaInteractorImpl.repository.currentCarouselIndex$delegate.setIntValue(parcelableSnapshotMutableIntState.getIntValue());
                return Unit.INSTANCE;
            }
        } else {
            mediaViewModel.getClass();
        }
        throw new IllegalStateException("Check failed.");
    }
}
