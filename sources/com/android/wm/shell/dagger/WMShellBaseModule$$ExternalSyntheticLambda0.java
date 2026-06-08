package com.android.wm.shell.dagger;

import com.android.wm.shell.appzoomout.AppZoomOutController;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WMShellBaseModule$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ WMShellBaseModule$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((RecentTasksController) obj).mImpl;
            case 1:
                return ((BubbleController) obj).asBubbles();
            case 2:
                return ((AppZoomOutController) obj).mImpl;
            case 3:
                return ((SplitScreenController) obj).mImpl;
            case 4:
                return ((BackAnimationController) obj).mBackAnimation;
            case 5:
                return ((AppHandleNotifier) obj).appHandleImpl;
            case 6:
                return ((OneHandedController) obj).mImpl;
            default:
                return ((DesktopTasksController) obj).desktopMode;
        }
    }
}
