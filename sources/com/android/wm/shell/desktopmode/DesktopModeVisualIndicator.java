package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.Pair;
import android.view.Display;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import com.android.internal.policy.SystemBarUtils;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.VisualIndicatorViewContainer;
import com.android.wm.shell.shared.bubbles.BubbleDropTargetBoundsProvider;
import com.android.wm.shell.windowdecor.tiling.SnapEventHandler;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class DesktopModeVisualIndicator {
    public final Context mContext;
    public IndicatorType mCurrentType;
    public final DisplayController mDisplayController;
    public final DragStartState mDragStartState;
    public boolean mIsReleased = false;
    public final SnapEventHandler mSnapEventHandler;
    public final List mSortedRegions;
    public final ActivityManager.RunningTaskInfo mTaskInfo;
    public final boolean mUseSmallTabletRegions;
    public final VisualIndicatorViewContainer mVisualIndicatorViewContainer;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DragStartState {
        public static final /* synthetic */ DragStartState[] $VALUES;
        public static final DragStartState DRAGGED_INTENT;
        public static final DragStartState FROM_FREEFORM;
        public static final DragStartState FROM_FULLSCREEN;
        public static final DragStartState FROM_SPLIT;

        static {
            DragStartState dragStartState = new DragStartState("FROM_FREEFORM", 0);
            FROM_FREEFORM = dragStartState;
            DragStartState dragStartState2 = new DragStartState("FROM_SPLIT", 1);
            FROM_SPLIT = dragStartState2;
            DragStartState dragStartState3 = new DragStartState("FROM_FULLSCREEN", 2);
            FROM_FULLSCREEN = dragStartState3;
            DragStartState dragStartState4 = new DragStartState("DRAGGED_INTENT", 3);
            DRAGGED_INTENT = dragStartState4;
            $VALUES = new DragStartState[]{dragStartState, dragStartState2, dragStartState3, dragStartState4};
        }

        public static DragStartState getDragStartState(ActivityManager.RunningTaskInfo runningTaskInfo) {
            if (runningTaskInfo.getWindowingMode() == 1) {
                return FROM_FULLSCREEN;
            }
            if (runningTaskInfo.getWindowingMode() == 6) {
                return FROM_SPLIT;
            }
            if (runningTaskInfo.isFreeform()) {
                return FROM_FREEFORM;
            }
            return null;
        }

        public static DragStartState valueOf(String str) {
            return (DragStartState) Enum.valueOf(DragStartState.class, str);
        }

        public static DragStartState[] values() {
            return (DragStartState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IndicatorType {
        public static final /* synthetic */ IndicatorType[] $VALUES;
        public static final IndicatorType NO_INDICATOR;
        public static final IndicatorType TO_DESKTOP_INDICATOR;
        public static final IndicatorType TO_FULLSCREEN_INDICATOR;
        public static final IndicatorType TO_SPLIT_LEFT_INDICATOR;
        public static final IndicatorType TO_SPLIT_RIGHT_INDICATOR;

        static {
            IndicatorType indicatorType = new IndicatorType("NO_INDICATOR", 0);
            NO_INDICATOR = indicatorType;
            IndicatorType indicatorType2 = new IndicatorType("TO_DESKTOP_INDICATOR", 1);
            TO_DESKTOP_INDICATOR = indicatorType2;
            IndicatorType indicatorType3 = new IndicatorType("TO_FULLSCREEN_INDICATOR", 2);
            TO_FULLSCREEN_INDICATOR = indicatorType3;
            IndicatorType indicatorType4 = new IndicatorType("TO_SPLIT_LEFT_INDICATOR", 3);
            TO_SPLIT_LEFT_INDICATOR = indicatorType4;
            IndicatorType indicatorType5 = new IndicatorType("TO_SPLIT_RIGHT_INDICATOR", 4);
            TO_SPLIT_RIGHT_INDICATOR = indicatorType5;
            $VALUES = new IndicatorType[]{indicatorType, indicatorType2, indicatorType3, indicatorType4, indicatorType5, new IndicatorType("TO_BUBBLE_LEFT_INDICATOR", 5), new IndicatorType("TO_BUBBLE_RIGHT_INDICATOR", 6)};
        }

        public static IndicatorType valueOf(String str) {
            return (IndicatorType) Enum.valueOf(IndicatorType.class, str);
        }

        public static IndicatorType[] values() {
            return (IndicatorType[]) $VALUES.clone();
        }
    }

    public DesktopModeVisualIndicator(ShellExecutor shellExecutor, ShellExecutor shellExecutor2, SyncTransactionQueue syncTransactionQueue, ActivityManager.RunningTaskInfo runningTaskInfo, DisplayController displayController, Context context, SurfaceControl surfaceControl, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DragStartState dragStartState, BubbleDropTargetBoundsProvider bubbleDropTargetBoundsProvider, SnapEventHandler snapEventHandler, boolean z, boolean z2) {
        List arrayList;
        SurfaceControl.Builder builder = new SurfaceControl.Builder();
        if ((dragStartState != DragStartState.FROM_FULLSCREEN && dragStartState != DragStartState.FROM_SPLIT) || !DesktopModeFlags.ENABLE_VISUAL_INDICATOR_IN_TRANSITION_BUGFIX.isTrue()) {
            rootTaskDisplayAreaOrganizer.attachToDisplayArea(runningTaskInfo.displayId, builder);
        }
        shellExecutor = DesktopModeFlags.ENABLE_DESKTOP_INDICATOR_IN_SEPARATE_THREAD_BUGFIX.isTrue() ? shellExecutor : shellExecutor2;
        VisualIndicatorViewContainer.AnonymousClass1 anonymousClass1 = new VisualIndicatorViewContainer.AnonymousClass1();
        VisualIndicatorViewContainer visualIndicatorViewContainer = new VisualIndicatorViewContainer();
        visualIndicatorViewContainer.desktopExecutor = shellExecutor;
        visualIndicatorViewContainer.mainExecutor = shellExecutor2;
        visualIndicatorViewContainer.indicatorBuilder = builder;
        visualIndicatorViewContainer.syncQueue = syncTransactionQueue;
        visualIndicatorViewContainer.surfaceControlViewHostFactory = anonymousClass1;
        visualIndicatorViewContainer.bubbleBoundsProvider = bubbleDropTargetBoundsProvider;
        visualIndicatorViewContainer.snapEventHandler = snapEventHandler;
        VarHandle.storeStoreFence();
        this.mVisualIndicatorViewContainer = visualIndicatorViewContainer;
        this.mTaskInfo = runningTaskInfo;
        this.mDisplayController = displayController;
        this.mContext = context;
        this.mCurrentType = IndicatorType.NO_INDICATOR;
        this.mDragStartState = dragStartState;
        this.mSnapEventHandler = snapEventHandler;
        Display display = displayController.mDisplayManager.getDisplay(runningTaskInfo.displayId);
        DisplayLayout displayLayout = displayController.getDisplayLayout(runningTaskInfo.displayId);
        if (!visualIndicatorViewContainer.isReleased) {
            VisualIndicatorViewContainer$createView$1 visualIndicatorViewContainer$createView$1 = new VisualIndicatorViewContainer$createView$1();
            visualIndicatorViewContainer$createView$1.$context = context;
            visualIndicatorViewContainer$createView$1.$layout = displayLayout;
            visualIndicatorViewContainer$createView$1.this$0 = visualIndicatorViewContainer;
            visualIndicatorViewContainer$createView$1.$taskInfo = runningTaskInfo;
            visualIndicatorViewContainer$createView$1.$display = display;
            visualIndicatorViewContainer$createView$1.$taskSurface = surfaceControl;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(visualIndicatorViewContainer$createView$1);
        }
        this.mUseSmallTabletRegions = z;
        if (!z) {
            this.mSortedRegions = Collections.EMPTY_LIST;
            return;
        }
        int iOrdinal = dragStartState.ordinal();
        IndicatorType indicatorType = IndicatorType.TO_FULLSCREEN_INDICATOR;
        IndicatorType indicatorType2 = IndicatorType.TO_SPLIT_RIGHT_INDICATOR;
        IndicatorType indicatorType3 = IndicatorType.TO_SPLIT_LEFT_INDICATOR;
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                arrayList = Collections.EMPTY_LIST;
            } else {
                arrayList = new ArrayList();
                if (isSplitAllowedOnDisplay() && z2) {
                    int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.drag_zone_h_split_from_app_width_fold);
                    arrayList.add(new Pair(calculateSplitLeftRegion(displayLayout, dimensionPixelSize, 0), indicatorType3));
                    arrayList.add(new Pair(calculateSplitRightRegion(displayLayout, dimensionPixelSize, 0), indicatorType2));
                }
                arrayList.add(new Pair(new Rect(), indicatorType));
            }
        } else if (z2) {
            arrayList = new ArrayList();
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.drag_zone_h_split_from_app_width_fold);
            arrayList.add(new Pair(calculateSplitLeftRegion(displayLayout, dimensionPixelSize2, 0), indicatorType3));
            arrayList.add(new Pair(calculateSplitRightRegion(displayLayout, dimensionPixelSize2, 0), indicatorType2));
            arrayList.add(new Pair(new Rect(), indicatorType));
        } else {
            arrayList = Collections.EMPTY_LIST;
        }
        this.mSortedRegions = arrayList;
    }

    public Rect calculateBubbleLeftRegion(DisplayLayout displayLayout) {
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(this.mUseSmallTabletRegions ? R.dimen.drag_zone_bubble_fold : R.dimen.drag_zone_bubble_tablet);
        int i = displayLayout.mHeight;
        return new Rect(0, i - dimensionPixelSize, dimensionPixelSize, i);
    }

    public Rect calculateBubbleRightRegion(DisplayLayout displayLayout) {
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(this.mUseSmallTabletRegions ? R.dimen.drag_zone_bubble_fold : R.dimen.drag_zone_bubble_tablet);
        int i = displayLayout.mWidth;
        int i2 = displayLayout.mHeight;
        return new Rect(i - dimensionPixelSize, i2 - dimensionPixelSize, i, i2);
    }

    public Region calculateFullscreenRegion(DisplayLayout displayLayout, int i) {
        Region region = new Region();
        DragStartState dragStartState = DragStartState.DRAGGED_INTENT;
        DragStartState dragStartState2 = this.mDragStartState;
        DragStartState dragStartState3 = DragStartState.FROM_FREEFORM;
        int statusBarHeight = (dragStartState2 == dragStartState3 || dragStartState2 == dragStartState) ? SystemBarUtils.getStatusBarHeight(this.mContext) : displayLayout.mStableInsets.top * 2;
        if (dragStartState2 == dragStartState3) {
            float f = displayLayout.mWidth * this.mContext.getResources().getFloat(R.dimen.desktop_mode_fullscreen_region_scale);
            int i2 = displayLayout.mWidth;
            float f2 = f / 2.0f;
            region.union(new Rect((int) ((i2 / 2.0f) - f2), -32768, (int) ((i2 / 2.0f) + f2), statusBarHeight));
        }
        if (dragStartState2 != DragStartState.FROM_FULLSCREEN && dragStartState2 != DragStartState.FROM_SPLIT && dragStartState2 != dragStartState) {
            return region;
        }
        region.union(new Rect(0, -32768, displayLayout.mWidth, statusBarHeight));
        return region;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.wm.shell.desktopmode.DesktopModeVisualIndicator.IndicatorType calculateIndicatorType(int r9, android.graphics.PointF r10) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopModeVisualIndicator.calculateIndicatorType(int, android.graphics.PointF):com.android.wm.shell.desktopmode.DesktopModeVisualIndicator$IndicatorType");
    }

    public Rect calculateSplitLeftRegion(DisplayLayout displayLayout, int i, int i2) {
        return new Rect(0, getTransitionAreaTop(i2), i, displayLayout.mHeight);
    }

    public Rect calculateSplitRightRegion(DisplayLayout displayLayout, int i, int i2) {
        return new Rect(displayLayout.mWidth - i, getTransitionAreaTop(i2), displayLayout.mWidth, displayLayout.mHeight);
    }

    public Rect getIndicatorBounds() {
        return this.mVisualIndicatorViewContainer.getIndicatorBounds();
    }

    public final int getTransitionAreaTop(int i) {
        return this.mDragStartState == DragStartState.FROM_FREEFORM ? this.mContext.getResources().getDimensionPixelSize(R.dimen.desktop_mode_split_from_desktop_height) : -i;
    }

    public final boolean isSplitAllowedOnDisplay() {
        return this.mTaskInfo.getWindowingMode() != 1 || this.mTaskInfo.displayId == 0 || DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT.isTrue();
    }

    public final void updateIndicatorWithType(IndicatorType indicatorType) {
        if (this.mIsReleased || this.mDragStartState == DragStartState.DRAGGED_INTENT) {
            return;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        IndicatorType indicatorType2 = this.mCurrentType;
        VisualIndicatorViewContainer visualIndicatorViewContainer = this.mVisualIndicatorViewContainer;
        if (indicatorType2 == indicatorType) {
            visualIndicatorViewContainer.getClass();
        } else if (!visualIndicatorViewContainer.isReleased) {
            ShellExecutor shellExecutor = visualIndicatorViewContainer.desktopExecutor;
            VisualIndicatorViewContainer$transitionIndicator$1 visualIndicatorViewContainer$transitionIndicator$1 = new VisualIndicatorViewContainer$transitionIndicator$1();
            visualIndicatorViewContainer$transitionIndicator$1.$displayController = this.mDisplayController;
            visualIndicatorViewContainer$transitionIndicator$1.$taskInfo = runningTaskInfo;
            visualIndicatorViewContainer$transitionIndicator$1.$currentType = indicatorType2;
            visualIndicatorViewContainer$transitionIndicator$1.this$0 = visualIndicatorViewContainer;
            visualIndicatorViewContainer$transitionIndicator$1.$newType = indicatorType;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(visualIndicatorViewContainer$transitionIndicator$1);
        }
        this.mCurrentType = indicatorType;
    }
}
