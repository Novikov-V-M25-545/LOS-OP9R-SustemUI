package com.android.wm.shell.windowdecor;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.widget.ImageButton;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecoration$$ExternalSyntheticLambda12 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopModeWindowDecoration f$0;

    public /* synthetic */ DesktopModeWindowDecoration$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        DesktopModeWindowDecoration desktopModeWindowDecoration = this.f$0;
        switch (i) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                Bitmap bitmap = (Bitmap) obj2;
                AppHeaderViewHolder appHeaderViewHolderAsAppHeader = DesktopModeWindowDecoration.asAppHeader(desktopModeWindowDecoration.mWindowDecorViewHolder);
                if (appHeaderViewHolderAsAppHeader != null) {
                    appHeaderViewHolderAsAppHeader.setAppName(charSequence);
                    appHeaderViewHolderAsAppHeader.appIconImageView.setImageBitmap(bitmap);
                    if (desktopModeWindowDecoration.mDesktopState.canEnterDesktopMode() && DesktopModeWindowDecoration.isEducationOrHandleReportingEnabled()) {
                        desktopModeWindowDecoration.notifyCaptionStateChanged$1();
                    }
                }
                return Unit.INSTANCE;
            default:
                desktopModeWindowDecoration.getClass();
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                Point point = new Point();
                desktopModeWindowDecoration.mContext.getResources();
                DisplayLayout displayLayout = desktopModeWindowDecoration.mDisplayController.getDisplayLayout(desktopModeWindowDecoration.mTaskInfo.displayId);
                if (displayLayout == null) {
                    return point;
                }
                int i2 = displayLayout.mWidth;
                int i3 = displayLayout.mHeight;
                int captionHeight = desktopModeWindowDecoration.getCaptionHeight(desktopModeWindowDecoration.mTaskInfo.getWindowingMode());
                ImageButton imageButton = (ImageButton) ((WindowDecorLinearLayout) desktopModeWindowDecoration.mResult.mRootView).findViewById(R.id.maximize_window);
                int[] iArr = new int[2];
                imageButton.getLocationInWindow(iArr);
                int width = (desktopModeWindowDecoration.mPositionInParent.x + iArr[0]) - ((iIntValue - imageButton.getWidth()) / 2);
                int i4 = desktopModeWindowDecoration.mPositionInParent.y + captionHeight;
                int i5 = i4 + iIntValue2;
                int i6 = width >= 0 ? width + iIntValue > i2 ? i2 - iIntValue : width : 0;
                if (i5 > i3) {
                    i4 = i3 - iIntValue2;
                }
                return new Point(i6, i4);
        }
    }
}
