package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RoundedCornersSurface extends WindowlessWindowManager {
    public SurfaceControl leash;
    public final View leftBottomRoundedCorner;
    public final View leftTopRoundedCorner;
    public final Rect letterboxBounds;
    public final View rightBottomRoundedCorner;
    public final View rightTopRoundedCorner;
    public final SyncTransactionQueue syncQueue;
    public SurfaceControlViewHost viewHost;

    public static void setCornersVisibility(View view, ShellExecutor shellExecutor, boolean z) {
        Drawable background = view.getBackground();
        if (background instanceof LetterboxRoundedCornersDrawable) {
        }
    }

    public abstract WindowManager.LayoutParams getRoundedCornersViewWindowLayoutParams();
}
