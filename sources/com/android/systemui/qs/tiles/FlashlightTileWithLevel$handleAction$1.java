package com.android.systemui.qs.tiles;

import android.app.ActivityManager;
import android.os.UserHandle;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.flashlight.domain.interactor.FlashlightTileUserActionInteractor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FlashlightTileWithLevel$handleAction$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ QSTileUserAction $action;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FlashlightTileWithLevel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashlightTileWithLevel$handleAction$1(FlashlightTileWithLevel flashlightTileWithLevel, QSTileUserAction qSTileUserAction, Continuation continuation) {
        super(2, continuation);
        this.this$0 = flashlightTileWithLevel;
        this.$action = qSTileUserAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FlashlightTileWithLevel$handleAction$1(this.this$0, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlashlightTileWithLevel$handleAction$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        FlashlightTileWithLevel flashlightTileWithLevel = this.this$0;
        FlashlightModel flashlightModel = flashlightTileWithLevel.dataInteractor.currentTileModel;
        UserHandle.of(flashlightTileWithLevel.mCurrentTileUser.get()).getClass();
        QSTileUserAction qSTileUserAction = this.$action;
        FlashlightTileUserActionInteractor flashlightTileUserActionInteractor = this.this$0.userActionInteractor;
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.label = 1;
        flashlightTileUserActionInteractor.getClass();
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            if (!ActivityManager.isUserAMonkey() && (flashlightModel instanceof FlashlightModel.Available)) {
                flashlightTileUserActionInteractor.flashlightController.setFlashlight(!((FlashlightModel.Available) flashlightModel).getEnabled());
            }
        } else if (!(qSTileUserAction instanceof QSTileUserAction.ToggleClick) && !(qSTileUserAction instanceof QSTileUserAction.LongClick)) {
            throw new NoWhenBranchMatchedException();
        }
        return unit == coroutineSingletons ? coroutineSingletons : unit;
    }
}
