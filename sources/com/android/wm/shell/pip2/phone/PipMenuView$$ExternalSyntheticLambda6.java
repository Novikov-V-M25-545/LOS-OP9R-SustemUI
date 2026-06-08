package com.android.wm.shell.pip2.phone;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.view.View;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipMenuView$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public /* synthetic */ PipMenuView f$0;
    public /* synthetic */ RemoteAction f$1;
    public /* synthetic */ boolean f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PipMenuView pipMenuView = this.f$0;
        RemoteAction remoteAction = this.f$1;
        boolean z = this.f$2;
        pipMenuView.getClass();
        try {
            remoteAction.getActionIntent().send();
        } catch (PendingIntent.CanceledException e) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3826937522772820080L, 0, "PipMenuView", String.valueOf(e));
            }
        }
        if (z) {
            pipMenuView.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_CUSTOM_CLOSE);
            pipMenuView.mAllowTouches = false;
            ShellExecutor shellExecutor = pipMenuView.mMainExecutor;
            PipMenuView$$ExternalSyntheticLambda0 pipMenuView$$ExternalSyntheticLambda0 = new PipMenuView$$ExternalSyntheticLambda0(2);
            pipMenuView$$ExternalSyntheticLambda0.f$0 = pipMenuView;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).executeDelayed(pipMenuView$$ExternalSyntheticLambda0, pipMenuView.mPipForceCloseDelay);
        }
    }
}
