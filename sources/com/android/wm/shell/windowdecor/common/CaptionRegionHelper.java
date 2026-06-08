package com.android.wm.shell.windowdecor.common;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import androidx.appcompat.widget.MenuPopupWindow$$ExternalSyntheticOutline0;
import com.android.wm.shell.windowdecor.caption.OccludingElement;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CaptionRegionHelper {
    public static Rect calculateBoundingRectLocal(OccludingElement occludingElement, Rect rect, Context context) {
        boolean z = MenuPopupWindow$$ExternalSyntheticOutline0.m(context) == 1;
        OccludingElement.Alignment alignment = occludingElement.alignment;
        int i = occludingElement.width;
        int iOrdinal = alignment.ordinal();
        if (iOrdinal == 0) {
            return z ? new Rect(rect.width() - i, 0, rect.width(), rect.height()) : new Rect(0, 0, i, rect.height());
        }
        if (iOrdinal == 1) {
            return z ? new Rect(0, 0, i, rect.height()) : new Rect(rect.width() - i, 0, rect.width(), rect.height());
        }
        throw new NoWhenBranchMatchedException();
    }

    public static Region calculateBoundingRectsRegion(List list, Context context, Rect rect) {
        Region regionObtain = Region.obtain();
        if (list.isEmpty()) {
            regionObtain.set(rect);
            return regionObtain;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Rect rectCalculateBoundingRectLocal = calculateBoundingRectLocal((OccludingElement) it.next(), rect, context);
            rectCalculateBoundingRectLocal.offset(rect.left, rect.top);
            regionObtain.union(rectCalculateBoundingRectLocal);
        }
        return regionObtain;
    }

    public static final Region calculateLimitedTouchableRegion(Context context, ActivityManager.RunningTaskInfo runningTaskInfo, Region region, List list, Rect rect) {
        if (!TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo)) {
            return null;
        }
        Point point = runningTaskInfo.positionInParent;
        point.getClass();
        Rect rect2 = new Rect(rect);
        rect2.offsetTo(point.x, point.y);
        Region regionCalculateBoundingRectsRegion = calculateBoundingRectsRegion(list, context, rect2);
        Region regionObtain = Region.obtain();
        regionObtain.set(rect2);
        Region.Op op = Region.Op.DIFFERENCE;
        regionObtain.op(regionCalculateBoundingRectsRegion, op);
        Region regionObtain2 = Region.obtain();
        regionObtain2.set(regionObtain);
        regionObtain2.op(region, Region.Op.INTERSECT);
        Region regionObtain3 = Region.obtain();
        regionObtain3.set(rect2);
        regionObtain3.op(regionObtain2, op);
        regionObtain3.translate(-point.x, -point.y);
        regionCalculateBoundingRectsRegion.recycle();
        regionObtain.recycle();
        regionObtain2.recycle();
        return regionObtain3;
    }
}
