package com.android.wm.shell.common.split;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.RoundedCorner;
import android.view.View;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class DividerRoundedCorner extends View {
    public InvertedRoundedCornerDrawInfo mBottomLeftCorner;
    public InvertedRoundedCornerDrawInfo mBottomRightCorner;
    public final Paint mDividerBarBackground;
    public final int mDividerWidth;
    public boolean mIsLeftRightSplit;
    public int mRadiusResourceId;
    public final Point mStartPos;
    public InvertedRoundedCornerDrawInfo mTopLeftCorner;
    public InvertedRoundedCornerDrawInfo mTopRightCorner;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InvertedRoundedCornerDrawInfo {
        public final int mCornerPosition;
        public final Path mPath;
        public final int mRadius;

        /* JADX INFO: renamed from: -$$Nest$mcalculateStartPos, reason: not valid java name */
        public static void m2610$$Nest$mcalculateStartPos(InvertedRoundedCornerDrawInfo invertedRoundedCornerDrawInfo, Point point) {
            int i = invertedRoundedCornerDrawInfo.mRadius;
            int i2 = invertedRoundedCornerDrawInfo.mCornerPosition;
            DividerRoundedCorner dividerRoundedCorner = DividerRoundedCorner.this;
            int width = 0;
            if (dividerRoundedCorner.mIsLeftRightSplit) {
                point.x = (i2 == 0 || i2 == 3) ? (dividerRoundedCorner.getWidth() / 2) + (dividerRoundedCorner.mDividerWidth / 2) : ((dividerRoundedCorner.getWidth() / 2) - (dividerRoundedCorner.mDividerWidth / 2)) - i;
                if (i2 != 0 && i2 != 1) {
                    width = dividerRoundedCorner.getHeight() - i;
                }
                point.y = width;
                return;
            }
            if (i2 != 0 && i2 != 3) {
                width = dividerRoundedCorner.getWidth() - i;
            }
            point.x = width;
            point.y = (i2 == 0 || i2 == 1) ? (dividerRoundedCorner.mDividerWidth / 2) + (dividerRoundedCorner.getHeight() / 2) : ((dividerRoundedCorner.getHeight() / 2) - (dividerRoundedCorner.mDividerWidth / 2)) - i;
        }

        public InvertedRoundedCornerDrawInfo(int i) {
            Path path = new Path();
            this.mPath = path;
            this.mCornerPosition = i;
            if (DividerRoundedCorner.this.mRadiusResourceId == 0) {
                RoundedCorner roundedCorner = DividerRoundedCorner.this.getDisplay().getRoundedCorner(i);
                this.mRadius = roundedCorner == null ? 0 : roundedCorner.getRadius();
            } else {
                this.mRadius = ((View) DividerRoundedCorner.this).mContext.getResources().getDimensionPixelSize(DividerRoundedCorner.this.mRadiusResourceId);
            }
            Path path2 = new Path();
            float f = this.mRadius;
            Path.Direction direction = Path.Direction.CW;
            path2.addRect(0.0f, 0.0f, f, f, direction);
            Path path3 = new Path();
            path3.addCircle((i == 0 || i == 3) ? this.mRadius : 0.0f, (i == 0 || i == 1) ? this.mRadius : 0.0f, this.mRadius, direction);
            path.op(path2, path3, Path.Op.DIFFERENCE);
        }
    }

    public DividerRoundedCorner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mStartPos = new Point();
        this.mRadiusResourceId = 0;
        this.mDividerWidth = getResources().getDimensionPixelSize(R.dimen.split_divider_bar_width);
        Paint paint = new Paint();
        this.mDividerBarBackground = paint;
        paint.setColor(getResources().getColor(R.color.split_divider_background, null));
        paint.setFlags(1);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mTopLeftCorner = new InvertedRoundedCornerDrawInfo(0);
        this.mTopRightCorner = new InvertedRoundedCornerDrawInfo(1);
        this.mBottomLeftCorner = new InvertedRoundedCornerDrawInfo(3);
        this.mBottomRightCorner = new InvertedRoundedCornerDrawInfo(2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        InvertedRoundedCornerDrawInfo.m2610$$Nest$mcalculateStartPos(this.mTopLeftCorner, this.mStartPos);
        Point point = this.mStartPos;
        canvas.translate(point.x, point.y);
        canvas.drawPath(this.mTopLeftCorner.mPath, this.mDividerBarBackground);
        Point point2 = this.mStartPos;
        canvas.translate(-point2.x, -point2.y);
        InvertedRoundedCornerDrawInfo.m2610$$Nest$mcalculateStartPos(this.mTopRightCorner, this.mStartPos);
        Point point3 = this.mStartPos;
        canvas.translate(point3.x, point3.y);
        canvas.drawPath(this.mTopRightCorner.mPath, this.mDividerBarBackground);
        Point point4 = this.mStartPos;
        canvas.translate(-point4.x, -point4.y);
        InvertedRoundedCornerDrawInfo.m2610$$Nest$mcalculateStartPos(this.mBottomLeftCorner, this.mStartPos);
        Point point5 = this.mStartPos;
        canvas.translate(point5.x, point5.y);
        canvas.drawPath(this.mBottomLeftCorner.mPath, this.mDividerBarBackground);
        Point point6 = this.mStartPos;
        canvas.translate(-point6.x, -point6.y);
        InvertedRoundedCornerDrawInfo.m2610$$Nest$mcalculateStartPos(this.mBottomRightCorner, this.mStartPos);
        Point point7 = this.mStartPos;
        canvas.translate(point7.x, point7.y);
        canvas.drawPath(this.mBottomRightCorner.mPath, this.mDividerBarBackground);
        canvas.restore();
    }
}
