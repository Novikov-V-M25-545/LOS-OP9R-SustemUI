package com.android.systemui.screenshot;

import android.content.Context;
import android.net.Uri;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.screenshot.ScreenshotActionsController;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultScreenshotActionsProvider {
    public ActionExecutor actionExecutor;
    public ActionIntentCreator actionIntentCreator;
    public ScreenshotActionsController.ActionsCallback actionsCallback;
    public boolean addedScrollChip;
    public CoroutineScope applicationScope;
    public Context context;
    public ScreenshotController$onScrollButtonClicked$1 onScrollClick;
    public SuspendLambda pendingAction;
    public ScreenshotData request;
    public ScreenshotSavedResult result;
    public UiEventLogger uiEventLogger;
    public Uri webUri;

    /* JADX WARN: Multi-variable type inference failed */
    public final void onDeferrableActionTapped(Function2 function2) {
        ScreenshotSavedResult screenshotSavedResult = this.result;
        if (screenshotSavedResult != null) {
            BuildersKt.launch$default(this.applicationScope, null, null, new DefaultScreenshotActionsProvider$onDeferrableActionTapped$1$1(function2, screenshotSavedResult, null), 3);
        } else {
            this.pendingAction = (SuspendLambda) function2;
        }
    }
}
