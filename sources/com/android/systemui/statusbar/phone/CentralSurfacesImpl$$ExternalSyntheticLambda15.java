package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.data.model.StatusBarMode;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda1;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda15 implements Consumer {
    public /* synthetic */ CentralSurfacesImpl f$0;
    public /* synthetic */ StatusBarMode f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        StatusBarMode statusBarMode = this.f$1;
        Bubbles bubbles = (Bubbles) obj;
        boolean z = (statusBarMode == StatusBarMode.LIGHTS_OUT || statusBarMode == StatusBarMode.LIGHTS_OUT_TRANSPARENT || centralSurfacesImpl.mStatusBarWindowState == 2) ? false : true;
        BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) bubbles;
        ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
        BubbleController$BubblesImpl$$ExternalSyntheticLambda1 bubbleController$BubblesImpl$$ExternalSyntheticLambda1 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda1(1);
        bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$0 = bubblesImpl;
        bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda1);
    }
}
