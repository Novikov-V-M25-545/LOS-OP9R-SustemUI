package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RoundedBitmapDrawableFactory {
    public static RoundedBitmapDrawable21 create(Resources resources, Bitmap bitmap) {
        RoundedBitmapDrawable21 roundedBitmapDrawable21 = new RoundedBitmapDrawable21();
        roundedBitmapDrawable21.mTargetDensity = 160;
        roundedBitmapDrawable21.mGravity = 119;
        roundedBitmapDrawable21.mPaint = new Paint(3);
        roundedBitmapDrawable21.mShaderMatrix = new Matrix();
        roundedBitmapDrawable21.mDstRect = new Rect();
        roundedBitmapDrawable21.mDstRectF = new RectF();
        roundedBitmapDrawable21.mApplyGravity = true;
        if (resources != null) {
            roundedBitmapDrawable21.mTargetDensity = resources.getDisplayMetrics().densityDpi;
        }
        roundedBitmapDrawable21.mBitmap = bitmap;
        if (bitmap != null) {
            roundedBitmapDrawable21.mBitmapWidth = bitmap.getScaledWidth(roundedBitmapDrawable21.mTargetDensity);
            roundedBitmapDrawable21.mBitmapHeight = bitmap.getScaledHeight(roundedBitmapDrawable21.mTargetDensity);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            roundedBitmapDrawable21.mBitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            roundedBitmapDrawable21.mBitmapHeight = -1;
            roundedBitmapDrawable21.mBitmapWidth = -1;
            roundedBitmapDrawable21.mBitmapShader = null;
        }
        VarHandle.storeStoreFence();
        return roundedBitmapDrawable21;
    }
}
