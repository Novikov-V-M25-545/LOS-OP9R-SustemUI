package com.android.systemui.people;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.core.graphics.drawable.RoundedBitmapDrawable21;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeopleStoryIconFactory$PeopleStoryIconDrawable extends Drawable {
    public RoundedBitmapDrawable21 mAvatar;
    public Drawable mBadgeIcon;
    public float mDensity;
    public float mFullIconSize;
    public int mIconSize;
    public Paint mPriorityRingPaint;
    public boolean mShowImportantRing;
    public boolean mShowStoryRing;
    public Paint mStoryPaint;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float fMin = Math.min(bounds.height(), bounds.width()) / this.mFullIconSize;
        float f = this.mDensity;
        int i = (int) (f * 2.0f);
        int i2 = (int) (f * 2.0f);
        float f2 = i2;
        this.mPriorityRingPaint.setStrokeWidth(f2);
        this.mStoryPaint.setStrokeWidth(f2);
        int i3 = (int) (this.mFullIconSize * fMin);
        int i4 = i3 - (i * 2);
        if (this.mAvatar != null) {
            int i5 = i4 + i;
            if (this.mShowStoryRing) {
                float f3 = i3 / 2;
                canvas.drawCircle(f3, f3, (i4 - i2) / 2, this.mStoryPaint);
                int i6 = i2 + i;
                i += i6;
                i5 -= i6;
            }
            this.mAvatar.setBounds(i, i, i5, i5);
            this.mAvatar.draw(canvas);
        } else {
            Log.w("PeopleStoryIconFactory", "Null avatar icon");
        }
        int iMin = Math.min((int) (this.mDensity * 40.0f), (int) (((double) i4) / 2.4d));
        if (this.mBadgeIcon == null) {
            Log.w("PeopleStoryIconFactory", "Null badge icon");
            return;
        }
        int i7 = i3 - iMin;
        if (this.mShowImportantRing) {
            float f4 = (iMin / 2) + i7;
            canvas.drawCircle(f4, f4, (iMin - i2) / 2, this.mPriorityRingPaint);
            i7 += i2;
            i3 -= i2;
        }
        this.mBadgeIcon.setBounds(i7, i7, i3, i3);
        this.mBadgeIcon.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.mIconSize;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.mIconSize;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        RoundedBitmapDrawable21 roundedBitmapDrawable21 = this.mAvatar;
        if (roundedBitmapDrawable21 != null) {
            roundedBitmapDrawable21.setColorFilter(colorFilter);
        }
        Drawable drawable = this.mBadgeIcon;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }
}
