package com.android.launcher3.icons;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.launcher3.icons.BaseIconFactory;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BubbleIconFactory extends BaseIconFactory {
    public final BaseIconFactory mBadgeFactory;
    public final int mRingColor;
    public final int mRingWidth;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class CircularAdaptiveIcon extends AdaptiveIconDrawable {
        public final Path mPath;

        public CircularAdaptiveIcon(Drawable drawable, Drawable drawable2) {
            super(drawable, drawable2);
            this.mPath = new Path();
        }

        @Override // android.graphics.drawable.AdaptiveIconDrawable, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            int iSave = canvas.save();
            canvas.clipPath(getIconMask());
            Drawable background = getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            Drawable foreground = getForeground();
            if (foreground != null) {
                foreground.draw(canvas);
            }
            canvas.restoreToCount(iSave);
        }

        @Override // android.graphics.drawable.AdaptiveIconDrawable
        public final Path getIconMask() {
            this.mPath.reset();
            Rect bounds = getBounds();
            this.mPath.addOval(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
            return this.mPath;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CircularRingDrawable extends CircularAdaptiveIcon {
        public final Drawable mDr;
        public final Rect mInnerBounds;

        public CircularRingDrawable(Drawable drawable) {
            super(null, null);
            this.mInnerBounds = new Rect();
            this.mDr = drawable;
        }

        @Override // com.android.launcher3.icons.BubbleIconFactory.CircularAdaptiveIcon, android.graphics.drawable.AdaptiveIconDrawable, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            int iSave = canvas.save();
            canvas.clipPath(getIconMask());
            canvas.drawColor(BubbleIconFactory.this.mRingColor);
            this.mInnerBounds.set(getBounds());
            Rect rect = this.mInnerBounds;
            int i = BubbleIconFactory.this.mRingWidth;
            rect.inset(i, i);
            Rect rect2 = this.mInnerBounds;
            canvas.translate(rect2.left, rect2.top);
            this.mDr.setBounds(0, 0, this.mInnerBounds.width(), this.mInnerBounds.height());
            this.mDr.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    public BubbleIconFactory(Context context, int i, int i2, int i3, int i4) {
        super(context.getResources().getConfiguration().densityDpi, i, context);
        this.mRingColor = i3;
        this.mRingWidth = i4;
        this.mBadgeFactory = new BaseIconFactory(context.getResources().getConfiguration().densityDpi, i2, context);
    }

    public final BitmapInfo getBadgeBitmap(Drawable drawable, UserHandle userHandle, boolean z) {
        if (drawable instanceof AdaptiveIconDrawable) {
            AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) drawable;
            drawable = new CircularAdaptiveIcon(adaptiveIconDrawable.getBackground(), adaptiveIconDrawable.getForeground());
        }
        if (z) {
            drawable = new CircularRingDrawable(drawable);
        }
        BaseIconFactory baseIconFactory = this.mBadgeFactory;
        BaseIconFactory.IconOptions iconOptions = new BaseIconFactory.IconOptions();
        iconOptions.setBitmapGenerationMode(1);
        iconOptions.wrapNonAdaptiveIcon = false;
        iconOptions.userHandle = userHandle;
        return baseIconFactory.createBadgedIconBitmap(drawable, iconOptions);
    }
}
