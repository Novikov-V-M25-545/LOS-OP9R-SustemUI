package com.android.wm.shell.windowdecor;

import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.Size;
import android.view.MotionEvent;
import android.window.DesktopModeFlags;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragResizeWindowGeometry {
    public final TaskCorners mFineTaskCorners;
    public final TaskCorners mLargeTaskCorners;
    public final int mResizeHandleEdgeInset;
    public final int mResizeHandleEdgeOutset;
    public final int mTaskCornerRadius;
    public final TaskEdges mTaskEdges;
    public final Size mTaskSize;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DisabledEdge {
        public static final /* synthetic */ DisabledEdge[] $VALUES;
        public static final DisabledEdge LEFT;
        public static final DisabledEdge NONE;
        public static final DisabledEdge RIGHT;

        static {
            DisabledEdge disabledEdge = new DisabledEdge("LEFT", 0);
            LEFT = disabledEdge;
            DisabledEdge disabledEdge2 = new DisabledEdge("RIGHT", 1);
            RIGHT = disabledEdge2;
            DisabledEdge disabledEdge3 = new DisabledEdge("NONE", 2);
            NONE = disabledEdge3;
            $VALUES = new DisabledEdge[]{disabledEdge, disabledEdge2, disabledEdge3};
        }

        public static DisabledEdge valueOf(String str) {
            return (DisabledEdge) Enum.valueOf(DisabledEdge.class, str);
        }

        public static DisabledEdge[] values() {
            return (DisabledEdge[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TaskCorners {
        public final int mCornerSize;
        public final Rect mLeftBottomCornerBounds;
        public final Rect mLeftTopCornerBounds;
        public final Rect mRightBottomCornerBounds;
        public final Rect mRightTopCornerBounds;

        public TaskCorners(int i, Size size) {
            this.mCornerSize = i;
            int i2 = i / 2;
            int i3 = -i2;
            this.mLeftTopCornerBounds = new Rect(i3, i3, i2, i2);
            this.mRightTopCornerBounds = new Rect(size.getWidth() - i2, i3, size.getWidth() + i2, i2);
            this.mLeftBottomCornerBounds = new Rect(i3, size.getHeight() - i2, i2, size.getHeight() + i2);
            this.mRightBottomCornerBounds = new Rect(size.getWidth() - i2, size.getHeight() - i2, size.getWidth() + i2, size.getHeight() + i2);
        }

        public final int calculateCornersCtrlType(float f, float f2) {
            int i = (int) f;
            int i2 = (int) f2;
            if (this.mLeftTopCornerBounds.contains(i, i2)) {
                return 5;
            }
            if (this.mLeftBottomCornerBounds.contains(i, i2)) {
                return 9;
            }
            if (this.mRightTopCornerBounds.contains(i, i2)) {
                return 6;
            }
            return this.mRightBottomCornerBounds.contains(i, i2) ? 10 : 0;
        }

        public final boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            if (obj instanceof TaskCorners) {
                TaskCorners taskCorners = (TaskCorners) obj;
                if (this.mCornerSize == taskCorners.mCornerSize && this.mLeftTopCornerBounds.equals(taskCorners.mLeftTopCornerBounds) && this.mRightTopCornerBounds.equals(taskCorners.mRightTopCornerBounds) && this.mLeftBottomCornerBounds.equals(taskCorners.mLeftBottomCornerBounds) && this.mRightBottomCornerBounds.equals(taskCorners.mRightBottomCornerBounds)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.mCornerSize), this.mLeftTopCornerBounds, this.mRightTopCornerBounds, this.mLeftBottomCornerBounds, this.mRightBottomCornerBounds);
        }

        public final String toString() {
            return "TaskCorners of size " + this.mCornerSize + " for the top left " + this.mLeftTopCornerBounds + " top right " + this.mRightTopCornerBounds + " bottom left " + this.mLeftBottomCornerBounds + " bottom right " + this.mRightBottomCornerBounds;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TaskEdges {
        public Rect mBottomEdgeBounds;
        public DisabledEdge mDisabledEdge;
        public Rect mLeftEdgeBounds;
        public Rect mRightEdgeBounds;
        public Rect mTopEdgeBounds;

        public final boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            if (obj instanceof TaskEdges) {
                TaskEdges taskEdges = (TaskEdges) obj;
                if (this.mTopEdgeBounds.equals(taskEdges.mTopEdgeBounds) && this.mLeftEdgeBounds.equals(taskEdges.mLeftEdgeBounds) && this.mRightEdgeBounds.equals(taskEdges.mRightEdgeBounds) && this.mBottomEdgeBounds.equals(taskEdges.mBottomEdgeBounds) && this.mDisabledEdge.equals(taskEdges.mDisabledEdge)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.mTopEdgeBounds, this.mLeftEdgeBounds, this.mRightEdgeBounds, this.mBottomEdgeBounds);
        }

        public final String toString() {
            return "TaskEdges for the top " + this.mTopEdgeBounds + " left " + this.mLeftEdgeBounds + " right " + this.mRightEdgeBounds + " bottom " + this.mBottomEdgeBounds;
        }

        public final void union(Region region) {
            DisabledEdge disabledEdge = this.mDisabledEdge;
            if (disabledEdge != DisabledEdge.RIGHT) {
                region.union(this.mRightEdgeBounds);
            }
            if (disabledEdge != DisabledEdge.LEFT) {
                region.union(this.mLeftEdgeBounds);
            }
            region.union(this.mTopEdgeBounds);
            region.union(this.mBottomEdgeBounds);
        }
    }

    public DragResizeWindowGeometry(int i, Size size, int i2, int i3, int i4, int i5, DisabledEdge disabledEdge) {
        this.mTaskCornerRadius = i;
        this.mTaskSize = size;
        this.mResizeHandleEdgeOutset = i2;
        this.mResizeHandleEdgeInset = i3;
        this.mLargeTaskCorners = new TaskCorners(i5, size);
        this.mFineTaskCorners = new TaskCorners(i4, size);
        TaskEdges taskEdges = new TaskEdges();
        taskEdges.mDisabledEdge = disabledEdge;
        int i6 = -i2;
        taskEdges.mTopEdgeBounds = new Rect(i6, i6, size.getWidth() + i2, i2);
        taskEdges.mLeftEdgeBounds = new Rect(i6, 0, i2, size.getHeight());
        taskEdges.mRightEdgeBounds = new Rect(size.getWidth() - i2, 0, size.getWidth() + i2, size.getHeight());
        taskEdges.mBottomEdgeBounds = new Rect(i6, size.getHeight() - i2, size.getWidth() + i2, size.getHeight() + i2);
        taskEdges.union(new Region());
        VarHandle.storeStoreFence();
        this.mTaskEdges = taskEdges;
    }

    public static int getResizeEdgeHandleSize(Resources resources) {
        return DesktopModeFlags.ENABLE_WINDOWING_EDGE_DRAG_RESIZE.isTrue() ? resources.getDimensionPixelSize(R.dimen.freeform_edge_handle_outset) : resources.getDimensionPixelSize(R.dimen.freeform_resize_handle);
    }

    public static boolean isEdgeResizePermitted(MotionEvent motionEvent) {
        return DesktopModeFlags.ENABLE_WINDOWING_EDGE_DRAG_RESIZE.isTrue() ? motionEvent.getToolType(0) == 2 || motionEvent.getToolType(0) == 3 || (motionEvent.isFromSource(8194) && motionEvent.getToolType(0) == 1) : motionEvent.getToolType(0) == 3;
    }

    public final int calculateCtrlType(float f, float f2, boolean z, boolean z2) {
        boolean zIsTrue = DesktopModeFlags.ENABLE_WINDOWING_EDGE_DRAG_RESIZE.isTrue();
        TaskCorners taskCorners = this.mFineTaskCorners;
        if (!zIsTrue) {
            return z ? taskCorners.calculateCornersCtrlType(f, f2) : calculateEdgeResizeCtrlType(f, f2);
        }
        int iCalculateCornersCtrlType = z ? this.mLargeTaskCorners.calculateCornersCtrlType(f, f2) : taskCorners.calculateCornersCtrlType(f, f2);
        return (iCalculateCornersCtrlType == 0 && z2) ? calculateEdgeResizeCtrlType(f, f2) : iCalculateCornersCtrlType;
    }

    public final int calculateEdgeResizeCtrlType(float f, float f2) {
        int width;
        int height;
        int i = this.mTaskCornerRadius;
        int i2 = f < ((float) i) ? 1 : 0;
        if (f > this.mTaskSize.getWidth() - i) {
            i2 |= 2;
        }
        if (f2 < i) {
            i2 |= 4;
        }
        if (f2 > this.mTaskSize.getHeight() - i) {
            i2 |= 8;
        }
        if ((i2 & 3) == 0 || (i2 & 12) == 0) {
            int i3 = this.mResizeHandleEdgeInset;
            if (f > i3 && f2 > i3 && f < this.mTaskSize.getWidth() - i3 && f2 < this.mTaskSize.getHeight() - i3) {
                return 0;
            }
        } else {
            if (i2 == 5) {
                width = i;
                height = width;
            } else if (i2 == 6) {
                width = this.mTaskSize.getWidth() - i;
                height = i;
            } else if (i2 == 9) {
                height = this.mTaskSize.getHeight() - i;
                width = i;
            } else {
                if (i2 != 10) {
                    throw new IllegalArgumentException("ctrlType should be complex, but it's 0x" + Integer.toHexString(i2));
                }
                width = this.mTaskSize.getWidth() - i;
                height = this.mTaskSize.getHeight() - i;
            }
            Point point = new Point(width, height);
            double dHypot = Math.hypot(f - point.x, f2 - point.y);
            if (dHypot >= this.mResizeHandleEdgeOutset + i || dHypot < i) {
                return 0;
            }
        }
        return i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof DragResizeWindowGeometry) {
            DragResizeWindowGeometry dragResizeWindowGeometry = (DragResizeWindowGeometry) obj;
            if (this.mTaskCornerRadius == dragResizeWindowGeometry.mTaskCornerRadius && this.mTaskSize.equals(dragResizeWindowGeometry.mTaskSize) && this.mResizeHandleEdgeOutset == dragResizeWindowGeometry.mResizeHandleEdgeOutset && this.mResizeHandleEdgeInset == dragResizeWindowGeometry.mResizeHandleEdgeInset && this.mFineTaskCorners.equals(dragResizeWindowGeometry.mFineTaskCorners) && this.mLargeTaskCorners.equals(dragResizeWindowGeometry.mLargeTaskCorners) && this.mTaskEdges.equals(dragResizeWindowGeometry.mTaskEdges)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.mTaskCornerRadius), this.mTaskSize, Integer.valueOf(this.mResizeHandleEdgeOutset), Integer.valueOf(this.mResizeHandleEdgeInset), this.mFineTaskCorners, this.mLargeTaskCorners, this.mTaskEdges);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        r8 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean shouldHandleEvent(android.view.MotionEvent r7, android.graphics.Point r8) {
        /*
            r6 = this;
            r0 = 0
            float r1 = r7.getX(r0)
            int r2 = r8.x
            float r2 = (float) r2
            float r1 = r1 + r2
            float r2 = r7.getY(r0)
            int r8 = r8.y
            float r8 = (float) r8
            float r2 = r2 + r8
            android.window.DesktopModeFlags r8 = android.window.DesktopModeFlags.ENABLE_WINDOWING_EDGE_DRAG_RESIZE
            boolean r8 = r8.isTrue()
            r3 = 4098(0x1002, float:5.743E-42)
            r4 = 1
            com.android.wm.shell.windowdecor.DragResizeWindowGeometry$TaskCorners r5 = r6.mFineTaskCorners
            if (r8 == 0) goto L49
            int r8 = r7.getSource()
            r8 = r8 & r3
            if (r8 != r3) goto L31
            com.android.wm.shell.windowdecor.DragResizeWindowGeometry$TaskCorners r8 = r6.mLargeTaskCorners
            int r8 = r8.calculateCornersCtrlType(r1, r2)
            if (r8 == 0) goto L2f
        L2d:
            r8 = r4
            goto L38
        L2f:
            r8 = r0
            goto L38
        L31:
            int r8 = r5.calculateCornersCtrlType(r1, r2)
            if (r8 == 0) goto L2f
            goto L2d
        L38:
            if (r8 != 0) goto L48
            boolean r7 = isEdgeResizePermitted(r7)
            if (r7 == 0) goto L48
            int r6 = r6.calculateEdgeResizeCtrlType(r1, r2)
            if (r6 == 0) goto L47
            return r4
        L47:
            return r0
        L48:
            return r8
        L49:
            int r7 = r7.getSource()
            r7 = r7 & r3
            if (r7 != r3) goto L58
            int r6 = r5.calculateCornersCtrlType(r1, r2)
            if (r6 == 0) goto L57
            return r4
        L57:
            return r0
        L58:
            int r6 = r6.calculateEdgeResizeCtrlType(r1, r2)
            if (r6 == 0) goto L5f
            return r4
        L5f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DragResizeWindowGeometry.shouldHandleEvent(android.view.MotionEvent, android.graphics.Point):boolean");
    }
}
