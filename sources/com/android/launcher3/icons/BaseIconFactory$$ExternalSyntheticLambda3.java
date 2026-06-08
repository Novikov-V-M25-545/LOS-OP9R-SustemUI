package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.systemui.plugins.DarkIconDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BaseIconFactory$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Drawable f$1;
    public /* synthetic */ BaseIconFactory.IconOptions f$2;
    public /* synthetic */ BaseIconFactory f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        Drawable drawable = this.f$1;
        BaseIconFactory.IconOptions iconOptions = this.f$2;
        BaseIconFactory baseIconFactory = this.f$3;
        Canvas canvas = (Canvas) obj;
        Bitmap bitmap = (Bitmap) obj2;
        if (z) {
            canvas.drawColor(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
        }
        drawable.draw(canvas);
        if (iconOptions.addShadows && bitmap != null && !z) {
            ShadowGenerator shadowGenerator = (ShadowGenerator) baseIconFactory.shadowGenerator$delegate.getValue();
            synchronized (shadowGenerator) {
                shadowGenerator.mBlurPaint.setMaskFilter(shadowGenerator.mDefaultBlurMaskFilter);
                Bitmap bitmapExtractAlpha = bitmap.extractAlpha(shadowGenerator.mBlurPaint, new int[2]);
                shadowGenerator.mDrawPaint.setAlpha(25);
                canvas.drawBitmap(bitmapExtractAlpha, r0[0], r0[1], shadowGenerator.mDrawPaint);
                shadowGenerator.mDrawPaint.setAlpha(7);
                canvas.drawBitmap(bitmapExtractAlpha, r0[0], (shadowGenerator.mIconSize * 0.020833334f) + r0[1], shadowGenerator.mDrawPaint);
            }
            drawable.draw(canvas);
        }
        return Unit.INSTANCE;
    }
}
