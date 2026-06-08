package com.android.wm.shell.desktopmode;

import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import com.android.wm.shell.R;
import com.android.wm.shell.desktopmode.DesktopTaskPosition;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DesktopTaskPositionKt {
    public static final void cascadeWindow(Resources resources, Rect rect, Rect rect2, Rect rect3) {
        Rect rect4 = new Rect(rect3);
        DesktopTaskPosition desktopTaskPosition = getDesktopTaskPosition(rect, rect2);
        DesktopTaskPosition.Center center = DesktopTaskPosition.Center.INSTANCE;
        Point topLeftCoordinates = center.getTopLeftCoordinates(rect, rect4);
        rect4.offsetTo(topLeftCoordinates.x, topLeftCoordinates.y);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.freeform_required_visible_empty_space_in_header);
        boolean z = rect4.left - rect2.left > dimensionPixelSize;
        boolean z2 = rect4.top - rect2.top > dimensionPixelSize;
        boolean z3 = rect2.right - rect4.right > dimensionPixelSize;
        boolean z4 = rect2.bottom - rect4.bottom > dimensionPixelSize;
        if ((!z && !z2 && !z3 && !z4) || !center.equals(desktopTaskPosition)) {
            topLeftCoordinates = desktopTaskPosition.next().getTopLeftCoordinates(rect, rect3);
        }
        rect3.offsetTo(topLeftCoordinates.x, topLeftCoordinates.y);
    }

    public static final DesktopTaskPosition getDesktopTaskPosition(Rect rect, Rect rect2) {
        int i = rect.top;
        int i2 = rect2.top;
        if (i == i2 && rect.left == rect2.left && rect.bottom != rect2.bottom) {
            return DesktopTaskPosition.TopLeft.INSTANCE;
        }
        if (i == i2 && rect.right == rect2.right && rect.bottom != rect2.bottom) {
            return DesktopTaskPosition.TopRight.INSTANCE;
        }
        int i3 = rect.bottom;
        int i4 = rect2.bottom;
        return (i3 == i4 && rect.left == rect2.left && i != i2) ? DesktopTaskPosition.BottomLeft.INSTANCE : (i3 == i4 && rect.right == rect2.right && i != i2) ? DesktopTaskPosition.BottomRight.INSTANCE : DesktopTaskPosition.Center.INSTANCE;
    }
}
