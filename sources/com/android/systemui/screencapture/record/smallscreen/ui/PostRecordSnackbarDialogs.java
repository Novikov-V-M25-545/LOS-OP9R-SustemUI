package com.android.systemui.screencapture.record.smallscreen.ui;

import android.content.Context;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModelImpl;
import com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PostRecordSnackbarDialogs {
    public ActivityStarter activityStarter;
    public Context context;
    public SystemUIDialogFactory dialogFactory;
    public DrawableLoaderViewModelImpl drawableViewModel;

    public final void showSnackbar(SnackbarVisualsWithIcon snackbarVisualsWithIcon, PostRecordSnackbarDialogs$$ExternalSyntheticLambda0 postRecordSnackbarDialogs$$ExternalSyntheticLambda0, PostRecordSnackbarDialogs$$ExternalSyntheticLambda1 postRecordSnackbarDialogs$$ExternalSyntheticLambda1) {
        ActionHandler actionHandler = new ActionHandler();
        actionHandler.onActionPerformed = postRecordSnackbarDialogs$$ExternalSyntheticLambda0;
        actionHandler.onDismissed = postRecordSnackbarDialogs$$ExternalSyntheticLambda1;
        actionHandler.notified = new AtomicBoolean(false);
        VarHandle.storeStoreFence();
        SystemUIDialogFactory systemUIDialogFactory = this.dialogFactory;
        PostRecordSnackbarDialogs$$ExternalSyntheticLambda1 postRecordSnackbarDialogs$$ExternalSyntheticLambda12 = new PostRecordSnackbarDialogs$$ExternalSyntheticLambda1(1);
        postRecordSnackbarDialogs$$ExternalSyntheticLambda12.f$0 = actionHandler;
        VarHandle.storeStoreFence();
        SnackbarDialogDelegate snackbarDialogDelegate = new SnackbarDialogDelegate();
        snackbarDialogDelegate.onDismissed = postRecordSnackbarDialogs$$ExternalSyntheticLambda12;
        VarHandle.storeStoreFence();
        PostRecordSnackbarDialogs$$ExternalSyntheticLambda3 postRecordSnackbarDialogs$$ExternalSyntheticLambda3 = new PostRecordSnackbarDialogs$$ExternalSyntheticLambda3();
        postRecordSnackbarDialogs$$ExternalSyntheticLambda3.f$0 = snackbarVisualsWithIcon;
        postRecordSnackbarDialogs$$ExternalSyntheticLambda3.f$1 = postRecordSnackbarDialogs$$ExternalSyntheticLambda0;
        postRecordSnackbarDialogs$$ExternalSyntheticLambda3.f$2 = actionHandler;
        postRecordSnackbarDialogs$$ExternalSyntheticLambda3.f$3 = this;
        VarHandle.storeStoreFence();
        SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, null, R.style.ScreenCapture_PostRecord_SnackbarDialog, null, snackbarDialogDelegate, ComposableLambdaKt.composableLambdaInstance(1892378889, true, postRecordSnackbarDialogs$$ExternalSyntheticLambda3), 13).show();
    }
}
