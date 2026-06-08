package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel;
import com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository;
import com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackContentViewModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class InfiniteGridLayout$TileGrid$5$1$1$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ToggleTextFeedbackRepository toggleTextFeedbackRepository = ((TextFeedbackContentViewModel) this.receiver).interactor.repository;
        StateFlowImpl stateFlowImpl = toggleTextFeedbackRepository._textFeedback;
        TextFeedbackRequestModel.FeedbackForTile feedbackForTile = new TextFeedbackRequestModel.FeedbackForTile();
        feedbackForTile.tile = (TileSpec) obj;
        VarHandle.storeStoreFence();
        Pair pair = new Pair(feedbackForTile, Long.valueOf(toggleTextFeedbackRepository.seqNumber.getAndIncrement()));
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, pair);
        return Unit.INSTANCE;
    }
}
