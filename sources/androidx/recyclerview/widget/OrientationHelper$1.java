package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OrientationHelper$1 {
    public final /* synthetic */ int $r8$classId;
    public final RecyclerView.LayoutManager mLayoutManager;
    public int mLastTotalSpace = ConstraintSet.Layout.UNSET_GONE_MARGIN;
    public final Rect mTmpRect = new Rect();

    public OrientationHelper$1(RecyclerView.LayoutManager layoutManager, int i) {
        this.$r8$classId = i;
        this.mLayoutManager = layoutManager;
    }

    public static OrientationHelper$1 createOrientationHelper(RecyclerView.LayoutManager layoutManager, int i) {
        if (i == 0) {
            return new OrientationHelper$1(layoutManager, 0);
        }
        if (i == 1) {
            return new OrientationHelper$1(layoutManager, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public final int getDecoratedEnd(View view) {
        int decoratedRight;
        int i;
        switch (this.$r8$classId) {
            case 0:
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                decoratedRight = this.mLayoutManager.getDecoratedRight(view);
                i = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                break;
            default:
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) view.getLayoutParams();
                decoratedRight = this.mLayoutManager.getDecoratedBottom(view);
                i = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                break;
        }
        return decoratedRight + i;
    }

    public final int getDecoratedMeasurement(View view) {
        int decoratedMeasuredWidth;
        int i;
        switch (this.$r8$classId) {
            case 0:
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                this.mLayoutManager.getClass();
                decoratedMeasuredWidth = RecyclerView.LayoutManager.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                break;
            default:
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) view.getLayoutParams();
                this.mLayoutManager.getClass();
                decoratedMeasuredWidth = RecyclerView.LayoutManager.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                break;
        }
        return decoratedMeasuredWidth + i;
    }

    public final int getDecoratedMeasurementInOther(View view) {
        int decoratedMeasuredHeight;
        int i;
        switch (this.$r8$classId) {
            case 0:
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                this.mLayoutManager.getClass();
                decoratedMeasuredHeight = RecyclerView.LayoutManager.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                i = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                break;
            default:
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) view.getLayoutParams();
                this.mLayoutManager.getClass();
                decoratedMeasuredHeight = RecyclerView.LayoutManager.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                break;
        }
        return decoratedMeasuredHeight + i;
    }

    public final int getDecoratedStart(View view) {
        int decoratedLeft;
        int i;
        switch (this.$r8$classId) {
            case 0:
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                decoratedLeft = this.mLayoutManager.getDecoratedLeft(view);
                i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                break;
            default:
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) view.getLayoutParams();
                decoratedLeft = this.mLayoutManager.getDecoratedTop(view);
                i = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                break;
        }
        return decoratedLeft - i;
    }

    public final int getEnd() {
        switch (this.$r8$classId) {
            case 0:
                return this.mLayoutManager.mWidth;
            default:
                return this.mLayoutManager.mHeight;
        }
    }

    public final int getEndAfterPadding() {
        int i;
        int paddingRight;
        switch (this.$r8$classId) {
            case 0:
                RecyclerView.LayoutManager layoutManager = this.mLayoutManager;
                i = layoutManager.mWidth;
                paddingRight = layoutManager.getPaddingRight();
                break;
            default:
                RecyclerView.LayoutManager layoutManager2 = this.mLayoutManager;
                i = layoutManager2.mHeight;
                paddingRight = layoutManager2.getPaddingBottom();
                break;
        }
        return i - paddingRight;
    }

    public final int getEndPadding() {
        switch (this.$r8$classId) {
            case 0:
                return this.mLayoutManager.getPaddingRight();
            default:
                return this.mLayoutManager.getPaddingBottom();
        }
    }

    public final int getMode() {
        switch (this.$r8$classId) {
            case 0:
                return this.mLayoutManager.mWidthMode;
            default:
                return this.mLayoutManager.mHeightMode;
        }
    }

    public final int getStartAfterPadding() {
        switch (this.$r8$classId) {
            case 0:
                return this.mLayoutManager.getPaddingLeft();
            default:
                return this.mLayoutManager.getPaddingTop();
        }
    }

    public final int getTotalSpace() {
        int paddingLeft;
        int paddingRight;
        switch (this.$r8$classId) {
            case 0:
                RecyclerView.LayoutManager layoutManager = this.mLayoutManager;
                paddingLeft = layoutManager.mWidth - layoutManager.getPaddingLeft();
                paddingRight = layoutManager.getPaddingRight();
                break;
            default:
                RecyclerView.LayoutManager layoutManager2 = this.mLayoutManager;
                paddingLeft = layoutManager2.mHeight - layoutManager2.getPaddingTop();
                paddingRight = layoutManager2.getPaddingBottom();
                break;
        }
        return paddingLeft - paddingRight;
    }

    public final int getTransformedEndWithDecoration(View view) {
        switch (this.$r8$classId) {
            case 0:
                this.mLayoutManager.getTransformedBoundingBox(this.mTmpRect, view);
                return this.mTmpRect.right;
            default:
                this.mLayoutManager.getTransformedBoundingBox(this.mTmpRect, view);
                return this.mTmpRect.bottom;
        }
    }

    public final int getTransformedStartWithDecoration(View view) {
        switch (this.$r8$classId) {
            case 0:
                this.mLayoutManager.getTransformedBoundingBox(this.mTmpRect, view);
                return this.mTmpRect.left;
            default:
                this.mLayoutManager.getTransformedBoundingBox(this.mTmpRect, view);
                return this.mTmpRect.top;
        }
    }

    public final void offsetChildren(int i) {
        switch (this.$r8$classId) {
            case 0:
                this.mLayoutManager.offsetChildrenHorizontal(i);
                break;
            default:
                this.mLayoutManager.offsetChildrenVertical(i);
                break;
        }
    }
}
