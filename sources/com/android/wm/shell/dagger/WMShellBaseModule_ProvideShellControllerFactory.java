package com.android.wm.shell.dagger;

import android.app.ActivityManager;
import android.content.Context;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.ArrayMap;
import android.view.InsetsState;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellController$$ExternalSyntheticLambda2;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideShellControllerFactory implements Provider {
    public static ShellController provideShellController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, DisplayInsetsController displayInsetsController, UserManager userManager, ShellExecutor shellExecutor) {
        ShellController shellController = new ShellController();
        ShellController.ShellInterfaceImpl shellInterfaceImpl = new ShellController.ShellInterfaceImpl();
        shellInterfaceImpl.this$0 = shellController;
        VarHandle.storeStoreFence();
        shellController.mImpl = shellInterfaceImpl;
        shellController.mConfigChangeListeners = new CopyOnWriteArrayList();
        shellController.mKeyguardChangeListeners = new CopyOnWriteArrayList();
        shellController.mUserChangeListeners = new CopyOnWriteArrayList();
        shellController.mDisplayImeChangeListeners = new ConcurrentHashMap();
        shellController.mExternalInterfaceSuppliers = new ArrayMap();
        shellController.mExternalInterfaces = new ArrayMap();
        ShellController.AnonymousClass1 anonymousClass1 = new ShellController.AnonymousClass1();
        anonymousClass1.this$0 = shellController;
        anonymousClass1.mInsetsState = new InsetsState();
        VarHandle.storeStoreFence();
        shellController.mInsetsChangeListener = anonymousClass1;
        ShellController.AnonymousClass2 anonymousClass2 = new ShellController.AnonymousClass2();
        anonymousClass2.this$0 = shellController;
        VarHandle.storeStoreFence();
        shellController.mDumpCommandHandler = anonymousClass2;
        shellController.mContext = context;
        shellController.mShellInit = shellInit;
        shellController.mShellCommandHandler = shellCommandHandler;
        shellController.mDisplayInsetsController = displayInsetsController;
        shellController.mUserManager = userManager;
        shellController.mMainExecutor = shellExecutor;
        ShellController$$ExternalSyntheticLambda2 shellController$$ExternalSyntheticLambda2 = new ShellController$$ExternalSyntheticLambda2(0);
        shellController$$ExternalSyntheticLambda2.f$0 = shellController;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(shellController$$ExternalSyntheticLambda2, shellController);
        int currentUser = ActivityManager.getCurrentUser();
        Context context2 = shellController.mUserContext;
        shellController.updateCurrentUser(currentUser, (context2 == null || context2.getUserId() != currentUser) ? context.createContextAsUser(UserHandle.of(currentUser), 0) : shellController.mUserContext);
        List profiles = userManager.getProfiles(currentUser);
        if (!Objects.equals(shellController.mProfiles, profiles)) {
            shellController.mProfiles = profiles;
        }
        VarHandle.storeStoreFence();
        return shellController;
    }
}
