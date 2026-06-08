package com.android.systemui.statusbar.notification.stack;

import android.graphics.Rect;
import android.util.IndentingPrintWriter;
import com.android.systemui.statusbar.notification.row.ActivatableNotificationView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import java.io.PrintWriter;
import java.util.Locale;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ NotificationStackScrollLayout f$0;
    public /* synthetic */ IndentingPrintWriter f$1;
    public /* synthetic */ String[] f$2;

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect;
        int i;
        int i2;
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0;
        PrintWriter printWriter = this.f$1;
        String[] strArr = this.f$2;
        int i3 = NotificationStackScrollLayout.$r8$clinit;
        int childCount = notificationStackScrollLayout.getChildCount();
        printWriter.println("Number of children: " + childCount);
        printWriter.println();
        for (int i4 = 0; i4 < childCount; i4++) {
            ExpandableView expandableView = (ExpandableView) notificationStackScrollLayout.getChildAt(i4);
            printWriter.println();
            if (expandableView instanceof ActivatableNotificationView) {
                ActivatableNotificationView activatableNotificationView = (ActivatableNotificationView) expandableView;
                if (activatableNotificationView.mDrawingAppearAnimation) {
                    StringBuilder sb = new StringBuilder();
                    if (activatableNotificationView.mHasCustomOutline && ((i = (rect = activatableNotificationView.mOutlineRect).top) < 0 || (i2 = rect.bottom) < 0 || i2 <= i)) {
                        sb.append(" invalidOutline:(");
                        sb.append(rect.top);
                        sb.append(",");
                        sb.append(rect.bottom);
                        sb.append(")");
                        printWriter.print(" [!] Animating INVALID OUTLINE: " + (activatableNotificationView instanceof ExpandableNotificationRow ? ((ExpandableNotificationRow) activatableNotificationView).mKey : expandableView.toString()));
                        printWriter.print(" appearFraction: ".concat(String.format(Locale.US, "%.3f", Float.valueOf(activatableNotificationView.mAppearAnimationFraction))));
                        printWriter.print(sb);
                        printWriter.println();
                    }
                }
            }
            expandableView.dump(printWriter, strArr);
            printWriter.println();
        }
        int transientViewCount = notificationStackScrollLayout.getTransientViewCount();
        printWriter.println("Transient Views: " + transientViewCount);
        for (int i5 = 0; i5 < transientViewCount; i5++) {
            ((ExpandableView) notificationStackScrollLayout.getTransientView(i5)).dump(printWriter, strArr);
        }
        NotificationSwipeHelper notificationSwipeHelper = notificationStackScrollLayout.mSwipeHelper;
        ExpandableView expandableView2 = notificationSwipeHelper.mIsSwiping ? notificationSwipeHelper.mTouchedView : null;
        printWriter.println("Swiped view: " + expandableView2);
        if (expandableView2 != null) {
            expandableView2.dump(printWriter, strArr);
        }
    }
}
