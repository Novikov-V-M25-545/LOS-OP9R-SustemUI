package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Flow extends VirtualLayout {
    public ConstraintWidget[] mDisplayedWidgets;
    public int mHorizontalStyle = -1;
    public int mVerticalStyle = -1;
    public int mFirstHorizontalStyle = -1;
    public int mFirstVerticalStyle = -1;
    public int mLastHorizontalStyle = -1;
    public int mLastVerticalStyle = -1;
    public float mHorizontalBias = 0.5f;
    public float mVerticalBias = 0.5f;
    public float mFirstHorizontalBias = 0.5f;
    public float mFirstVerticalBias = 0.5f;
    public float mLastHorizontalBias = 0.5f;
    public float mLastVerticalBias = 0.5f;
    public int mHorizontalGap = 0;
    public int mVerticalGap = 0;
    public int mHorizontalAlign = 2;
    public int mVerticalAlign = 2;
    public int mWrapMode = 0;
    public int mMaxElementsWrap = -1;
    public int mOrientation = 0;
    public final ArrayList mChainList = new ArrayList();
    public ConstraintWidget[] mAlignedBiggestElementsInRows = null;
    public ConstraintWidget[] mAlignedBiggestElementsInCols = null;
    public int[] mAlignedDimensions = null;
    public int mDisplayedWidgetsCount = 0;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WidgetsList {
        public ConstraintAnchor mBottom;
        public ConstraintAnchor mLeft;
        public int mMax;
        public int mOrientation;
        public int mPaddingBottom;
        public int mPaddingLeft;
        public int mPaddingRight;
        public int mPaddingTop;
        public ConstraintAnchor mRight;
        public ConstraintAnchor mTop;
        public ConstraintWidget mBiggest = null;
        public int mBiggestDimension = 0;
        public int mWidth = 0;
        public int mHeight = 0;
        public int mStartIndex = 0;
        public int mCount = 0;
        public int mNbMatchConstraintsWidgets = 0;

        public WidgetsList(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2) {
            this.mOrientation = i;
            this.mLeft = constraintAnchor;
            this.mTop = constraintAnchor2;
            this.mRight = constraintAnchor3;
            this.mBottom = constraintAnchor4;
            this.mPaddingLeft = Flow.this.mResolvedPaddingLeft;
            this.mPaddingTop = Flow.this.mPaddingTop;
            this.mPaddingRight = Flow.this.mResolvedPaddingRight;
            this.mPaddingBottom = Flow.this.mPaddingBottom;
            this.mMax = i2;
        }

        public final void add(ConstraintWidget constraintWidget) {
            int i = this.mOrientation;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            Flow flow = Flow.this;
            if (i == 0) {
                int widgetWidth = flow.getWidgetWidth(constraintWidget, this.mMax);
                if (constraintWidget.mListDimensionBehaviors[0] == dimensionBehaviour) {
                    this.mNbMatchConstraintsWidgets++;
                    widgetWidth = 0;
                }
                this.mWidth = widgetWidth + (constraintWidget.mVisibility != 8 ? flow.mHorizontalGap : 0) + this.mWidth;
                int widgetHeight = flow.getWidgetHeight(constraintWidget, this.mMax);
                if (this.mBiggest == null || this.mBiggestDimension < widgetHeight) {
                    this.mBiggest = constraintWidget;
                    this.mBiggestDimension = widgetHeight;
                    this.mHeight = widgetHeight;
                }
            } else {
                int widgetWidth2 = flow.getWidgetWidth(constraintWidget, this.mMax);
                int widgetHeight2 = flow.getWidgetHeight(constraintWidget, this.mMax);
                if (constraintWidget.mListDimensionBehaviors[1] == dimensionBehaviour) {
                    this.mNbMatchConstraintsWidgets++;
                    widgetHeight2 = 0;
                }
                this.mHeight = widgetHeight2 + (constraintWidget.mVisibility != 8 ? flow.mVerticalGap : 0) + this.mHeight;
                if (this.mBiggest == null || this.mBiggestDimension < widgetWidth2) {
                    this.mBiggest = constraintWidget;
                    this.mBiggestDimension = widgetWidth2;
                    this.mWidth = widgetWidth2;
                }
            }
            this.mCount++;
        }

        public final void createConstraints(int i, boolean z, boolean z2) {
            Flow flow;
            int i2;
            int i3;
            ConstraintWidget constraintWidget;
            boolean z3;
            int i4;
            int i5;
            char c;
            float f;
            float f2;
            float f3;
            int i6;
            float f4;
            float f5;
            int i7;
            int i8 = this.mCount;
            int i9 = 0;
            while (true) {
                flow = Flow.this;
                if (i9 >= i8 || (i7 = this.mStartIndex + i9) >= flow.mDisplayedWidgetsCount) {
                    break;
                }
                ConstraintWidget constraintWidget2 = flow.mDisplayedWidgets[i7];
                if (constraintWidget2 != null) {
                    constraintWidget2.resetAnchors();
                }
                i9++;
            }
            if (i8 == 0 || this.mBiggest == null) {
                return;
            }
            boolean z4 = z2 && i == 0;
            int i10 = -1;
            int i11 = -1;
            for (int i12 = 0; i12 < i8; i12++) {
                int i13 = this.mStartIndex + (z ? (i8 - 1) - i12 : i12);
                if (i13 >= flow.mDisplayedWidgetsCount) {
                    break;
                }
                ConstraintWidget constraintWidget3 = flow.mDisplayedWidgets[i13];
                if (constraintWidget3 != null && constraintWidget3.mVisibility == 0) {
                    if (i10 == -1) {
                        i10 = i12;
                    }
                    i11 = i12;
                }
            }
            if (this.mOrientation == 0) {
                ConstraintWidget constraintWidget4 = this.mBiggest;
                constraintWidget4.mVerticalChainStyle = flow.mVerticalStyle;
                ConstraintAnchor constraintAnchor = constraintWidget4.mBottom;
                ConstraintAnchor constraintAnchor2 = constraintWidget4.mTop;
                int i14 = this.mPaddingTop;
                if (i > 0) {
                    i14 += flow.mVerticalGap;
                }
                constraintAnchor2.connect(this.mTop, i14);
                if (z2) {
                    constraintAnchor.connect(this.mBottom, this.mPaddingBottom);
                }
                if (i > 0) {
                    this.mTop.mOwner.mBottom.connect(constraintAnchor2, 0);
                }
                if (flow.mVerticalAlign != 3 || constraintWidget4.mHasBaseline) {
                    constraintWidget = constraintWidget4;
                } else {
                    for (int i15 = 0; i15 < i8; i15++) {
                        int i16 = this.mStartIndex + (z ? (i8 - 1) - i15 : i15);
                        if (i16 >= flow.mDisplayedWidgetsCount) {
                            break;
                        }
                        constraintWidget = flow.mDisplayedWidgets[i16];
                        if (constraintWidget.mHasBaseline) {
                            break;
                        }
                    }
                    constraintWidget = constraintWidget4;
                }
                int i17 = 0;
                ConstraintWidget constraintWidget5 = null;
                while (i17 < i8) {
                    int i18 = z ? (i8 - 1) - i17 : i17;
                    int i19 = this.mStartIndex + i18;
                    if (i19 >= flow.mDisplayedWidgetsCount) {
                        return;
                    }
                    ConstraintWidget constraintWidget6 = flow.mDisplayedWidgets[i19];
                    if (constraintWidget6 == null) {
                        i5 = i8;
                        z3 = z4;
                        i4 = i11;
                        c = 3;
                    } else {
                        ConstraintAnchor constraintAnchor3 = constraintWidget6.mBottom;
                        ConstraintAnchor constraintAnchor4 = constraintWidget6.mTop;
                        ConstraintAnchor constraintAnchor5 = constraintWidget6.mLeft;
                        z3 = z4;
                        if (i17 == 0) {
                            i4 = i11;
                            constraintWidget6.connect(constraintAnchor5, this.mLeft, this.mPaddingLeft);
                        } else {
                            i4 = i11;
                        }
                        if (i18 == 0) {
                            int i20 = flow.mHorizontalStyle;
                            if (z) {
                                f = 1.0f;
                                f2 = 1.0f - flow.mHorizontalBias;
                            } else {
                                f = 1.0f;
                                f2 = flow.mHorizontalBias;
                            }
                            if (this.mStartIndex == 0) {
                                i6 = flow.mFirstHorizontalStyle;
                                f3 = f2;
                                if (i6 != -1) {
                                    if (z) {
                                        f5 = flow.mFirstHorizontalBias;
                                        f4 = f - f5;
                                        constraintWidget6.mHorizontalChainStyle = i6;
                                        constraintWidget6.mHorizontalBiasPercent = f4;
                                    } else {
                                        f4 = flow.mFirstHorizontalBias;
                                        constraintWidget6.mHorizontalChainStyle = i6;
                                        constraintWidget6.mHorizontalBiasPercent = f4;
                                    }
                                }
                            } else {
                                f3 = f2;
                            }
                            if (!z2 || (i6 = flow.mLastHorizontalStyle) == -1) {
                                i6 = i20;
                                f4 = f3;
                            } else if (z) {
                                f5 = flow.mLastHorizontalBias;
                                f4 = f - f5;
                            } else {
                                f4 = flow.mLastHorizontalBias;
                            }
                            constraintWidget6.mHorizontalChainStyle = i6;
                            constraintWidget6.mHorizontalBiasPercent = f4;
                        }
                        if (i17 == i8 - 1) {
                            i5 = i8;
                            constraintWidget6.connect(constraintWidget6.mRight, this.mRight, this.mPaddingRight);
                        } else {
                            i5 = i8;
                        }
                        if (constraintWidget5 != null) {
                            ConstraintAnchor constraintAnchor6 = constraintWidget5.mRight;
                            constraintAnchor5.connect(constraintAnchor6, flow.mHorizontalGap);
                            if (i17 == i10) {
                                int i21 = this.mPaddingLeft;
                                if (constraintAnchor5.isConnected()) {
                                    constraintAnchor5.mGoneMargin = i21;
                                }
                            }
                            constraintAnchor6.connect(constraintAnchor5, 0);
                            if (i17 == i4 + 1) {
                                int i22 = this.mPaddingRight;
                                if (constraintAnchor6.isConnected()) {
                                    constraintAnchor6.mGoneMargin = i22;
                                }
                            }
                        }
                        if (constraintWidget6 != constraintWidget4) {
                            int i23 = flow.mVerticalAlign;
                            c = 3;
                            if (i23 == 3 && constraintWidget.mHasBaseline && constraintWidget6 != constraintWidget && constraintWidget6.mHasBaseline) {
                                constraintWidget6.mBaseline.connect(constraintWidget.mBaseline, 0);
                            } else if (i23 == 0) {
                                constraintAnchor4.connect(constraintAnchor2, 0);
                            } else if (i23 == 1) {
                                constraintAnchor3.connect(constraintAnchor, 0);
                            } else if (z3) {
                                constraintAnchor4.connect(this.mTop, this.mPaddingTop);
                                constraintAnchor3.connect(this.mBottom, this.mPaddingBottom);
                            } else {
                                constraintAnchor4.connect(constraintAnchor2, 0);
                                constraintAnchor3.connect(constraintAnchor, 0);
                            }
                        } else {
                            c = 3;
                        }
                        constraintWidget5 = constraintWidget6;
                    }
                    i17++;
                    z4 = z3;
                    i11 = i4;
                    i8 = i5;
                }
                return;
            }
            int i24 = i8;
            boolean z5 = z4;
            int i25 = i11;
            ConstraintWidget constraintWidget7 = this.mBiggest;
            constraintWidget7.mHorizontalChainStyle = flow.mHorizontalStyle;
            ConstraintAnchor constraintAnchor7 = constraintWidget7.mLeft;
            ConstraintAnchor constraintAnchor8 = constraintWidget7.mRight;
            int i26 = this.mPaddingLeft;
            if (i > 0) {
                i26 += flow.mHorizontalGap;
            }
            if (z) {
                constraintAnchor8.connect(this.mRight, i26);
                if (z2) {
                    constraintAnchor7.connect(this.mLeft, this.mPaddingRight);
                }
                if (i > 0) {
                    this.mRight.mOwner.mLeft.connect(constraintAnchor8, 0);
                }
            } else {
                constraintAnchor7.connect(this.mLeft, i26);
                if (z2) {
                    constraintAnchor8.connect(this.mRight, this.mPaddingRight);
                }
                if (i > 0) {
                    this.mLeft.mOwner.mRight.connect(constraintAnchor7, 0);
                }
            }
            int i27 = 0;
            ConstraintWidget constraintWidget8 = null;
            while (true) {
                int i28 = i24;
                if (i27 >= i28 || (i2 = this.mStartIndex + i27) >= flow.mDisplayedWidgetsCount) {
                    return;
                }
                ConstraintWidget constraintWidget9 = flow.mDisplayedWidgets[i2];
                if (constraintWidget9 == null) {
                    i24 = i28;
                } else {
                    ConstraintAnchor constraintAnchor9 = constraintWidget9.mTop;
                    ConstraintAnchor constraintAnchor10 = constraintWidget9.mRight;
                    ConstraintAnchor constraintAnchor11 = constraintWidget9.mLeft;
                    if (i27 == 0) {
                        constraintWidget9.connect(constraintAnchor9, this.mTop, this.mPaddingTop);
                        int i29 = flow.mVerticalStyle;
                        float f6 = flow.mVerticalBias;
                        if (this.mStartIndex == 0) {
                            int i30 = flow.mFirstVerticalStyle;
                            i24 = i28;
                            i3 = -1;
                            if (i30 != -1) {
                                f6 = flow.mFirstVerticalBias;
                            }
                            i29 = i30;
                            constraintWidget9.mVerticalChainStyle = i29;
                            constraintWidget9.mVerticalBiasPercent = f6;
                        } else {
                            i24 = i28;
                            i3 = -1;
                        }
                        if (z2 && (i30 = flow.mLastVerticalStyle) != i3) {
                            f6 = flow.mLastVerticalBias;
                            i29 = i30;
                        }
                        constraintWidget9.mVerticalChainStyle = i29;
                        constraintWidget9.mVerticalBiasPercent = f6;
                    } else {
                        i24 = i28;
                    }
                    if (i27 == i24 - 1) {
                        constraintWidget9.connect(constraintWidget9.mBottom, this.mBottom, this.mPaddingBottom);
                    }
                    if (constraintWidget8 != null) {
                        ConstraintAnchor constraintAnchor12 = constraintWidget8.mBottom;
                        constraintAnchor9.connect(constraintAnchor12, flow.mVerticalGap);
                        if (i27 == i10) {
                            int i31 = this.mPaddingTop;
                            if (constraintAnchor9.isConnected()) {
                                constraintAnchor9.mGoneMargin = i31;
                            }
                        }
                        constraintAnchor12.connect(constraintAnchor9, 0);
                        if (i27 == i25 + 1) {
                            int i32 = this.mPaddingBottom;
                            if (constraintAnchor12.isConnected()) {
                                constraintAnchor12.mGoneMargin = i32;
                            }
                        }
                    }
                    if (constraintWidget9 == constraintWidget7) {
                        constraintWidget8 = constraintWidget9;
                    } else if (z) {
                        int i33 = flow.mHorizontalAlign;
                        if (i33 == 0) {
                            constraintAnchor10.connect(constraintAnchor8, 0);
                        } else if (i33 == 1) {
                            constraintAnchor11.connect(constraintAnchor7, 0);
                        } else if (i33 == 2) {
                            constraintAnchor11.connect(constraintAnchor7, 0);
                            constraintAnchor10.connect(constraintAnchor8, 0);
                        }
                        constraintWidget8 = constraintWidget9;
                    } else {
                        int i34 = flow.mHorizontalAlign;
                        if (i34 == 0) {
                            constraintAnchor11.connect(constraintAnchor7, 0);
                        } else if (i34 == 1) {
                            constraintAnchor10.connect(constraintAnchor8, 0);
                        } else if (i34 == 2) {
                            if (z5) {
                                constraintAnchor11.connect(this.mLeft, this.mPaddingLeft);
                                constraintAnchor10.connect(this.mRight, this.mPaddingRight);
                            } else {
                                constraintAnchor11.connect(constraintAnchor7, 0);
                                constraintAnchor10.connect(constraintAnchor8, 0);
                            }
                        }
                        constraintWidget8 = constraintWidget9;
                    }
                }
                i27++;
            }
        }

        public final int getHeight() {
            return this.mOrientation == 1 ? this.mHeight - Flow.this.mVerticalGap : this.mHeight;
        }

        public final int getWidth() {
            return this.mOrientation == 0 ? this.mWidth - Flow.this.mHorizontalGap : this.mWidth;
        }

        public final void measureMatchConstraints(int i) {
            int i2 = this.mNbMatchConstraintsWidgets;
            if (i2 == 0) {
                return;
            }
            int i3 = this.mCount;
            int i4 = i / i2;
            for (int i5 = 0; i5 < i3; i5++) {
                int i6 = this.mStartIndex;
                int i7 = i6 + i5;
                Flow flow = Flow.this;
                if (i7 >= flow.mDisplayedWidgetsCount) {
                    break;
                }
                ConstraintWidget constraintWidget = flow.mDisplayedWidgets[i6 + i5];
                int i8 = this.mOrientation;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (i8 == 0) {
                    if (constraintWidget != null) {
                        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.mListDimensionBehaviors;
                        if (dimensionBehaviourArr[0] == dimensionBehaviour2 && constraintWidget.mMatchConstraintDefaultWidth == 0) {
                            flow.measure(constraintWidget, dimensionBehaviour, i4, dimensionBehaviourArr[1], constraintWidget.getHeight());
                        }
                    }
                } else if (constraintWidget != null) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = constraintWidget.mListDimensionBehaviors;
                    if (dimensionBehaviourArr2[1] == dimensionBehaviour2 && constraintWidget.mMatchConstraintDefaultHeight == 0) {
                        int i9 = i4;
                        flow.measure(constraintWidget, dimensionBehaviourArr2[0], constraintWidget.getWidth(), dimensionBehaviour, i9);
                        i4 = i9;
                    }
                }
            }
            this.mWidth = 0;
            this.mHeight = 0;
            this.mBiggest = null;
            this.mBiggestDimension = 0;
            int i10 = this.mCount;
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = this.mStartIndex + i11;
                Flow flow2 = Flow.this;
                if (i12 >= flow2.mDisplayedWidgetsCount) {
                    return;
                }
                ConstraintWidget constraintWidget2 = flow2.mDisplayedWidgets[i12];
                if (this.mOrientation == 0) {
                    int width = constraintWidget2.getWidth();
                    int i13 = flow2.mHorizontalGap;
                    if (constraintWidget2.mVisibility == 8) {
                        i13 = 0;
                    }
                    this.mWidth = width + i13 + this.mWidth;
                    int widgetHeight = flow2.getWidgetHeight(constraintWidget2, this.mMax);
                    if (this.mBiggest == null || this.mBiggestDimension < widgetHeight) {
                        this.mBiggest = constraintWidget2;
                        this.mBiggestDimension = widgetHeight;
                        this.mHeight = widgetHeight;
                    }
                } else {
                    int widgetWidth = flow2.getWidgetWidth(constraintWidget2, this.mMax);
                    int widgetHeight2 = flow2.getWidgetHeight(constraintWidget2, this.mMax);
                    int i14 = flow2.mVerticalGap;
                    if (constraintWidget2.mVisibility == 8) {
                        i14 = 0;
                    }
                    this.mHeight = widgetHeight2 + i14 + this.mHeight;
                    if (this.mBiggest == null || this.mBiggestDimension < widgetWidth) {
                        this.mBiggest = constraintWidget2;
                        this.mBiggestDimension = widgetWidth;
                        this.mWidth = widgetWidth;
                    }
                }
            }
        }

        public final void setup(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2, int i3, int i4, int i5, int i6) {
            this.mOrientation = i;
            this.mLeft = constraintAnchor;
            this.mTop = constraintAnchor2;
            this.mRight = constraintAnchor3;
            this.mBottom = constraintAnchor4;
            this.mPaddingLeft = i2;
            this.mPaddingTop = i3;
            this.mPaddingRight = i4;
            this.mPaddingBottom = i5;
            this.mMax = i6;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public final void addToSolver(LinearSystem linearSystem, boolean z) {
        ConstraintWidget constraintWidget;
        float f;
        int i;
        super.addToSolver(linearSystem, z);
        ConstraintWidget constraintWidget2 = this.mParent;
        boolean z2 = constraintWidget2 != null && ((ConstraintWidgetContainer) constraintWidget2).mIsRtl;
        int i2 = this.mWrapMode;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = this.mChainList.size();
                int i3 = 0;
                while (i3 < size) {
                    ((WidgetsList) this.mChainList.get(i3)).createConstraints(i3, z2, i3 == size + (-1));
                    i3++;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    int size2 = this.mChainList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        ((WidgetsList) this.mChainList.get(i4)).createConstraints(i4, z2, i4 == size2 + (-1));
                        i4++;
                    }
                }
            } else if (this.mAlignedDimensions != null && this.mAlignedBiggestElementsInCols != null && this.mAlignedBiggestElementsInRows != null) {
                for (int i5 = 0; i5 < this.mDisplayedWidgetsCount; i5++) {
                    this.mDisplayedWidgets[i5].resetAnchors();
                }
                int[] iArr = this.mAlignedDimensions;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float f2 = this.mHorizontalBias;
                ConstraintWidget constraintWidget3 = null;
                int i8 = 0;
                while (i8 < i6) {
                    if (z2) {
                        i = (i6 - i8) - 1;
                        f = 1.0f - this.mHorizontalBias;
                    } else {
                        f = f2;
                        i = i8;
                    }
                    ConstraintWidget constraintWidget4 = this.mAlignedBiggestElementsInCols[i];
                    if (constraintWidget4 != null) {
                        ConstraintAnchor constraintAnchor = constraintWidget4.mLeft;
                        if (constraintWidget4.mVisibility != 8) {
                            if (i8 == 0) {
                                constraintWidget4.connect(constraintAnchor, this.mLeft, this.mResolvedPaddingLeft);
                                constraintWidget4.mHorizontalChainStyle = this.mHorizontalStyle;
                                constraintWidget4.mHorizontalBiasPercent = f;
                            }
                            if (i8 == i6 - 1) {
                                constraintWidget4.connect(constraintWidget4.mRight, this.mRight, this.mResolvedPaddingRight);
                            }
                            if (i8 > 0 && constraintWidget3 != null) {
                                ConstraintAnchor constraintAnchor2 = constraintWidget3.mRight;
                                constraintWidget4.connect(constraintAnchor, constraintAnchor2, this.mHorizontalGap);
                                constraintWidget3.connect(constraintAnchor2, constraintAnchor, 0);
                            }
                            constraintWidget3 = constraintWidget4;
                        }
                    }
                    i8++;
                    f2 = f;
                }
                for (int i9 = 0; i9 < i7; i9++) {
                    ConstraintWidget constraintWidget5 = this.mAlignedBiggestElementsInRows[i9];
                    if (constraintWidget5 != null) {
                        ConstraintAnchor constraintAnchor3 = constraintWidget5.mTop;
                        if (constraintWidget5.mVisibility != 8) {
                            if (i9 == 0) {
                                constraintWidget5.connect(constraintAnchor3, this.mTop, this.mPaddingTop);
                                constraintWidget5.mVerticalChainStyle = this.mVerticalStyle;
                                constraintWidget5.mVerticalBiasPercent = this.mVerticalBias;
                            }
                            if (i9 == i7 - 1) {
                                constraintWidget5.connect(constraintWidget5.mBottom, this.mBottom, this.mPaddingBottom);
                            }
                            if (i9 > 0 && constraintWidget3 != null) {
                                ConstraintAnchor constraintAnchor4 = constraintWidget3.mBottom;
                                constraintWidget5.connect(constraintAnchor3, constraintAnchor4, this.mVerticalGap);
                                constraintWidget3.connect(constraintAnchor4, constraintAnchor3, 0);
                            }
                            constraintWidget3 = constraintWidget5;
                        }
                    }
                }
                for (int i10 = 0; i10 < i6; i10++) {
                    for (int i11 = 0; i11 < i7; i11++) {
                        int i12 = (i11 * i6) + i10;
                        if (this.mOrientation == 1) {
                            i12 = (i10 * i7) + i11;
                        }
                        ConstraintWidget[] constraintWidgetArr = this.mDisplayedWidgets;
                        if (i12 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i12]) != null && constraintWidget.mVisibility != 8) {
                            ConstraintWidget constraintWidget6 = this.mAlignedBiggestElementsInCols[i10];
                            ConstraintWidget constraintWidget7 = this.mAlignedBiggestElementsInRows[i11];
                            if (constraintWidget != constraintWidget6) {
                                constraintWidget.connect(constraintWidget.mLeft, constraintWidget6.mLeft, 0);
                                constraintWidget.connect(constraintWidget.mRight, constraintWidget6.mRight, 0);
                            }
                            if (constraintWidget != constraintWidget7) {
                                constraintWidget.connect(constraintWidget.mTop, constraintWidget7.mTop, 0);
                                constraintWidget.connect(constraintWidget.mBottom, constraintWidget7.mBottom, 0);
                            }
                        }
                    }
                }
            }
        } else if (this.mChainList.size() > 0) {
            ((WidgetsList) this.mChainList.get(0)).createConstraints(0, z2, true);
        }
        this.mNeedsCallFromSolver = false;
    }

    @Override // androidx.constraintlayout.core.widgets.HelperWidget, androidx.constraintlayout.core.widgets.ConstraintWidget
    public final void copy(ConstraintWidget constraintWidget, HashMap map) {
        super.copy(constraintWidget, map);
        Flow flow = (Flow) constraintWidget;
        this.mHorizontalStyle = flow.mHorizontalStyle;
        this.mVerticalStyle = flow.mVerticalStyle;
        this.mFirstHorizontalStyle = flow.mFirstHorizontalStyle;
        this.mFirstVerticalStyle = flow.mFirstVerticalStyle;
        this.mLastHorizontalStyle = flow.mLastHorizontalStyle;
        this.mLastVerticalStyle = flow.mLastVerticalStyle;
        this.mHorizontalBias = flow.mHorizontalBias;
        this.mVerticalBias = flow.mVerticalBias;
        this.mFirstHorizontalBias = flow.mFirstHorizontalBias;
        this.mFirstVerticalBias = flow.mFirstVerticalBias;
        this.mLastHorizontalBias = flow.mLastHorizontalBias;
        this.mLastVerticalBias = flow.mLastVerticalBias;
        this.mHorizontalGap = flow.mHorizontalGap;
        this.mVerticalGap = flow.mVerticalGap;
        this.mHorizontalAlign = flow.mHorizontalAlign;
        this.mVerticalAlign = flow.mVerticalAlign;
        this.mWrapMode = flow.mWrapMode;
        this.mMaxElementsWrap = flow.mMaxElementsWrap;
        this.mOrientation = flow.mOrientation;
    }

    public final int getWidgetHeight(ConstraintWidget constraintWidget, int i) {
        ConstraintWidget constraintWidget2;
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = constraintWidget.mMatchConstraintDefaultHeight;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (constraintWidget.mMatchConstraintPercentHeight * i);
                if (i3 != constraintWidget.getHeight()) {
                    constraintWidget.mMeasureRequested = true;
                    measure(constraintWidget, constraintWidget.mListDimensionBehaviors[0], constraintWidget.getWidth(), ConstraintWidget.DimensionBehaviour.FIXED, i3);
                }
                return i3;
            }
            constraintWidget2 = constraintWidget;
            if (i2 == 1) {
                return constraintWidget2.getHeight();
            }
            if (i2 == 3) {
                return (int) ((constraintWidget2.getWidth() * constraintWidget2.mDimensionRatio) + 0.5f);
            }
        } else {
            constraintWidget2 = constraintWidget;
        }
        return constraintWidget2.getHeight();
    }

    public final int getWidgetWidth(ConstraintWidget constraintWidget, int i) {
        ConstraintWidget constraintWidget2;
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = constraintWidget.mMatchConstraintDefaultWidth;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (constraintWidget.mMatchConstraintPercentWidth * i);
                if (i3 != constraintWidget.getWidth()) {
                    constraintWidget.mMeasureRequested = true;
                    measure(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i3, constraintWidget.mListDimensionBehaviors[1], constraintWidget.getHeight());
                }
                return i3;
            }
            constraintWidget2 = constraintWidget;
            if (i2 == 1) {
                return constraintWidget2.getWidth();
            }
            if (i2 == 3) {
                return (int) ((constraintWidget2.getHeight() * constraintWidget2.mDimensionRatio) + 0.5f);
            }
        } else {
            constraintWidget2 = constraintWidget;
        }
        return constraintWidget2.getWidth();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0112  */
    @Override // androidx.constraintlayout.core.widgets.VirtualLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void measure(int r39, int r40, int r41, int r42) {
        /*
            Method dump skipped, instruction units count: 1834
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.Flow.measure(int, int, int, int):void");
    }
}
