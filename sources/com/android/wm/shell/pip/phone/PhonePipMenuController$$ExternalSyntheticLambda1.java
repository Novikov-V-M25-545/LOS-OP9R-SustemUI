package com.android.wm.shell.pip.phone;

import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip.phone.PipTouchHandler;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhonePipMenuController$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ int f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f$0;
        PipTouchHandler pipTouchHandler = ((PipTouchHandler.PipMenuListener) obj).this$0;
        PipUiEventLogger pipUiEventLogger = pipTouchHandler.mPipUiEventLogger;
        pipTouchHandler.mMenuState = i;
        pipTouchHandler.updateMovementBounds();
        pipTouchHandler.onRegistrationChanged(i == 0);
        if (i == 0) {
            pipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_HIDE_MENU);
        } else if (i == 1) {
            pipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_SHOW_MENU);
        }
    }
}
