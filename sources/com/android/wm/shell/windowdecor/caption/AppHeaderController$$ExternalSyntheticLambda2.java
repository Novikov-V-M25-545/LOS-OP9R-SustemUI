package com.android.wm.shell.windowdecor.caption;

import android.graphics.Point;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppHeaderController$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ AppHeaderController f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AppHeaderController appHeaderController = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        appHeaderController.getClass();
        Point point = new Point();
        DisplayLayout displayLayout = appHeaderController.displayController.getDisplayLayout(appHeaderController.taskInfo.displayId);
        if (displayLayout == null) {
            return point;
        }
        int i = displayLayout.mWidth;
        int i2 = displayLayout.mHeight;
        int captionHeight = appHeaderController.getCaptionHeight();
        AppHeaderViewHolder appHeaderViewHolder = appHeaderController.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        int[] iArr = new int[2];
        appHeaderViewHolder.maximizeWindowButton.getLocationInWindow(iArr);
        int i3 = appHeaderController.taskInfo.positionInParent.x + iArr[0];
        AppHeaderViewHolder appHeaderViewHolder2 = appHeaderController.viewHolder;
        int width = i3 - ((iIntValue - (appHeaderViewHolder2 != null ? appHeaderViewHolder2 : null).maximizeButtonView.getWidth()) / 2);
        int i4 = appHeaderController.taskInfo.positionInParent.y + captionHeight;
        int i5 = i4 + iIntValue2;
        int i6 = width >= 0 ? width + iIntValue > i ? i - iIntValue : width : 0;
        if (i5 > i2) {
            i4 = i2 - iIntValue2;
        }
        return new Point(i6, i4);
    }
}
