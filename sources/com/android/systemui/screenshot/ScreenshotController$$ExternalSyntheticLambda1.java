package com.android.systemui.screenshot;

import android.os.UserHandle;
import android.util.Log;
import android.view.ScrollCaptureResponse;
import androidx.appcompat.content.res.AppCompatResources;
import com.android.systemui.screenshot.ScreenshotActionsController;
import com.android.systemui.screenshot.ui.viewmodel.ActionButtonAppearance;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenshotController$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ScreenshotController f$0;
    public /* synthetic */ UUID f$1;
    public /* synthetic */ UserHandle f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DefaultScreenshotActionsProvider defaultScreenshotActionsProvider;
        ScreenshotController screenshotController = this.f$0;
        UUID uuid = this.f$1;
        UserHandle userHandle = this.f$2;
        ScrollCaptureResponse scrollCaptureResponse = (ScrollCaptureResponse) obj;
        Log.i("Screenshot", "Scroll capture response: " + scrollCaptureResponse);
        screenshotController.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_IMPRESSION, 0, scrollCaptureResponse.getPackageName());
        ScreenshotActionsController screenshotActionsController = screenshotController.actionsController;
        ScreenshotController$onScrollButtonClicked$1 screenshotController$onScrollButtonClicked$1 = new ScreenshotController$onScrollButtonClicked$1(1);
        screenshotController$onScrollButtonClicked$1.this$0 = screenshotController;
        screenshotController$onScrollButtonClicked$1.$owner = userHandle;
        screenshotController$onScrollButtonClicked$1.$response = scrollCaptureResponse;
        VarHandle.storeStoreFence();
        if (uuid.equals(screenshotActionsController.currentScreenshotId) && (defaultScreenshotActionsProvider = (DefaultScreenshotActionsProvider) screenshotActionsController.actionProviders.get(uuid)) != null) {
            defaultScreenshotActionsProvider.onScrollClick = screenshotController$onScrollButtonClicked$1;
            if (!defaultScreenshotActionsProvider.addedScrollChip) {
                ScreenshotActionsController.ActionsCallback actionsCallback = defaultScreenshotActionsProvider.actionsCallback;
                ActionButtonAppearance actionButtonAppearance = new ActionButtonAppearance(AppCompatResources.getDrawable(R.drawable.ic_screenshot_scroll, defaultScreenshotActionsProvider.context), null, defaultScreenshotActionsProvider.context.getResources().getString(R.string.screenshot_scroll_label), false, 24);
                DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0 defaultScreenshotActionsProvider$$ExternalSyntheticLambda0 = new DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0(4);
                defaultScreenshotActionsProvider$$ExternalSyntheticLambda0.f$0 = defaultScreenshotActionsProvider;
                VarHandle.storeStoreFence();
                actionsCallback.provideActionButton(actionButtonAppearance, defaultScreenshotActionsProvider$$ExternalSyntheticLambda0);
                defaultScreenshotActionsProvider.addedScrollChip = true;
            }
        }
        return Unit.INSTANCE;
    }
}
