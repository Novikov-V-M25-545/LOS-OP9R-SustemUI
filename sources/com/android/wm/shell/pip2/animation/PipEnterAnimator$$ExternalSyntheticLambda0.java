package com.android.wm.shell.pip2.animation;

import android.R;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.pip2.animation.PipEnterAnimator;
import com.android.wm.shell.pip2.phone.PipAppIconOverlay;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipEnterAnimator$$ExternalSyntheticLambda0 implements PipEnterAnimator.PipAppIconOverlaySupplier {
    public /* synthetic */ PipEnterAnimator f$0;

    @Override // com.android.wm.shell.pip2.animation.PipEnterAnimator.PipAppIconOverlaySupplier
    public final PipAppIconOverlay get(Context context, Rect rect, Rect rect2, ActivityInfo activityInfo, int i) {
        if (activityInfo == null) {
            if (!ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                return null;
            }
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5753336232429472624L, 0, "PipEnterAnimator");
            return null;
        }
        Drawable icon = new IconProvider(context).getIcon(activityInfo);
        PipAppIconOverlay pipAppIconOverlay = new PipAppIconOverlay();
        pipAppIconOverlay.mTmpTransform = new Matrix();
        pipAppIconOverlay.mTmpFloat9 = new float[9];
        int iMin = Math.min((int) TypedValue.applyDimension(1, 72.0f, context.getResources().getDisplayMetrics()), i);
        int iMax = Math.max(Math.max(rect.width(), rect.height()), Math.max(rect2.width(), rect2.height())) + 1;
        int i2 = iMax >> 1;
        pipAppIconOverlay.mOverlayHalfSize = i2;
        pipAppIconOverlay.mBitmap = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas();
        canvas.setBitmap(pipAppIconOverlay.mBitmap);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.colorBackground});
        try {
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            canvas.drawRGB(Color.red(color), Color.green(color), Color.blue(color));
            typedArrayObtainStyledAttributes.recycle();
            int i3 = iMin / 2;
            int i4 = i2 - i3;
            int i5 = i3 + i2;
            icon.setBounds(new Rect(i4, i4, i5, i5));
            icon.draw(canvas);
            Bitmap bitmap = pipAppIconOverlay.mBitmap;
            pipAppIconOverlay.mBitmap = bitmap.copy(Bitmap.Config.HARDWARE, false);
            bitmap.recycle();
            pipAppIconOverlay.mLeash = new SurfaceControl.Builder().setCallsite(PipAppIconOverlay.TAG).setName("PipContentOverlay").build();
            VarHandle.storeStoreFence();
            return pipAppIconOverlay;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
