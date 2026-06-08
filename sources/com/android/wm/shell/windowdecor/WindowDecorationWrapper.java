package com.android.wm.shell.windowdecor;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.Display;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.window.DesktopModeFlags;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.DragResizeInputListener;
import com.android.wm.shell.windowdecor.DragResizeWindowGeometry;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewContainer;
import com.android.wm.shell.windowdecor.caption.AppHeaderController;
import com.android.wm.shell.windowdecor.caption.CaptionController;
import com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecorationWrapper {
    public final CaptionWindowDecoration captionWindowDecoration;
    public final DefaultWindowDecoration defaultWindowDecor;
    public final DesktopModeWindowDecoration desktopWindowDecor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
    }

    public WindowDecorationWrapper(DesktopModeWindowDecoration desktopModeWindowDecoration, DefaultWindowDecoration defaultWindowDecoration, CaptionWindowDecoration captionWindowDecoration) {
        this.desktopWindowDecor = desktopModeWindowDecoration;
        this.defaultWindowDecor = defaultWindowDecoration;
        this.captionWindowDecoration = captionWindowDecoration;
    }

    public final void a11yAnnounceNewFocusedWindow() {
        if (this.defaultWindowDecor == null) {
            if (this.desktopWindowDecor == null) {
                throw new IllegalStateException("Expected Non-null default or desktop window decoration");
            }
            WindowDecorationViewHolder windowDecorationViewHolder = requireDesktopWindowDecor().mWindowDecorViewHolder;
            if (windowDecorationViewHolder instanceof AppHeaderViewHolder) {
                AppHeaderViewHolder appHeaderViewHolderAsAppHeader = DesktopModeWindowDecoration.asAppHeader(windowDecorationViewHolder);
                View view = appHeaderViewHolderAsAppHeader.captionHandle;
                String str = appHeaderViewHolderAsAppHeader.a11yAnnounceTextFocused;
                view.setStateDescription(str != null ? str : null);
                return;
            }
            return;
        }
        CaptionController captionController = requireDefaultWindowDecor().captionController;
        AppHeaderController appHeaderController = captionController instanceof AppHeaderController ? (AppHeaderController) captionController : null;
        if (appHeaderController != null) {
            AppHeaderViewHolder appHeaderViewHolder = appHeaderController.viewHolder;
            if (appHeaderViewHolder == null) {
                appHeaderViewHolder = null;
            }
            View view2 = appHeaderViewHolder.captionHandle;
            String str2 = appHeaderViewHolder.a11yAnnounceTextFocused;
            view2.setStateDescription(str2 != null ? str2 : null);
        }
    }

    public final void addDragResizeListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        if (this.defaultWindowDecor == null) {
            if (this.desktopWindowDecor == null) {
                throw new IllegalStateException("Expected Non-null default or desktop window decoration");
            }
            requireDesktopWindowDecor().mTaskDragResizer.addDragEventListener(dragEventListener);
        } else {
            TaskPositioner taskPositioner = requireDefaultWindowDecor().taskDragResizer;
            if (taskPositioner != null) {
                taskPositioner.addDragEventListener(dragEventListener);
            }
        }
    }

    public final void checkTouchEvent(MotionEvent motionEvent) {
        View view;
        if (this.defaultWindowDecor == null) {
            if (this.desktopWindowDecor == null) {
                throw new IllegalStateException("Expected Non-null default or desktop window decoration");
            }
            DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = requireDesktopWindowDecor();
            if (desktopModeWindowDecorationRequireDesktopWindowDecor.mResult.mRootView != null) {
                DesktopModeFlags desktopModeFlags = DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX;
                if (desktopModeFlags.isTrue()) {
                    return;
                }
                View viewFindViewById = ((WindowDecorLinearLayout) desktopModeWindowDecorationRequireDesktopWindowDecor.mResult.mRootView).findViewById(R.id.desktop_mode_caption).findViewById(R.id.caption_handle);
                boolean zPointInView = true;
                boolean z = false;
                boolean z2 = !desktopModeWindowDecorationRequireDesktopWindowDecor.isHandleMenuActive() && desktopModeWindowDecorationRequireDesktopWindowDecor.checkTouchEventInFocusedCaptionHandle(motionEvent);
                if (motionEvent.getActionMasked() == 1 && z2) {
                    viewFindViewById.performClick();
                }
                if (desktopModeWindowDecorationRequireDesktopWindowDecor.isHandleMenuActive() && (desktopModeWindowDecorationRequireDesktopWindowDecor.mWindowDecorViewHolder instanceof AppHandleViewHolder) && !desktopModeFlags.isTrue()) {
                    desktopModeWindowDecorationRequireDesktopWindowDecor.mHandleMenu.checkMotionEvent(motionEvent);
                    if (desktopModeWindowDecorationRequireDesktopWindowDecor.isHandleMenuActive()) {
                        PointF pointFOffsetCaptionLocation$1 = desktopModeWindowDecorationRequireDesktopWindowDecor.offsetCaptionLocation$1(motionEvent);
                        View viewFindViewById2 = ((WindowDecorLinearLayout) desktopModeWindowDecorationRequireDesktopWindowDecor.mResult.mRootView).findViewById(R.id.open_menu_button);
                        float f = pointFOffsetCaptionLocation$1.x;
                        float f2 = pointFOffsetCaptionLocation$1.y;
                        boolean z3 = viewFindViewById2 != null && ((float) viewFindViewById2.getLeft()) <= f && ((float) viewFindViewById2.getRight()) >= f && ((float) viewFindViewById2.getTop()) <= f2 && ((float) viewFindViewById2.getBottom()) >= f2;
                        HandleMenu handleMenu = desktopModeWindowDecorationRequireDesktopWindowDecor.mHandleMenu;
                        SplitScreenController splitScreenController = handleMenu.splitScreenController;
                        AdditionalViewContainer additionalViewContainer = handleMenu.handleMenuViewContainer;
                        if ((additionalViewContainer == null || (view = additionalViewContainer.getView()) == null) ? false : view.isLaidOut()) {
                            if (desktopModeFlags.isTrue() && !handleMenu.taskInfo.isFreeform()) {
                                z = true;
                            }
                            if (z) {
                                float f3 = pointFOffsetCaptionLocation$1.x;
                                Point point = handleMenu.globalMenuPosition;
                                PointF pointF = new PointF(f3 - point.x, pointFOffsetCaptionLocation$1.y - point.y);
                                if (splitScreenController.getSplitPosition(handleMenu.taskInfo.taskId) == 1) {
                                    splitScreenController.getStageBounds(new Rect(), new Rect());
                                    pointF.x += r10.width();
                                }
                                AdditionalViewContainer additionalViewContainer2 = handleMenu.handleMenuViewContainer;
                                zPointInView = HandleMenu.pointInView(additionalViewContainer2 != null ? additionalViewContainer2.getView() : null, pointF.x, pointF.y);
                            } else {
                                AdditionalViewContainer additionalViewContainer3 = handleMenu.handleMenuViewContainer;
                                View view2 = additionalViewContainer3 != null ? additionalViewContainer3.getView() : null;
                                float f4 = pointFOffsetCaptionLocation$1.x;
                                PointF pointF2 = handleMenu.handleMenuPosition;
                                zPointInView = HandleMenu.pointInView(view2, f4 - pointF2.x, pointFOffsetCaptionLocation$1.y - pointF2.y);
                            }
                        }
                        if (zPointInView || z3) {
                            return;
                        }
                        desktopModeWindowDecorationRequireDesktopWindowDecor.closeHandleMenu();
                    }
                }
            }
        }
    }

    public final boolean checkTouchEventInCustomizableRegion(MotionEvent motionEvent) {
        if (this.defaultWindowDecor == null) {
            if (this.desktopWindowDecor != null) {
                return requireDesktopWindowDecor().mResult.mCustomizableCaptionRegion.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            }
            if (this.captionWindowDecoration != null) {
                return requireCaptionWindowDecor().mResult.mCustomizableCaptionRegion.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            }
            throw new IllegalStateException("Expected Non-null window decoration");
        }
        CaptionController captionController = requireDefaultWindowDecor().captionController;
        if (captionController == null) {
            return false;
        }
        CaptionController.CaptionRelayoutResult captionRelayoutResult = captionController.captionLayoutResult;
        if (captionRelayoutResult == null) {
            captionRelayoutResult = null;
        }
        return captionRelayoutResult.customizableCaptionRegion.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    public final void close() {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().close();
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().close();
        } else {
            if (this.captionWindowDecoration == null) {
                throw new IllegalStateException("Expected Non-null window decoration");
            }
            requireCaptionWindowDecor().close();
        }
    }

    public final void disposeStatusBarInputLayer() {
        if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().disposeStatusBarInputLayer$1();
        } else if (this.defaultWindowDecor == null) {
            throw new IllegalStateException("Expected Non-null default or desktop window decoration");
        }
    }

    public final Context getContext() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().context;
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().mContext;
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mContext;
        }
        throw new IllegalStateException("Expected Non-null default or desktop window decoration");
    }

    public final Context getDecorWindowContext() {
        if (this.defaultWindowDecor != null) {
            Context context = requireDefaultWindowDecor().decorWindowContext;
            if (context != null) {
                return context;
            }
            return null;
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().mDecorWindowContext;
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mDecorWindowContext;
        }
        throw new IllegalStateException("Expected Non-null window decoration");
    }

    public final Display getDisplay() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().display;
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().mDisplay;
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mDisplay;
        }
        throw new IllegalStateException("Expected Non-null default or desktop window decoration");
    }

    public final Region getExclusionRegion() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().exclusionRegion;
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().mExclusionRegion;
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mExclusionRegion;
        }
        throw new IllegalStateException("Expected Non-null window decoration");
    }

    public final HandleMenuController getHandleMenuController() {
        if (this.defaultWindowDecor == null) {
            if (this.desktopWindowDecor != null) {
                return requireDesktopWindowDecor();
            }
            throw new IllegalStateException("Expected Non-null default or desktop window decoration");
        }
        CaptionController captionController = requireDefaultWindowDecor().captionController;
        if (captionController != null) {
            return captionController.getHandleMenuController();
        }
        return null;
    }

    public final boolean getHasGlobalFocus() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().hasGlobalFocus;
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().mHasGlobalFocus;
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mHasGlobalFocus;
        }
        throw new IllegalStateException("Expected Non-null window decoration");
    }

    public final ManageWindowsMenuController getManageWindowsMenuController() {
        if (this.defaultWindowDecor == null) {
            if (this.desktopWindowDecor != null) {
                return requireDesktopWindowDecor();
            }
            throw new IllegalStateException("Expected Non-null default or desktop window decoration");
        }
        CaptionController captionController = requireDefaultWindowDecor().captionController;
        if (captionController != null) {
            return captionController.getManageWindowsMenuController();
        }
        return null;
    }

    public final MaximizeMenuController getMaximizeMenuController() {
        if (this.defaultWindowDecor == null) {
            if (this.desktopWindowDecor != null) {
                return requireDesktopWindowDecor();
            }
            throw new IllegalStateException("Expected Non-null default or desktop window decoration");
        }
        CaptionController captionController = requireDefaultWindowDecor().captionController;
        if (captionController != null) {
            return captionController.getMaximizeMenuController();
        }
        return null;
    }

    public final ActivityManager.RunningTaskInfo getTaskInfo() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().taskInfo;
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().mTaskInfo;
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mTaskInfo;
        }
        throw new IllegalStateException("Expected Non-null window decoration");
    }

    public final SurfaceControl getTaskSurface() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().taskSurface;
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().getLeash();
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().getLeash();
        }
        throw new IllegalStateException("Expected Non-null window decoration");
    }

    public final Rect getValidDragArea() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().lastValidDragArea;
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().mLastValidDragArea;
        }
        if (this.captionWindowDecoration == null) {
            throw new IllegalStateException("Expected Non-null window decoration");
        }
        CaptionWindowDecoration captionWindowDecorationRequireCaptionWindowDecor = requireCaptionWindowDecor();
        Context displayContext = captionWindowDecorationRequireCaptionWindowDecor.mDisplayController.getDisplayContext(captionWindowDecorationRequireCaptionWindowDecor.mTaskInfo.displayId);
        if (displayContext == null) {
            return new Rect();
        }
        int iLoadDimensionPixelSize = WindowDecoration.loadDimensionPixelSize(R.dimen.caption_left_buttons_width, captionWindowDecorationRequireCaptionWindowDecor.mContext.getResources());
        int iLoadDimensionPixelSize2 = WindowDecoration.loadDimensionPixelSize(displayContext.getResources().getConfiguration().smallestScreenWidthDp >= 600 ? R.dimen.freeform_required_visible_empty_space_in_header : R.dimen.small_screen_required_visible_empty_space_in_header, captionWindowDecorationRequireCaptionWindowDecor.mContext.getResources());
        int iLoadDimensionPixelSize3 = WindowDecoration.loadDimensionPixelSize(R.dimen.caption_right_buttons_width, captionWindowDecorationRequireCaptionWindowDecor.mContext.getResources());
        int iWidth = captionWindowDecorationRequireCaptionWindowDecor.mTaskInfo.configuration.windowConfiguration.getBounds().width();
        DisplayLayout displayLayout = captionWindowDecorationRequireCaptionWindowDecor.mDisplayController.getDisplayLayout(captionWindowDecorationRequireCaptionWindowDecor.mTaskInfo.displayId);
        int i = displayLayout.mWidth;
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        int i2 = iLoadDimensionPixelSize + iLoadDimensionPixelSize3 + iLoadDimensionPixelSize2;
        return new Rect(i2 > iWidth ? 0 : iLoadDimensionPixelSize3 + (-iWidth) + iLoadDimensionPixelSize2, rect.top, i2 > iWidth ? i - iWidth : (i - iLoadDimensionPixelSize2) - iLoadDimensionPixelSize, rect.bottom - iLoadDimensionPixelSize2);
    }

    public final void hideResizeVeil() {
        if (this.defaultWindowDecor == null) {
            if (this.desktopWindowDecor == null) {
                throw new IllegalStateException("Expected Non-null default or desktop window decoration");
            }
            requireDesktopWindowDecor().mResizeVeil.hideVeil();
        } else {
            ResizeVeil resizeVeil = requireDefaultWindowDecor().resizeVeil;
            if (resizeVeil != null) {
                resizeVeil.hideVeil();
            }
        }
    }

    public final boolean isHandlingDragResize() {
        DragResizeInputListener.TaskResizeInputEventReceiver taskResizeInputEventReceiver;
        DragResizeInputListener.TaskResizeInputEventReceiver taskResizeInputEventReceiver2;
        DragResizeInputListener.TaskResizeInputEventReceiver taskResizeInputEventReceiver3;
        if (this.defaultWindowDecor != null) {
            DragResizeInputListener dragResizeInputListener = requireDefaultWindowDecor().dragResizeListener;
            return (dragResizeInputListener == null || (taskResizeInputEventReceiver3 = dragResizeInputListener.mInputEventReceiver) == null || !taskResizeInputEventReceiver3.mShouldHandleEvents) ? false : true;
        }
        if (this.desktopWindowDecor != null) {
            DragResizeInputListener dragResizeInputListener2 = requireDesktopWindowDecor().mDragResizeListener;
            return (dragResizeInputListener2 == null || (taskResizeInputEventReceiver2 = dragResizeInputListener2.mInputEventReceiver) == null || !taskResizeInputEventReceiver2.mShouldHandleEvents) ? false : true;
        }
        if (this.captionWindowDecoration == null) {
            throw new IllegalStateException("Expected Non-null window decoration");
        }
        DragResizeInputListener dragResizeInputListener3 = requireCaptionWindowDecor().mDragResizeListener;
        if (dragResizeInputListener3 != null && (taskResizeInputEventReceiver = dragResizeInputListener3.mInputEventReceiver) != null && taskResizeInputEventReceiver.mShouldHandleEvents) {
            return true;
        }
        return false;
    }

    public final void onExclusionRegionChanged(Region region) {
        CaptionController.CaptionType captionType;
        if (this.defaultWindowDecor != null) {
            DefaultWindowDecoration defaultWindowDecorationRequireDefaultWindowDecor = requireDefaultWindowDecor();
            CaptionController captionController = defaultWindowDecorationRequireDefaultWindowDecor.captionController;
            if (captionController == null || (captionType = captionController.getCaptionType()) == null) {
                captionType = CaptionController.CaptionType.NO_CAPTION;
            }
            if (captionType == CaptionController.CaptionType.APP_HANDLE) {
                return;
            }
            defaultWindowDecorationRequireDefaultWindowDecor.relayout(defaultWindowDecorationRequireDefaultWindowDecor.taskInfo, defaultWindowDecorationRequireDefaultWindowDecor.hasGlobalFocus, region);
            return;
        }
        if (this.desktopWindowDecor != null) {
            DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = requireDesktopWindowDecor();
            if (desktopModeWindowDecorationRequireDesktopWindowDecor.mWindowDecorViewHolder instanceof AppHandleViewHolder) {
                return;
            }
            desktopModeWindowDecorationRequireDesktopWindowDecor.relayout(desktopModeWindowDecorationRequireDesktopWindowDecor.mTaskInfo, desktopModeWindowDecorationRequireDesktopWindowDecor.mHasGlobalFocus, region);
            return;
        }
        if (this.captionWindowDecoration == null) {
            throw new IllegalStateException("Expected Non-null window decoration");
        }
        CaptionWindowDecoration captionWindowDecorationRequireCaptionWindowDecor = requireCaptionWindowDecor();
        captionWindowDecorationRequireCaptionWindowDecor.relayout(captionWindowDecorationRequireCaptionWindowDecor.mTaskInfo, captionWindowDecorationRequireCaptionWindowDecor.mHasGlobalFocus, region);
    }

    public final void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Region region) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().relayout(runningTaskInfo, z, region);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().relayout(runningTaskInfo, z, region);
        } else {
            if (this.captionWindowDecoration == null) {
                throw new IllegalStateException("Expected Non-null window decoration");
            }
            requireCaptionWindowDecor().relayout(runningTaskInfo, z, region);
        }
    }

    public final CaptionWindowDecoration requireCaptionWindowDecor() {
        CaptionWindowDecoration captionWindowDecoration = this.captionWindowDecoration;
        if (captionWindowDecoration != null) {
            return captionWindowDecoration;
        }
        throw new IllegalStateException("expected non-null caption window decor");
    }

    public final DefaultWindowDecoration requireDefaultWindowDecor() {
        DefaultWindowDecoration defaultWindowDecoration = this.defaultWindowDecor;
        if (defaultWindowDecoration != null) {
            return defaultWindowDecoration;
        }
        throw new IllegalStateException("expected non-null default window decor");
    }

    public final DesktopModeWindowDecoration requireDesktopWindowDecor() {
        DesktopModeWindowDecoration desktopModeWindowDecoration = this.desktopWindowDecor;
        if (desktopModeWindowDecoration != null) {
            return desktopModeWindowDecoration;
        }
        throw new IllegalStateException("expected non-null desktop window decor");
    }

    public final void setAnimatingTaskResizeOrReposition(boolean z) {
        if (this.defaultWindowDecor != null) {
            CaptionController captionController = requireDefaultWindowDecor().captionController;
            if (captionController != null) {
                captionController.onAnimatingTaskRepositioningOrResize(z);
                return;
            }
            return;
        }
        if (this.desktopWindowDecor == null) {
            throw new IllegalStateException("Expected Non-null default or desktop window decoration");
        }
        DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = requireDesktopWindowDecor();
        if (desktopModeWindowDecorationRequireDesktopWindowDecor.mWindowDecorViewHolder instanceof AppHeaderViewHolder) {
            int i = desktopModeWindowDecorationRequireDesktopWindowDecor.mTaskInfo.displayId;
            DisplayLayout displayLayout = desktopModeWindowDecorationRequireDesktopWindowDecor.mDisplayController.getDisplayLayout(i);
            if (displayLayout == null) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DESKTOP_MODE_enabled[3]) {
                    ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, -3190133711518154754L, 4, "DesktopModeWindowDecoration", Long.valueOf(i));
                    return;
                }
                return;
            }
            boolean zIsTaskInFullImmersiveState = desktopModeWindowDecorationRequireDesktopWindowDecor.mDesktopUserRepositories.getProfile(desktopModeWindowDecorationRequireDesktopWindowDecor.mTaskInfo.userId).isTaskInFullImmersiveState(desktopModeWindowDecorationRequireDesktopWindowDecor.mTaskInfo.taskId);
            AppHeaderViewHolder appHeaderViewHolderAsAppHeader = DesktopModeWindowDecoration.asAppHeader(desktopModeWindowDecorationRequireDesktopWindowDecor.mWindowDecorViewHolder);
            ActivityManager.RunningTaskInfo runningTaskInfo = desktopModeWindowDecorationRequireDesktopWindowDecor.mTaskInfo;
            appHeaderViewHolderAsAppHeader.bindData(new AppHeaderViewHolder.HeaderData(runningTaskInfo, DesktopModeUtils.isTaskMaximized(runningTaskInfo, displayLayout), zIsTaskInFullImmersiveState, desktopModeWindowDecorationRequireDesktopWindowDecor.mHasGlobalFocus, desktopModeWindowDecorationRequireDesktopWindowDecor.canOpenMaximizeMenu$1(z), desktopModeWindowDecorationRequireDesktopWindowDecor.isCaptionVisible$1()));
        }
    }

    public final void setCaptionListeners(View.OnClickListener onClickListener, View.OnTouchListener onTouchListener, DesktopModeTouchEventListener desktopModeTouchEventListener, DesktopModeTouchEventListener desktopModeTouchEventListener2) {
        if (this.defaultWindowDecor != null) {
            DefaultWindowDecoration defaultWindowDecorationRequireDefaultWindowDecor = requireDefaultWindowDecor();
            if (desktopModeTouchEventListener == null) {
                throw new IllegalStateException("Expected non-null long click listener");
            }
            if (desktopModeTouchEventListener2 == null) {
                throw new IllegalStateException("Expected non-null generic motion listener");
            }
            defaultWindowDecorationRequireDefaultWindowDecor.onClickListener = onClickListener;
            defaultWindowDecorationRequireDefaultWindowDecor.onTouchListener = onTouchListener;
            defaultWindowDecorationRequireDefaultWindowDecor.onLongClickListener = desktopModeTouchEventListener;
            defaultWindowDecorationRequireDefaultWindowDecor.onGenericMotionListener = desktopModeTouchEventListener2;
            return;
        }
        if (this.desktopWindowDecor == null) {
            if (this.captionWindowDecoration == null) {
                throw new IllegalStateException("Expected Non-null window decoration");
            }
            CaptionWindowDecoration captionWindowDecorationRequireCaptionWindowDecor = requireCaptionWindowDecor();
            captionWindowDecorationRequireCaptionWindowDecor.mOnCaptionButtonClickListener = onClickListener;
            captionWindowDecorationRequireCaptionWindowDecor.mOnCaptionTouchListener = onTouchListener;
            return;
        }
        DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = requireDesktopWindowDecor();
        if (desktopModeTouchEventListener == null) {
            throw new IllegalStateException("Expected non-null long click listener");
        }
        if (desktopModeTouchEventListener2 == null) {
            throw new IllegalStateException("Expected non-null generic motion listener");
        }
        desktopModeWindowDecorationRequireDesktopWindowDecor.mOnCaptionButtonClickListener = onClickListener;
        desktopModeWindowDecorationRequireDesktopWindowDecor.mOnCaptionTouchListener = onTouchListener;
        desktopModeWindowDecorationRequireDesktopWindowDecor.mOnCaptionLongClickListener = desktopModeTouchEventListener;
        desktopModeWindowDecorationRequireDesktopWindowDecor.mOnCaptionGenericMotionListener = desktopModeTouchEventListener2;
    }

    public final void setDragPositioningCallback(TaskPositioner taskPositioner) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().dragPositioningCallback = taskPositioner;
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().mDragPositioningCallback = taskPositioner;
        } else {
            if (this.captionWindowDecoration == null) {
                throw new IllegalStateException("Expected Non-null window decoration");
            }
            requireCaptionWindowDecor().mDragPositioningCallback = taskPositioner;
        }
    }

    public final void setTaskDragResizer(TaskPositioner taskPositioner) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().taskDragResizer = taskPositioner;
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().mTaskDragResizer = taskPositioner;
        } else {
            if (this.captionWindowDecoration == null) {
                throw new IllegalStateException("Expected Non-null window decoration");
            }
            requireCaptionWindowDecor().mTaskDragResizer = taskPositioner;
        }
    }

    public final boolean shouldResizeListenerHandleEvent(MotionEvent motionEvent, Point point) {
        if (this.defaultWindowDecor != null) {
            DragResizeInputListener dragResizeInputListener = requireDefaultWindowDecor().dragResizeListener;
            if (dragResizeInputListener != null) {
                return dragResizeInputListener.shouldHandleEvent(motionEvent, point);
            }
            return false;
        }
        if (this.desktopWindowDecor != null) {
            DragResizeInputListener dragResizeInputListener2 = requireDesktopWindowDecor().mDragResizeListener;
            return dragResizeInputListener2 != null && dragResizeInputListener2.shouldHandleEvent(motionEvent, point);
        }
        if (this.captionWindowDecoration == null) {
            throw new IllegalStateException("Expected Non-null window decoration");
        }
        DragResizeInputListener dragResizeInputListener3 = requireCaptionWindowDecor().mDragResizeListener;
        return dragResizeInputListener3 != null && dragResizeInputListener3.shouldHandleEvent(motionEvent, point);
    }

    public final void showResizeVeil(Rect rect) {
        if (this.defaultWindowDecor != null) {
            DefaultWindowDecoration defaultWindowDecorationRequireDefaultWindowDecor = requireDefaultWindowDecor();
            ResizeVeil orCreateResizeVeil = defaultWindowDecorationRequireDefaultWindowDecor.getOrCreateResizeVeil();
            SurfaceControl surfaceControl = defaultWindowDecorationRequireDefaultWindowDecor.taskSurface;
            ActivityManager.RunningTaskInfo runningTaskInfo = defaultWindowDecorationRequireDefaultWindowDecor.taskInfo;
            if (orCreateResizeVeil.viewHost == null || orCreateResizeVeil.isVisible) {
                return;
            }
            orCreateResizeVeil.showVeil((SurfaceControl.Transaction) orCreateResizeVeil.surfaceControlTransactionSupplier.get(), surfaceControl, rect, runningTaskInfo, true);
            return;
        }
        if (this.desktopWindowDecor == null) {
            throw new IllegalStateException("Expected Non-null default or desktop window decoration");
        }
        DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = requireDesktopWindowDecor();
        desktopModeWindowDecorationRequireDesktopWindowDecor.createResizeVeilIfNeeded();
        ResizeVeil resizeVeil = desktopModeWindowDecorationRequireDesktopWindowDecor.mResizeVeil;
        SurfaceControl leash = desktopModeWindowDecorationRequireDesktopWindowDecor.getLeash();
        ActivityManager.RunningTaskInfo runningTaskInfo2 = desktopModeWindowDecorationRequireDesktopWindowDecor.mTaskInfo;
        if (resizeVeil.viewHost == null || resizeVeil.isVisible) {
            return;
        }
        resizeVeil.showVeil((SurfaceControl.Transaction) resizeVeil.surfaceControlTransactionSupplier.get(), leash, rect, runningTaskInfo2, true);
    }

    public final void updateDisabledResizingEdge(DragResizeWindowGeometry.DisabledEdge disabledEdge, boolean z) {
        SurfaceControl surfaceControl;
        if (this.defaultWindowDecor != null) {
            DefaultWindowDecoration defaultWindowDecorationRequireDefaultWindowDecor = requireDefaultWindowDecor();
            defaultWindowDecorationRequireDefaultWindowDecor.disabledResizingEdge = disabledEdge;
            if (z || (surfaceControl = defaultWindowDecorationRequireDefaultWindowDecor.decorationContainerSurface) == null) {
                return;
            }
            defaultWindowDecorationRequireDefaultWindowDecor.updateDragResizeListenerIfNeeded(surfaceControl);
            return;
        }
        if (this.desktopWindowDecor == null) {
            throw new IllegalStateException("Expected Non-null default or desktop window decoration");
        }
        DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = requireDesktopWindowDecor();
        desktopModeWindowDecorationRequireDesktopWindowDecor.mDisabledResizingEdge = disabledEdge;
        boolean zIsTaskInFullImmersiveState = desktopModeWindowDecorationRequireDesktopWindowDecor.mDesktopUserRepositories.getCurrent().isTaskInFullImmersiveState(desktopModeWindowDecorationRequireDesktopWindowDecor.mTaskInfo.taskId);
        if (z) {
            return;
        }
        desktopModeWindowDecorationRequireDesktopWindowDecor.updateDragResizeListenerIfNeeded(desktopModeWindowDecorationRequireDesktopWindowDecor.mDecorationContainerSurface, zIsTaskInFullImmersiveState);
    }

    public final void updateHoverAndPressStatus(MotionEvent motionEvent) {
        if (this.defaultWindowDecor == null) {
            if (this.desktopWindowDecor == null) {
                throw new IllegalStateException("Expected Non-null default or desktop window decoration");
            }
            DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = requireDesktopWindowDecor();
            if (desktopModeWindowDecorationRequireDesktopWindowDecor.mResult.mRootView == null || DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
                return;
            }
            View viewFindViewById = ((WindowDecorLinearLayout) desktopModeWindowDecorationRequireDesktopWindowDecor.mResult.mRootView).findViewById(R.id.caption_handle);
            boolean z = false;
            boolean z2 = !desktopModeWindowDecorationRequireDesktopWindowDecor.isHandleMenuActive() && desktopModeWindowDecorationRequireDesktopWindowDecor.checkTouchEventInFocusedCaptionHandle(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            viewFindViewById.setHovered(z2 && actionMasked != 1);
            if ((z2 && actionMasked == 0) || (viewFindViewById.isPressed() && actionMasked != 1 && actionMasked != 3)) {
                z = true;
            }
            viewFindViewById.setPressed(z);
            if (desktopModeWindowDecorationRequireDesktopWindowDecor.isHandleMenuActive()) {
                desktopModeWindowDecorationRequireDesktopWindowDecor.mHandleMenu.checkMotionEvent(motionEvent);
            }
        }
    }

    public final void updateResizeVeil(Rect rect) {
        if (this.defaultWindowDecor != null) {
            ResizeVeil resizeVeil = requireDefaultWindowDecor().resizeVeil;
            if (resizeVeil == null || !resizeVeil.isVisible) {
                return;
            }
            SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) resizeVeil.surfaceControlTransactionSupplier.get();
            if (resizeVeil.isVisible) {
                ValueAnimator valueAnimator = resizeVeil.veilAnimator;
                if (valueAnimator != null && valueAnimator.isStarted()) {
                    valueAnimator.removeAllUpdateListeners();
                    valueAnimator.end();
                }
                resizeVeil.relayout(rect, transaction);
            }
            transaction.apply();
            return;
        }
        if (this.desktopWindowDecor == null) {
            throw new IllegalStateException("Expected Non-null default or desktop window decoration");
        }
        ResizeVeil resizeVeil2 = requireDesktopWindowDecor().mResizeVeil;
        if (resizeVeil2.isVisible) {
            SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) resizeVeil2.surfaceControlTransactionSupplier.get();
            if (resizeVeil2.isVisible) {
                ValueAnimator valueAnimator2 = resizeVeil2.veilAnimator;
                if (valueAnimator2 != null && valueAnimator2.isStarted()) {
                    valueAnimator2.removeAllUpdateListeners();
                    valueAnimator2.end();
                }
                resizeVeil2.relayout(rect, transaction2);
            }
            transaction2.apply();
        }
    }

    public final void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, boolean z, Region region, SurfaceControl surfaceControl) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().relayout(runningTaskInfo, transaction, transaction2, false, false, z, region, true, surfaceControl);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().relayout(runningTaskInfo, transaction, transaction2, false, false, z, region, true, surfaceControl);
        } else {
            if (this.captionWindowDecoration != null) {
                requireCaptionWindowDecor().relayout(runningTaskInfo, transaction, transaction2, false, false, z, region, true);
                return;
            }
            throw new IllegalStateException("Expected Non-null window decoration");
        }
    }
}
