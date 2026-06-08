package com.android.systemui.qs.tiles.impl.screenrecord.domain.interactor;

import android.app.Dialog;
import android.util.Log;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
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
final class ScreenRecordTileUserActionInteractor$handleInput$2$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ QSTileInput $this_with;
    int label;
    final /* synthetic */ ScreenRecordTileUserActionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordTileUserActionInteractor$handleInput$2$3(ScreenRecordTileUserActionInteractor screenRecordTileUserActionInteractor, QSTileInput qSTileInput, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenRecordTileUserActionInteractor;
        this.$this_with = qSTileInput;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenRecordTileUserActionInteractor$handleInput$2$3(this.this$0, this.$this_with, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScreenRecordTileUserActionInteractor$handleInput$2$3 screenRecordTileUserActionInteractor$handleInput$2$3 = (ScreenRecordTileUserActionInteractor$handleInput$2$3) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        screenRecordTileUserActionInteractor$handleInput$2$3.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ScreenRecordTileUserActionInteractor screenRecordTileUserActionInteractor = this.this$0;
        QSTileInput qSTileInput = this.$this_with;
        Expandable expandable = ((QSTileUserAction.Click) qSTileInput.action).expandable;
        int identifier = qSTileInput.user.getIdentifier();
        screenRecordTileUserActionInteractor.getClass();
        ScreenRecordTileUserActionInteractor$showPrompt$onStartRecordingClicked$1 screenRecordTileUserActionInteractor$showPrompt$onStartRecordingClicked$1 = new ScreenRecordTileUserActionInteractor$showPrompt$onStartRecordingClicked$1();
        screenRecordTileUserActionInteractor$showPrompt$onStartRecordingClicked$1.this$0 = screenRecordTileUserActionInteractor;
        VarHandle.storeStoreFence();
        Dialog dialogCreateScreenRecordDialog = screenRecordTileUserActionInteractor.screenRecordUxController.createScreenRecordDialog(screenRecordTileUserActionInteractor$showPrompt$onStartRecordingClicked$1);
        if (dialogCreateScreenRecordDialog == null) {
            Log.w("ScreenRecordTileUserActionInteractor", "showPrompt: dialog was null");
        } else {
            boolean z = (expandable == null || screenRecordTileUserActionInteractor.keyguardInteractor.repository.isKeyguardShowing()) ? false : true;
            ScreenRecordTileUserActionInteractor$showPrompt$dismissAction$1 screenRecordTileUserActionInteractor$showPrompt$dismissAction$1 = new ScreenRecordTileUserActionInteractor$showPrompt$dismissAction$1();
            screenRecordTileUserActionInteractor$showPrompt$dismissAction$1.$shouldAnimateFromExpandable = z;
            screenRecordTileUserActionInteractor$showPrompt$dismissAction$1.$expandable = expandable;
            screenRecordTileUserActionInteractor$showPrompt$dismissAction$1.$dialog = dialogCreateScreenRecordDialog;
            screenRecordTileUserActionInteractor$showPrompt$dismissAction$1.this$0 = screenRecordTileUserActionInteractor;
            screenRecordTileUserActionInteractor$showPrompt$dismissAction$1.$userId = identifier;
            VarHandle.storeStoreFence();
            screenRecordTileUserActionInteractor.keyguardDismissUtil.executeWhenUnlocked(screenRecordTileUserActionInteractor$showPrompt$dismissAction$1, false, true);
        }
        return Unit.INSTANCE;
    }
}
