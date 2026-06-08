package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.content.Context;
import android.view.View;
import android.view.ViewRootImpl;
import com.android.internal.logging.InstanceId;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LogBuffer f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ StatusBarChipsUiEventLogger f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ InstanceId f$4;
    public /* synthetic */ DialogCuj f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ DialogTransitionAnimator f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewRootImpl viewRoot;
        View view;
        LogBuffer logBuffer = this.f$0;
        String str = this.f$1;
        StatusBarChipsUiEventLogger statusBarChipsUiEventLogger = this.f$2;
        String str2 = this.f$3;
        InstanceId instanceId = this.f$4;
        DialogCuj dialogCuj = this.f$5;
        Function1 function1 = this.f$6;
        DialogTransitionAnimator dialogTransitionAnimator = this.f$7;
        Context context = null;
        logBuffer.commit(logBuffer.obtain(str, LogLevel.INFO, new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3(0), null));
        statusBarChipsUiEventLogger.logChipTapToShow(instanceId, str2);
        DialogTransitionAnimator.Controller controllerDialogTransitionController = ((Expandable) obj).dialogTransitionController(dialogCuj);
        if (controllerDialogTransitionController != null && (viewRoot = controllerDialogTransitionController.getViewRoot()) != null && (view = viewRoot.getView()) != null) {
            context = view.getContext();
        }
        if (context != null) {
            SystemUIDialog systemUIDialogCreateDialog = ((SystemUIDialog.Delegate) function1.invoke(context)).createDialog();
            TransitionAnimator.Timings timings = DialogTransitionAnimator.TIMINGS;
            dialogTransitionAnimator.show(systemUIDialogCreateDialog, controllerDialogTransitionController, false);
        }
        return Unit.INSTANCE;
    }
}
