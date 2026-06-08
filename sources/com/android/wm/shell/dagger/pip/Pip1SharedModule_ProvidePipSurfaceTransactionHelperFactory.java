package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import com.android.wm.shell.R;
import com.android.wm.shell.common.BoxShadowHelper;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip1SharedModule_ProvidePipSurfaceTransactionHelperFactory implements Provider {
    public static PipSurfaceTransactionHelper providePipSurfaceTransactionHelper(Context context) {
        PipSurfaceTransactionHelper pipSurfaceTransactionHelper = new PipSurfaceTransactionHelper();
        pipSurfaceTransactionHelper.mTmpTransform = new Matrix();
        pipSurfaceTransactionHelper.mTmpFloat9 = new float[9];
        pipSurfaceTransactionHelper.mTmpSourceRectF = new RectF();
        pipSurfaceTransactionHelper.mTmpDestinationRectF = new RectF();
        pipSurfaceTransactionHelper.mTmpDestinationRect = new Rect();
        pipSurfaceTransactionHelper.mCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.pip_corner_radius);
        pipSurfaceTransactionHelper.mShadowRadius = context.getResources().getDimensionPixelSize(R.dimen.pip_shadow_radius);
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            pipSurfaceTransactionHelper.mBoxShadowSettings = BoxShadowHelper.getBoxShadowSettings(context, new int[]{R.style.BoxShadowParamsPIPDark1, R.style.BoxShadowParamsPIPDark2});
            pipSurfaceTransactionHelper.mBorderSettings = BoxShadowHelper.getBorderSettings(R.style.BorderSettingsPIPDark, context);
        } else {
            pipSurfaceTransactionHelper.mBoxShadowSettings = BoxShadowHelper.getBoxShadowSettings(context, new int[]{R.style.BoxShadowParamsPIPLight1, R.style.BoxShadowParamsPIPLight2});
            pipSurfaceTransactionHelper.mBorderSettings = BoxShadowHelper.getBorderSettings(R.style.BorderSettingsPIPLight, context);
        }
        VarHandle.storeStoreFence();
        return pipSurfaceTransactionHelper;
    }
}
