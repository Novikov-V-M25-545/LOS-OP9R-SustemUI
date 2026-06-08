package com.android.wm.shell.appzoomout;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Slog;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellInit;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class AppZoomOutController implements RemoteCallable, ShellTaskOrganizer.FocusListener, DisplayChangeController.OnDisplayChangingListener {
    public final AppZoomOutDisplayAreaOrganizer mAppDisplayAreaOrganizer;
    public final Context mContext;
    public final DisplayController mDisplayController;
    public final AnonymousClass1 mDisplaysChangedListener;
    public final AppZoomOutImpl mImpl;
    public final ShellExecutor mMainExecutor;
    public final ShellTaskOrganizer mTaskOrganizer;
    public final TopLevelZoomOutDisplayAreaOrganizer mTopLevelDisplayAreaOrganizer;

    /* JADX INFO: renamed from: com.android.wm.shell.appzoomout.AppZoomOutController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisplayController.OnDisplaysChangedListener {
        public /* synthetic */ AppZoomOutController this$0;

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayAdded(int i) {
            if (i != 0) {
                return;
            }
            this.this$0.updateDisplayLayout(i);
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
            if (i != 0) {
                return;
            }
            this.this$0.updateDisplayLayout(i);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppZoomOutImpl {
        public /* synthetic */ AppZoomOutController this$0;
    }

    public AppZoomOutController(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, AppZoomOutDisplayAreaOrganizer appZoomOutDisplayAreaOrganizer, TopLevelZoomOutDisplayAreaOrganizer topLevelZoomOutDisplayAreaOrganizer, ShellExecutor shellExecutor) {
        AppZoomOutImpl appZoomOutImpl = new AppZoomOutImpl();
        appZoomOutImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.mImpl = appZoomOutImpl;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplaysChangedListener = anonymousClass1;
        this.mContext = context;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mDisplayController = displayController;
        this.mAppDisplayAreaOrganizer = appZoomOutDisplayAreaOrganizer;
        this.mTopLevelDisplayAreaOrganizer = topLevelZoomOutDisplayAreaOrganizer;
        this.mMainExecutor = shellExecutor;
        AppZoomOutController$$ExternalSyntheticLambda0 appZoomOutController$$ExternalSyntheticLambda0 = new AppZoomOutController$$ExternalSyntheticLambda0();
        appZoomOutController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(appZoomOutController$$ExternalSyntheticLambda0, this);
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public final void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (i3 != -1) {
            Context context = this.mContext;
            DisplayLayout displayLayout = this.mAppDisplayAreaOrganizer.mDisplayLayout;
            if (displayLayout.mRotation != i3) {
                displayLayout.rotateTo(i3, context.getResources());
            }
            Context context2 = this.mContext;
            DisplayLayout displayLayout2 = this.mTopLevelDisplayAreaOrganizer.mDisplayLayout;
            if (displayLayout2.mRotation == i3) {
                return;
            }
            displayLayout2.rotateTo(i3, context2.getResources());
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.FocusListener
    public final void onFocusTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo != null && runningTaskInfo.getActivityType() == 2) {
            boolean z = runningTaskInfo.isFocused;
            AppZoomOutDisplayAreaOrganizer appZoomOutDisplayAreaOrganizer = this.mAppDisplayAreaOrganizer;
            Boolean bool = appZoomOutDisplayAreaOrganizer.mIsHomeTaskFocused;
            if (bool == null || bool.booleanValue() != z) {
                appZoomOutDisplayAreaOrganizer.mIsHomeTaskFocused = Boolean.valueOf(z);
                appZoomOutDisplayAreaOrganizer.apply();
            }
        }
    }

    public final void updateDisplayLayout(int i) {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
        if (displayLayout == null) {
            Slog.w("AppZoomOutController", "Failed to get new DisplayLayout.");
            return;
        }
        this.mAppDisplayAreaOrganizer.mDisplayLayout.set(displayLayout);
        TopLevelZoomOutDisplayAreaOrganizer topLevelZoomOutDisplayAreaOrganizer = this.mTopLevelDisplayAreaOrganizer;
        topLevelZoomOutDisplayAreaOrganizer.mDisplayLayout.set(displayLayout);
        topLevelZoomOutDisplayAreaOrganizer.cornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(topLevelZoomOutDisplayAreaOrganizer.context);
    }
}
