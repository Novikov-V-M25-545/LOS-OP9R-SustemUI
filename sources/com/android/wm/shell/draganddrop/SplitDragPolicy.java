package com.android.wm.shell.draganddrop;

import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ClipDescription;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.util.Slog;
import android.window.WindowContainerToken;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class SplitDragPolicy {
    public final Context mContext;
    public final Starter mFullscreenStarter;
    public InstanceId mLoggerSessionId;
    public DragSession mSession;
    public final SplitScreenController mSplitScreen;
    public final SplitScreenController mSplitscreenStarter;
    public final ArrayList mTargets = new ArrayList();
    public final RectF mDisallowHitRegion = new RectF();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultStarter implements Starter {
        public Context mContext;

        @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
        public final void startIntent(PendingIntent pendingIntent, int i, Intent intent, int i2, Bundle bundle, WindowContainerToken windowContainerToken, int i3) {
            if (windowContainerToken != null && ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -9147733928334905053L, 0, null);
            }
            try {
                pendingIntent.send(this.mContext, 0, null, null, null, null, bundle);
            } catch (PendingIntent.CanceledException e) {
                Slog.e("SplitDragPolicy", "Failed to launch activity", e);
            }
        }

        @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
        public final void startShortcut(String str, String str2, int i, Bundle bundle, UserHandle userHandle) {
            try {
                ((LauncherApps) this.mContext.getSystemService(LauncherApps.class)).startShortcut(str, str2, null, bundle, userHandle);
            } catch (ActivityNotFoundException e) {
                Slog.e("SplitDragPolicy", "Failed to launch shortcut", e);
            }
        }

        @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
        public final void startTask(int i, int i2, Bundle bundle, WindowContainerToken windowContainerToken) {
            if (windowContainerToken != null && ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -9147733928334905053L, 0, null);
            }
            try {
                ActivityTaskManager.getService().startActivityFromRecents(i, bundle);
            } catch (RemoteException e) {
                Slog.e("SplitDragPolicy", "Failed to launch task", e);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Starter {
        void startIntent(PendingIntent pendingIntent, int i, Intent intent, int i2, Bundle bundle, WindowContainerToken windowContainerToken, int i3);

        void startShortcut(String str, String str2, int i, Bundle bundle, UserHandle userHandle);

        void startTask(int i, int i2, Bundle bundle, WindowContainerToken windowContainerToken);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Target {
        public final Rect drawRegion;
        public final Rect hitRegion;
        public final int index;
        public final int type;

        public Target(int i, Rect rect, Rect rect2, int i2) {
            this.type = i;
            this.hitRegion = rect;
            this.drawRegion = rect2;
            this.index = i2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Target {type=");
            sb.append(this.type);
            sb.append(" hit=");
            sb.append(this.hitRegion);
            sb.append(" draw=");
            sb.append(this.drawRegion);
            sb.append(" index=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, this.index, "}");
        }
    }

    public SplitDragPolicy(Context context, SplitScreenController splitScreenController, Starter starter, DragZoneAnimator dragZoneAnimator) {
        new HashMap();
        this.mContext = context;
        this.mSplitScreen = splitScreenController;
        this.mFullscreenStarter = starter;
        this.mSplitscreenStarter = splitScreenController;
    }

    public void onDropped(Target target, WindowContainerToken windowContainerToken) {
        int i;
        SplitScreenController splitScreenController;
        if (target != null) {
            int i2 = target.type;
            if (this.mTargets.contains(target)) {
                int i3 = (i2 == 2 || i2 == 1) ? 1 : 0;
                if (i2 == 0 || (splitScreenController = this.mSplitScreen) == null) {
                    i = -1;
                } else {
                    int i4 = i3 ^ 1;
                    splitScreenController.onDroppedToSplit(i4, this.mLoggerSessionId);
                    i = i4;
                }
                Starter starter = i2 == 0 ? this.mFullscreenStarter : this.mSplitscreenStarter;
                DragSession dragSession = this.mSession;
                if (dragSession.appData == null) {
                    int i5 = target.index;
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -4103711109691327801L, 1, Long.valueOf(i));
                    }
                    ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                    activityOptionsMakeBasic.setDisallowEnterPictureInPictureWhileLaunching(true);
                    activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(2);
                    activityOptionsMakeBasic.setPendingIntentLaunchFlags(402653184);
                    Bundle bundle = activityOptionsMakeBasic.toBundle();
                    PendingIntent pendingIntent = dragSession.launchableIntent;
                    starter.startIntent(pendingIntent, pendingIntent.getCreatorUserHandle().getIdentifier(), null, i, bundle, windowContainerToken, i5);
                    return;
                }
                int i6 = target.index;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -5327264486262687867L, 5, Long.valueOf(i), Long.valueOf(i6));
                }
                ClipDescription description = dragSession.mInitialDragData.getDescription();
                boolean zHasMimeType = description.hasMimeType("application/vnd.android.task");
                boolean zHasMimeType2 = description.hasMimeType("application/vnd.android.shortcut");
                ActivityOptions activityOptionsMakeBasic2 = ActivityOptions.makeBasic();
                activityOptionsMakeBasic2.setDisallowEnterPictureInPictureWhileLaunching(true);
                activityOptionsMakeBasic2.setPendingIntentBackgroundActivityStartMode(3);
                Bundle bundle2 = activityOptionsMakeBasic2.toBundle();
                if (dragSession.appData.hasExtra("android.intent.extra.ACTIVITY_OPTIONS")) {
                    bundle2.putAll(dragSession.appData.getBundleExtra("android.intent.extra.ACTIVITY_OPTIONS"));
                }
                UserHandle userHandle = (UserHandle) dragSession.appData.getParcelableExtra("android.intent.extra.USER");
                if (zHasMimeType) {
                    starter.startTask(dragSession.appData.getIntExtra("android.intent.extra.TASK_ID", -1), i, bundle2, windowContainerToken);
                    return;
                }
                if (zHasMimeType2) {
                    if (windowContainerToken != null && ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 1109347913185901988L, 0, null);
                    }
                    starter.startShortcut(dragSession.appData.getStringExtra("android.intent.extra.PACKAGE_NAME"), dragSession.appData.getStringExtra("android.intent.extra.shortcut.ID"), i, bundle2, userHandle);
                    return;
                }
                int i7 = i;
                PendingIntent pendingIntent2 = (PendingIntent) dragSession.appData.getParcelableExtra("android.intent.extra.PENDING_INTENT");
                if (Build.IS_DEBUGGABLE && !userHandle.equals(pendingIntent2.getCreatorUserHandle())) {
                    Log.e("SplitDragPolicy", "Expected app intent's EXTRA_USER to match pending intent user");
                }
                starter.startIntent(pendingIntent2, userHandle.getIdentifier(), null, i7, bundle2, windowContainerToken, i6);
            }
        }
    }
}
