package com.android.wm.shell.sysui;

import android.app.ActivityManager;
import android.content.Context;
import android.os.UserHandle;
import android.view.SurfaceControlRegistry;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShellController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ShellController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ShellController shellController = (ShellController) obj;
                ShellCommandHandler shellCommandHandler = shellController.mShellCommandHandler;
                shellCommandHandler.addCommandCallback("dump", shellController.mDumpCommandHandler, shellController);
                ShellController$$ExternalSyntheticLambda0 shellController$$ExternalSyntheticLambda0 = new ShellController$$ExternalSyntheticLambda0(1);
                shellController$$ExternalSyntheticLambda0.f$0 = shellController;
                VarHandle.storeStoreFence();
                shellCommandHandler.addDumpCallback(shellController$$ExternalSyntheticLambda0, shellController);
                shellController.mDisplayInsetsController.addInsetsChangedListener(shellController.mContext.getDisplayId(), shellController.mInsetsChangeListener);
                int currentUser = ActivityManager.getCurrentUser();
                Context context = shellController.mUserContext;
                shellController.updateCurrentUser(currentUser, (context == null || context.getUserId() != currentUser) ? shellController.mContext.createContextAsUser(UserHandle.of(currentUser), 0) : shellController.mUserContext);
                List profiles = shellController.mUserManager.getProfiles(currentUser);
                if (Objects.equals(shellController.mProfiles, profiles)) {
                    return;
                }
                shellController.mProfiles = profiles;
                return;
            case 1:
                ((ShellController) obj).mContext.getDisplayId();
                throw null;
            case 2:
                ((ShellController) obj).mContext.getDisplayId();
                throw null;
            case 3:
                ShellController shellController2 = (ShellController) obj;
                SurfaceControlRegistry.createProcessInstance(shellController2.mContext);
                shellController2.mShellInit.init();
                return;
            default:
                ((ShellController.ShellInterfaceImpl) obj).this$0.onKeyguardDismissAnimationFinished();
                return;
        }
    }
}
