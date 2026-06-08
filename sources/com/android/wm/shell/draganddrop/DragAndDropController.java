package com.android.wm.shell.draganddrop;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.app.StatusBarManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.HardwareRenderer;
import android.graphics.Insets;
import android.graphics.Point;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Slog;
import android.util.SparseArray;
import android.view.DragEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.bar.DragToBubbleController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.draganddrop.GlobalDragListener;
import com.android.wm.shell.draganddrop.SplitDragPolicy;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragAndDropController implements RemoteCallable, DisplayController.OnDisplaysChangedListener, ShellTaskOrganizer.TaskVanishedListener, View.OnDragListener, ComponentCallbacks2 {
    public Context mContext;
    public DesktopState mDesktopState;
    public DisplayController mDisplayController;
    public SparseArray mDisplayDropTargets;
    public Lazy mDragToBubbleController;
    public GlobalDragListener mGlobalDragListener;
    public IconProvider mIconProvider;
    public ArrayList mListeners;
    public DragAndDropEventLogger mLogger;
    public ShellExecutor mMainExecutor;
    public ShellCommandHandler mShellCommandHandler;
    public ShellController mShellController;
    public ShellTaskOrganizer mShellTaskOrganizer;
    public SplitScreenController mSplitScreen;
    public Transitions mTransitions;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PerDisplay implements HardwareRenderer.FrameDrawingCallback {
        public int activeDragCount;
        public Context context;
        public int displayId;
        public DragLayoutProvider dragLayout;
        public DragSession dragSession;
        public boolean hasDrawn;
        public boolean isHandlingDrag;
        public FrameLayout rootView;
        public WindowManager wm;

        public final void onFrameDraw(long j) {
            this.hasDrawn = true;
        }
    }

    public static void setDropTargetWindowVisibility(PerDisplay perDisplay, int i) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 2483469667165484778L, 5, Long.valueOf(perDisplay.displayId), Long.valueOf(i));
        }
        perDisplay.rootView.setVisibility(i);
        if (i != 0) {
            perDisplay.hasDrawn = false;
            return;
        }
        perDisplay.rootView.requestApplyInsets();
        if (perDisplay.hasDrawn || perDisplay.rootView.getViewRootImpl() == null) {
            return;
        }
        perDisplay.rootView.getViewRootImpl().registerRtFrameCallback(perDisplay);
    }

    public void addDisplayDropTarget(int i, Context context, WindowManager windowManager, FrameLayout frameLayout, DragLayoutProvider dragLayoutProvider) {
        SparseArray sparseArray = this.mDisplayDropTargets;
        PerDisplay perDisplay = new PerDisplay();
        perDisplay.displayId = i;
        perDisplay.context = context;
        perDisplay.wm = windowManager;
        perDisplay.rootView = frameLayout;
        perDisplay.dragLayout = dragLayoutProvider;
        VarHandle.storeStoreFence();
        sparseArray.put(i, perDisplay);
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public final boolean notifyListeners(Function function) {
        for (int i = 0; i < this.mListeners.size(); i++) {
            if (((Boolean) function.apply((DragAndDropListener) this.mListeners.get(i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        DragAndDropController$$ExternalSyntheticLambda2 dragAndDropController$$ExternalSyntheticLambda2 = new DragAndDropController$$ExternalSyntheticLambda2(2);
        dragAndDropController$$ExternalSyntheticLambda2.f$0 = this;
        dragAndDropController$$ExternalSyntheticLambda2.f$1 = configuration;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(dragAndDropController$$ExternalSyntheticLambda2);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayAdded(int i) {
        DragToBubbleController dragToBubbleController;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        int i2 = 0;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 2150044987932031977L, 1, Long.valueOf(i));
        }
        if (i != 0) {
            return;
        }
        Context contextCreateWindowContext = this.mDisplayController.getDisplayContext(i).createWindowContext(2038, null);
        WindowManager windowManager = (WindowManager) contextCreateWindowContext.getSystemService(WindowManager.class);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 16777224, -3);
        layoutParams.privateFlags |= -2147483568;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.setTitle("ShellDropTarget");
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(contextCreateWindowContext).inflate(R.layout.global_drop_target, (ViewGroup) null);
        frameLayout.setOnDragListener(this);
        frameLayout.setVisibility(4);
        if (contextCreateWindowContext.getDisplayId() == i) {
            dragToBubbleController = (DragToBubbleController) this.mDragToBubbleController.get();
            frameLayout.addView(dragToBubbleController.containerView);
        } else {
            dragToBubbleController = null;
        }
        SplitScreenController splitScreenController = this.mSplitScreen;
        IconProvider iconProvider = this.mIconProvider;
        DragLayout dragLayout = new DragLayout(contextCreateWindowContext);
        Configuration configuration = new Configuration();
        dragLayout.mLastConfiguration = configuration;
        dragLayout.mCurrentTarget = null;
        dragLayout.mIsOverBubblesDropZone = false;
        dragLayout.mInsets = Insets.NONE;
        dragLayout.mLastPosition = new Point();
        dragLayout.mTargetDropMap = new HashMap();
        dragLayout.mSplitScreenController = splitScreenController;
        dragLayout.mIconProvider = iconProvider;
        dragLayout.mDragToBubbleController = dragToBubbleController;
        SplitDragPolicy.DefaultStarter defaultStarter = new SplitDragPolicy.DefaultStarter();
        defaultStarter.mContext = contextCreateWindowContext;
        VarHandle.storeStoreFence();
        dragLayout.mPolicy = new SplitDragPolicy(contextCreateWindowContext, splitScreenController, defaultStarter, dragLayout);
        dragLayout.mStatusBarManager = (StatusBarManager) contextCreateWindowContext.getSystemService(StatusBarManager.class);
        configuration.setTo(contextCreateWindowContext.getResources().getConfiguration());
        Resources resources = contextCreateWindowContext.getResources();
        dragLayout.mDisplayMargin = resources.getDimensionPixelSize(R.dimen.drop_layout_display_margin);
        dragLayout.mDividerSize = resources.getDimensionPixelSize(R.dimen.split_divider_bar_width);
        dragLayout.mLaunchIntentEdgeMargin = resources.getDimensionPixelSize(R.dimen.drag_launchable_intent_edge_margin);
        dragLayout.setLayoutDirection(0);
        DropZoneView dropZoneView = new DropZoneView(contextCreateWindowContext);
        dragLayout.mDropZoneView1 = dropZoneView;
        DropZoneView dropZoneView2 = new DropZoneView(contextCreateWindowContext);
        dragLayout.mDropZoneView2 = dropZoneView2;
        dragLayout.addView(dropZoneView, new LinearLayout.LayoutParams(-1, -1));
        dragLayout.addView(dropZoneView2, new LinearLayout.LayoutParams(-1, -1));
        ((LinearLayout.LayoutParams) dropZoneView.getLayoutParams()).weight = 1.0f;
        ((LinearLayout.LayoutParams) dropZoneView2.getLayoutParams()).weight = 1.0f;
        boolean z = contextCreateWindowContext.getResources().getBoolean(android.R.bool.config_lockUiMode);
        dragLayout.mAllowLeftRightSplitInPortrait = z;
        DragSession dragSession = dragLayout.mSession;
        if (dragSession != null && (runningTaskInfo = dragSession.runningTaskInfo) != null) {
            i2 = runningTaskInfo.displayId;
        }
        boolean zIsLeftRightSplit = SplitScreenUtils.isLeftRightSplit(i2, dragLayout.getResources().getConfiguration(), z);
        dragLayout.mIsLeftRightSplit = zIsLeftRightSplit;
        dragLayout.setOrientation(!zIsLeftRightSplit ? 1 : 0);
        dragLayout.updateContainerMargins(dragLayout.mIsLeftRightSplit);
        VarHandle.storeStoreFence();
        frameLayout.addView(dragLayout, new ViewGroup.LayoutParams(-1, -1));
        try {
            windowManager.addView(frameLayout, layoutParams);
            addDisplayDropTarget(i, contextCreateWindowContext, windowManager, frameLayout, dragLayout);
            contextCreateWindowContext.registerComponentCallbacks(this);
        } catch (WindowManager.InvalidDisplayException unused) {
            Slog.w("DragAndDropController", "Unable to add view for display id: " + i);
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -1937012838822497354L, 1, Long.valueOf(i));
        }
        PerDisplay perDisplay = (PerDisplay) this.mDisplayDropTargets.get(i);
        if (perDisplay == null) {
            return;
        }
        perDisplay.rootView.requestApplyInsets();
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayRemoved(int i) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 5861505718780965768L, 1, Long.valueOf(i));
        }
        PerDisplay perDisplay = (PerDisplay) this.mDisplayDropTargets.get(i);
        if (perDisplay == null) {
            return;
        }
        perDisplay.context.unregisterComponentCallbacks(this);
        perDisplay.wm.removeViewImmediate(perDisplay.rootView);
        this.mDisplayDropTargets.remove(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fa  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r5v21 */
    @Override // android.view.View.OnDragListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onDrag(android.view.View r18, android.view.DragEvent r19) {
        /*
            Method dump skipped, instruction units count: 1130
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.draganddrop.DragAndDropController.onDrag(android.view.View, android.view.DragEvent):boolean");
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        PerDisplay perDisplay;
        if (runningTaskInfo.baseIntent == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.mDisplayDropTargets.size()) {
                perDisplay = null;
                break;
            }
            perDisplay = (PerDisplay) this.mDisplayDropTargets.valueAt(i);
            if (perDisplay.isHandlingDrag) {
                break;
            } else {
                i++;
            }
        }
        if (perDisplay == null || perDisplay.activeDragCount <= 0 || !perDisplay.isHandlingDrag) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -3119176285175531349L, 1, Long.valueOf(runningTaskInfo.taskId), String.valueOf(runningTaskInfo.baseIntent.getComponent()));
        }
        perDisplay.dragSession.updateRunningTask();
        ((DragLayout) perDisplay.dragLayout).updateSession(perDisplay.dragSession);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface DragAndDropListener {
        default boolean onUnhandledDrag(PendingIntent pendingIntent, int i, DragEvent dragEvent, GlobalDragListener.AnonymousClass1 anonymousClass1) {
            return false;
        }

        default void onConfigurationChanged() {
        }

        default void onDragEnded() {
        }

        default void onDragStarted() {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IDragAndDropImpl extends Binder implements ExternalInterfaceBinder, IInterface {
        public DragAndDropController mController;

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public final void invalidate() {
            this.mController = null;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.wm.shell.draganddrop.IDragAndDrop");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.wm.shell.draganddrop.IDragAndDrop");
                return true;
            }
            if (i != 2) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            boolean[] zArr = new boolean[1];
            DragAndDropController dragAndDropController = this.mController;
            DragAndDropController$IDragAndDropImpl$$ExternalSyntheticLambda0 dragAndDropController$IDragAndDropImpl$$ExternalSyntheticLambda0 = new DragAndDropController$IDragAndDropImpl$$ExternalSyntheticLambda0();
            dragAndDropController$IDragAndDropImpl$$ExternalSyntheticLambda0.f$0 = zArr;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(dragAndDropController, "isReadyToHandleDrag", dragAndDropController$IDragAndDropImpl$$ExternalSyntheticLambda0, true);
            boolean z = zArr[0];
            parcel2.writeNoException();
            parcel2.writeBoolean(z);
            return true;
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder, android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
    }
}
