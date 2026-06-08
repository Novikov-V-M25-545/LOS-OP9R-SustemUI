package com.android.systemui.qs.panels.domain.interactor;

import android.content.ComponentName;
import com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel;
import com.android.systemui.qs.panels.domain.model.TextFeedbackModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class TextFeedbackInteractor$textFeedback$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TextFeedbackInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFeedbackInteractor$textFeedback$2(TextFeedbackInteractor textFeedbackInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = textFeedbackInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TextFeedbackInteractor$textFeedback$2 textFeedbackInteractor$textFeedback$2 = new TextFeedbackInteractor$textFeedback$2(this.this$0, continuation);
        textFeedbackInteractor$textFeedback$2.L$0 = obj;
        return textFeedbackInteractor$textFeedback$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFeedbackInteractor$textFeedback$2) create((TextFeedbackRequestModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        TextFeedbackRequestModel textFeedbackRequestModel = (TextFeedbackRequestModel) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!(textFeedbackRequestModel instanceof TextFeedbackRequestModel.NoFeedback)) {
                if (!(textFeedbackRequestModel instanceof TextFeedbackRequestModel.FeedbackForTile)) {
                    throw new NoWhenBranchMatchedException();
                }
                TileSpec tileSpec = ((TextFeedbackRequestModel.FeedbackForTile) textFeedbackRequestModel).tile;
                if (tileSpec instanceof TileSpec.CustomTileSpec) {
                    TextFeedbackInteractor textFeedbackInteractor = this.this$0;
                    ComponentName componentName = ((TileSpec.CustomTileSpec) tileSpec).componentName;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 1;
                    obj = BuildersKt.withContext(textFeedbackInteractor.backgroundDispatcher, new TextFeedbackInteractor$loadCustomTileDefaults$2(textFeedbackInteractor, componentName, null), this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (this.this$0.qsConfigProvider.hasConfig(tileSpec.getSpec())) {
                    QSTileUIConfig qSTileUIConfig = this.this$0.qsConfigProvider.getConfig(tileSpec.getSpec()).uiConfig;
                    int labelRes = qSTileUIConfig.getLabelRes();
                    int iconRes = qSTileUIConfig.getIconRes();
                    TextFeedbackModel.TextFeedback textFeedback = new TextFeedbackModel.TextFeedback();
                    textFeedback.nameResId = labelRes;
                    textFeedback.iconResId = iconRes;
                    VarHandle.storeStoreFence();
                    return textFeedback;
                }
            }
            return TextFeedbackModel.NoFeedback.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return (TextFeedbackModel) obj;
    }
}
