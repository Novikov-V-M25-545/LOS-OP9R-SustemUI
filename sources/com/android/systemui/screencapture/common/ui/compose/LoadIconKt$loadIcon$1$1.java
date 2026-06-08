package com.android.systemui.screencapture.common.ui.compose;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProduceStateScopeImpl;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class LoadIconKt$loadIcon$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ContentDescription $contentDescription;
    final /* synthetic */ Context $context;
    final /* synthetic */ int $resId;
    final /* synthetic */ DrawableLoaderViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadIconKt$loadIcon$1$1(DrawableLoaderViewModel drawableLoaderViewModel, Context context, int i, ContentDescription contentDescription, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = drawableLoaderViewModel;
        this.$context = context;
        this.$resId = i;
        this.$contentDescription = contentDescription;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LoadIconKt$loadIcon$1$1 loadIconKt$loadIcon$1$1 = new LoadIconKt$loadIcon$1$1(this.$viewModel, this.$context, this.$resId, this.$contentDescription, continuation);
        loadIconKt$loadIcon$1$1.L$0 = obj;
        return loadIconKt$loadIcon$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoadIconKt$loadIcon$1$1) create((ProduceStateScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DrawableLoaderViewModel drawableLoaderViewModel = this.$viewModel;
            Context context = this.$context;
            int i2 = this.$resId;
            this.L$0 = produceStateScope;
            this.label = 1;
            obj = drawableLoaderViewModel.loadDrawable(i2, context, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((ProduceStateScopeImpl) produceStateScope).setValue(new Icon.Loaded((Drawable) obj, this.$contentDescription, new Integer(this.$resId), 8));
        return Unit.INSTANCE;
    }
}
