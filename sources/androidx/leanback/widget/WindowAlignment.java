package androidx.leanback.widget;

import androidx.constraintlayout.widget.ConstraintSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowAlignment {
    public Axis horizontal;
    public Axis mMainAxis;
    public Axis mSecondAxis;
    public Axis vertical;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Axis {
        public int mMaxScroll;
        public int mMinScroll;
        public int mMinEdge = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        public int mMaxEdge = Integer.MAX_VALUE;

        public final int getScroll(int i) {
            int i2;
            int i3;
            int i4 = (int) ((0 * 50.0f) / 100.0f);
            int i5 = this.mMinEdge;
            boolean z = i5 == Integer.MIN_VALUE;
            int i6 = this.mMaxEdge;
            boolean z2 = i6 == Integer.MAX_VALUE;
            return (z || i - i5 > i4) ? (z2 || i6 - i > 0 - i4) ? i - i4 : (z || i6 >= (i2 = this.mMinScroll)) ? i6 : i2 : (z2 || i5 <= (i3 = this.mMaxScroll)) ? i5 : i3;
        }

        public final String toString() {
            return " min:" + this.mMinEdge + " " + this.mMinScroll + " max:" + this.mMaxEdge + " " + this.mMaxScroll;
        }

        public final void updateMinMax(int i, int i2) {
            this.mMinEdge = i;
            this.mMaxEdge = i2;
            boolean z = i == Integer.MIN_VALUE;
            boolean z2 = i2 == Integer.MAX_VALUE;
            if (!z) {
                this.mMinScroll = i;
            }
            if (!z2) {
                this.mMaxScroll = i2;
            }
            if (z2 || z) {
                return;
            }
            this.mMaxScroll = Math.max(this.mMinScroll, this.mMaxScroll);
        }
    }

    public final String toString() {
        return "horizontal=" + this.horizontal + "; vertical=" + this.vertical;
    }
}
