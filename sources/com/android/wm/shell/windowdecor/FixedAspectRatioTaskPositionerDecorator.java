package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.graphics.PointF;
import android.graphics.Rect;
import com.android.app.viewcapture.data.ViewNode;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FixedAspectRatioTaskPositionerDecorator implements TaskPositioner {
    public int edgeResizeCtrlType;
    public boolean isTaskPortrait;
    public Rect lastRepositionedBounds;
    public PointF lastValidPoint;
    public int originalCtrlType;
    public float startingAspectRatio;
    public PointF startingPoint;
    public TaskPositioner taskPositioner;
    public WindowDecorationWrapper windowDecoration;

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final void addDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.taskPositioner.addDragEventListener(dragEventListener);
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final void close() {
        this.taskPositioner.close();
    }

    public final Rect dragAdjustedEnd(int i, float f, float f2) {
        TaskPositioner taskPositioner = this.taskPositioner;
        return Math.abs(f2 - this.lastValidPoint.y) < Math.abs(f - this.lastValidPoint.x) ? taskPositioner.onDragPositioningEnd(i, getScaledChangeForX(f2), f2) : taskPositioner.onDragPositioningEnd(i, f, getScaledChangeForY(f));
    }

    public final Rect dragAdjustedMove(int i, float f, float f2) {
        TaskPositioner taskPositioner = this.taskPositioner;
        if (Math.abs(f2 - this.lastValidPoint.y) < Math.abs(f - this.lastValidPoint.x)) {
            this.lastValidPoint.set(getScaledChangeForX(f2), f2);
            return taskPositioner.onDragPositioningMove(i, getScaledChangeForX(f2), f2);
        }
        this.lastValidPoint.set(f, getScaledChangeForY(f));
        return taskPositioner.onDragPositioningMove(i, f, getScaledChangeForY(f));
    }

    public final Rect getBounds(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.configuration.windowConfiguration.getBounds();
    }

    public final float getScaledChangeForX(float f) {
        int i;
        PointF pointF = this.startingPoint;
        float f2 = f - pointF.y;
        float f3 = this.isTaskPortrait ? f2 / this.startingAspectRatio : f2 * this.startingAspectRatio;
        int i2 = this.originalCtrlType;
        return (i2 == 10 || i2 == 5 || (i = this.edgeResizeCtrlType) == 10 || i == 5) ? pointF.x + f3 : pointF.x - f3;
    }

    public final float getScaledChangeForY(float f) {
        int i;
        PointF pointF = this.startingPoint;
        float f2 = f - pointF.x;
        float f3 = this.isTaskPortrait ? f2 * this.startingAspectRatio : f2 / this.startingAspectRatio;
        int i2 = this.originalCtrlType;
        return (i2 == 10 || i2 == 5 || (i = this.edgeResizeCtrlType) == 10 || i == 5) ? pointF.y + f3 : pointF.y - f3;
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final boolean isResizingOrAnimating() {
        return this.taskPositioner.isResizingOrAnimating();
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final Rect onDragPositioningEnd(int i, float f, float f2) {
        TaskPositioner taskPositioner = this.taskPositioner;
        if (!requiresFixedAspectRatio()) {
            return taskPositioner.onDragPositioningEnd(i, f, f2);
        }
        PointF pointF = this.lastValidPoint;
        float f3 = pointF.x;
        float f4 = f - f3;
        float f5 = pointF.y;
        float f6 = f2 - f5;
        switch (this.originalCtrlType) {
            case 5:
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                if ((f4 > 0.0f && f6 > 0.0f) || (f4 < 0.0f && f6 < 0.0f)) {
                }
                break;
            case 6:
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                if ((f4 > 0.0f && f6 < 0.0f) || (f4 < 0.0f && f6 > 0.0f)) {
                }
                break;
        }
        return taskPositioner.onDragPositioningEnd(i, f, f2);
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final Rect onDragPositioningMove(int i, float f, float f2) {
        TaskPositioner taskPositioner = this.taskPositioner;
        if (!requiresFixedAspectRatio()) {
            return taskPositioner.onDragPositioningMove(i, f, f2);
        }
        PointF pointF = this.lastValidPoint;
        float f3 = f - pointF.x;
        float f4 = f2 - pointF.y;
        switch (this.originalCtrlType) {
            case 1:
            case 2:
                float scaledChangeForY = getScaledChangeForY(f);
                this.lastValidPoint.set(f, scaledChangeForY);
                this.lastRepositionedBounds.set(taskPositioner.onDragPositioningMove(i, f, scaledChangeForY));
                break;
            case 4:
            case 8:
                float scaledChangeForX = getScaledChangeForX(f2);
                this.lastValidPoint.set(scaledChangeForX, f2);
                this.lastRepositionedBounds.set(taskPositioner.onDragPositioningMove(i, scaledChangeForX, f2));
                break;
            case 5:
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                if ((f3 > 0.0f && f4 > 0.0f) || (f3 < 0.0f && f4 < 0.0f)) {
                    this.lastRepositionedBounds.set(dragAdjustedMove(i, f, f2));
                }
                break;
            case 6:
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                if ((f3 > 0.0f && f4 < 0.0f) || (f3 < 0.0f && f4 > 0.0f)) {
                    this.lastRepositionedBounds.set(dragAdjustedMove(i, f, f2));
                }
                break;
        }
        return this.lastRepositionedBounds;
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final Rect onDragPositioningStart(float f, float f2, int i, int i2, int i3) {
        Rect rectOnDragPositioningStart;
        WindowDecorationWrapper windowDecorationWrapper = this.windowDecoration;
        this.originalCtrlType = i;
        if (!requiresFixedAspectRatio()) {
            return this.taskPositioner.onDragPositioningStart(f, f2, this.originalCtrlType, i2, i3);
        }
        this.lastRepositionedBounds.set(getBounds(windowDecorationWrapper.getTaskInfo()));
        this.startingPoint.set(f, f2);
        this.lastValidPoint.set(f, f2);
        int iWidth = this.lastRepositionedBounds.width();
        int iHeight = this.lastRepositionedBounds.height();
        this.startingAspectRatio = DesktopModeUtils.calculateAspectRatio(windowDecorationWrapper.getTaskInfo());
        this.isTaskPortrait = iWidth <= iHeight;
        Rect rect = this.lastRepositionedBounds;
        int i4 = this.originalCtrlType;
        if (i4 == 1 || i4 == 2) {
            int i5 = i4 + (f2 < ((float) ((iHeight / 2) + rect.top)) ? 4 : 8);
            this.edgeResizeCtrlType = i5;
            rectOnDragPositioningStart = this.taskPositioner.onDragPositioningStart(f, f2, i5, i2, i3);
        } else if (i4 == 4 || i4 == 8) {
            int i6 = i4 + (f >= ((float) ((iWidth / 2) + rect.left)) ? 2 : 1);
            this.edgeResizeCtrlType = i6;
            rectOnDragPositioningStart = this.taskPositioner.onDragPositioningStart(f, f2, i6, i2, i3);
        } else {
            this.edgeResizeCtrlType = 0;
            rectOnDragPositioningStart = this.taskPositioner.onDragPositioningStart(f, f2, i4, i2, i3);
        }
        rect.set(rectOnDragPositioningStart);
        return this.lastRepositionedBounds;
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final void removeDragEventListener(DesktopTilingWindowDecoration desktopTilingWindowDecoration) {
        this.taskPositioner.removeDragEventListener(desktopTilingWindowDecoration);
    }

    public final boolean requiresFixedAspectRatio() {
        int i = this.originalCtrlType;
        return (((i & 4) == 0 && (i & 8) == 0 && (i & 1) == 0 && (i & 2) == 0) || this.windowDecoration.getTaskInfo().isResizeable) ? false : true;
    }
}
