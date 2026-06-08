package com.android.systemui.qs.tiles.impl.saver.domain.interactor;

import android.content.SharedPreferences;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.saver.domain.DataSaverDialogDelegate;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DataSaverTileUserActionInteractor$handleInput$2$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ QSTileInput $this_with;
    int label;
    final /* synthetic */ DataSaverTileUserActionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataSaverTileUserActionInteractor$handleInput$2$2(DataSaverTileUserActionInteractor dataSaverTileUserActionInteractor, QSTileInput qSTileInput, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dataSaverTileUserActionInteractor;
        this.$this_with = qSTileInput;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DataSaverTileUserActionInteractor$handleInput$2$2(this.this$0, this.$this_with, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DataSaverTileUserActionInteractor$handleInput$2$2 dataSaverTileUserActionInteractor$handleInput$2$2 = (DataSaverTileUserActionInteractor$handleInput$2$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        dataSaverTileUserActionInteractor$handleInput$2$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DialogTransitionAnimator.Controller controllerM;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        DataSaverTileUserActionInteractor dataSaverTileUserActionInteractor = this.this$0;
        SystemUIDialog.Factory factory = dataSaverTileUserActionInteractor.systemUIDialogFactory;
        ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl = dataSaverTileUserActionInteractor.contextInteractor;
        CoroutineContext coroutineContext = dataSaverTileUserActionInteractor.backgroundContext;
        DataSaverControllerImpl dataSaverControllerImpl = dataSaverTileUserActionInteractor.dataSaverController;
        SharedPreferences sharedPreferences = dataSaverTileUserActionInteractor.sharedPreferences;
        DataSaverDialogDelegate dataSaverDialogDelegate = new DataSaverDialogDelegate();
        dataSaverDialogDelegate.sysuiDialogFactory = factory;
        dataSaverDialogDelegate.contextInteractor = shadeDialogContextInteractorImpl;
        dataSaverDialogDelegate.backgroundContext = coroutineContext;
        dataSaverDialogDelegate.dataSaverController = dataSaverControllerImpl;
        dataSaverDialogDelegate.sharedPreferences = sharedPreferences;
        VarHandle.storeStoreFence();
        SystemUIDialog systemUIDialogCreate = factory.create(shadeDialogContextInteractorImpl.getContext(), dataSaverDialogDelegate);
        Expandable expandable = ((QSTileUserAction.Click) this.$this_with.action).expandable;
        if (expandable == null || (controllerM = ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "start_data_saver", expandable)) == null) {
            systemUIDialogCreate.show();
        } else {
            DialogTransitionAnimator dialogTransitionAnimator = this.this$0.dialogTransitionAnimator;
            TransitionAnimator.Timings timings = DialogTransitionAnimator.TIMINGS;
            dialogTransitionAnimator.show(systemUIDialogCreate, controllerM, false);
        }
        return Unit.INSTANCE;
    }
}
