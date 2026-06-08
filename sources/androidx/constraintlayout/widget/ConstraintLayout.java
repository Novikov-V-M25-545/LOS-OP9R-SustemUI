package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.core.widgets.Optimizer;
import androidx.constraintlayout.core.widgets.VirtualLayout;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayoutStates;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.KeyguardSecurityContainer;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import lineageos.hardware.LineageHardwareManager;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static SharedValues sSharedValues;
    public final SparseArray mChildrenByIds;
    public final ArrayList mConstraintHelpers;
    public ConstraintLayoutStates mConstraintLayoutSpec;
    public ConstraintSet mConstraintSet;
    public int mConstraintSetId;
    public HashMap mDesignIds;
    public boolean mDirtyHierarchy;
    public ConstraintWidgetContainer mLayoutWidget;
    public int mMaxHeight;
    public int mMaxWidth;
    public Measurer mMeasurer;
    public int mMinHeight;
    public int mMinWidth;
    public int mOptimizationLevel;
    public final SparseArray mTempMapIdToWidget;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int baselineMargin;
        public int baselineToBaseline;
        public int baselineToBottom;
        public int baselineToTop;
        public int bottomToBottom;
        public int bottomToTop;
        public float circleAngle;
        public int circleConstraint;
        public int circleRadius;
        public boolean constrainedHeight;
        public boolean constrainedWidth;
        public String constraintTag;
        public String dimensionRatio;
        public int editorAbsoluteX;
        public int editorAbsoluteY;
        public int endToEnd;
        public int endToStart;
        public int goneBaselineMargin;
        public int goneBottomMargin;
        public int goneEndMargin;
        public int goneLeftMargin;
        public int goneRightMargin;
        public int goneStartMargin;
        public int goneTopMargin;
        public int guideBegin;
        public int guideEnd;
        public float guidePercent;
        public boolean guidelineUseRtl;
        public float horizontalBias;
        public int horizontalChainStyle;
        public float horizontalWeight;
        public int leftToLeft;
        public int leftToRight;
        public boolean mHorizontalDimensionFixed;
        public boolean mIsGuideline;
        public boolean mIsHelper;
        public boolean mNeedsBaseline;
        public int mResolveGoneLeftMargin;
        public int mResolveGoneRightMargin;
        public int mResolvedGuideBegin;
        public int mResolvedGuideEnd;
        public float mResolvedGuidePercent;
        public float mResolvedHorizontalBias;
        public int mResolvedLeftToLeft;
        public int mResolvedLeftToRight;
        public int mResolvedRightToLeft;
        public int mResolvedRightToRight;
        public boolean mVerticalDimensionFixed;
        public ConstraintWidget mWidget;
        public int matchConstraintDefaultHeight;
        public int matchConstraintDefaultWidth;
        public int matchConstraintMaxHeight;
        public int matchConstraintMaxWidth;
        public int matchConstraintMinHeight;
        public int matchConstraintMinWidth;
        public float matchConstraintPercentHeight;
        public float matchConstraintPercentWidth;
        public int orientation;
        public int rightToLeft;
        public int rightToRight;
        public int startToEnd;
        public int startToStart;
        public int topToBottom;
        public int topToTop;
        public float verticalBias;
        public int verticalChainStyle;
        public float verticalWeight;
        public int wrapBehaviorInParent;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class Table {
            public static final SparseIntArray sMap;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                sMap = sparseIntArray;
                sparseIntArray.append(98, 64);
                sparseIntArray.append(75, 65);
                sparseIntArray.append(84, 8);
                sparseIntArray.append(85, 9);
                sparseIntArray.append(87, 10);
                sparseIntArray.append(88, 11);
                sparseIntArray.append(94, 12);
                sparseIntArray.append(93, 13);
                sparseIntArray.append(65, 14);
                sparseIntArray.append(64, 15);
                sparseIntArray.append(60, 16);
                sparseIntArray.append(62, 52);
                sparseIntArray.append(61, 53);
                sparseIntArray.append(66, 2);
                sparseIntArray.append(68, 3);
                sparseIntArray.append(67, 4);
                sparseIntArray.append(103, 49);
                sparseIntArray.append(104, 50);
                sparseIntArray.append(72, 5);
                sparseIntArray.append(73, 6);
                sparseIntArray.append(74, 7);
                sparseIntArray.append(55, 67);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(89, 17);
                sparseIntArray.append(90, 18);
                sparseIntArray.append(71, 19);
                sparseIntArray.append(70, 20);
                sparseIntArray.append(108, 21);
                sparseIntArray.append(111, 22);
                sparseIntArray.append(109, 23);
                sparseIntArray.append(106, 24);
                sparseIntArray.append(110, 25);
                sparseIntArray.append(107, 26);
                sparseIntArray.append(105, 55);
                sparseIntArray.append(112, 54);
                sparseIntArray.append(80, 29);
                sparseIntArray.append(95, 30);
                sparseIntArray.append(69, 44);
                sparseIntArray.append(82, 45);
                sparseIntArray.append(97, 46);
                sparseIntArray.append(81, 47);
                sparseIntArray.append(96, 48);
                sparseIntArray.append(58, 27);
                sparseIntArray.append(57, 28);
                sparseIntArray.append(99, 31);
                sparseIntArray.append(76, 32);
                sparseIntArray.append(101, 33);
                sparseIntArray.append(100, 34);
                sparseIntArray.append(102, 35);
                sparseIntArray.append(78, 36);
                sparseIntArray.append(77, 37);
                sparseIntArray.append(79, 38);
                sparseIntArray.append(83, 39);
                sparseIntArray.append(92, 40);
                sparseIntArray.append(86, 41);
                sparseIntArray.append(63, 42);
                sparseIntArray.append(59, 43);
                sparseIntArray.append(91, 51);
                sparseIntArray.append(114, 66);
            }
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.guidelineUseRtl = true;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.baselineToTop = -1;
            this.baselineToBottom = -1;
            this.circleConstraint = -1;
            this.circleRadius = 0;
            this.circleAngle = 0.0f;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
            this.goneTopMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
            this.goneRightMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
            this.goneBottomMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
            this.goneStartMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
            this.goneEndMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
            this.goneBaselineMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
            this.baselineMargin = 0;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatio = null;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.horizontalChainStyle = 0;
            this.verticalChainStyle = 0;
            this.matchConstraintDefaultWidth = 0;
            this.matchConstraintDefaultHeight = 0;
            this.matchConstraintMinWidth = 0;
            this.matchConstraintMinHeight = 0;
            this.matchConstraintMaxWidth = 0;
            this.matchConstraintMaxHeight = 0;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.constrainedWidth = false;
            this.constrainedHeight = false;
            this.constraintTag = null;
            this.wrapBehaviorInParent = 0;
            this.mHorizontalDimensionFixed = true;
            this.mVerticalDimensionFixed = true;
            this.mNeedsBaseline = false;
            this.mIsGuideline = false;
            this.mIsHelper = false;
            this.mResolvedLeftToLeft = -1;
            this.mResolvedLeftToRight = -1;
            this.mResolvedRightToLeft = -1;
            this.mResolvedRightToRight = -1;
            this.mResolveGoneLeftMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
            this.mResolveGoneRightMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
            this.mResolvedHorizontalBias = 0.5f;
            this.mWidget = new ConstraintWidget();
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void resolveLayoutDirection(int r11) {
            /*
                Method dump skipped, instruction units count: 259
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.resolveLayoutDirection(int):void");
        }

        public final void validate() {
            this.mIsGuideline = false;
            this.mHorizontalDimensionFixed = true;
            this.mVerticalDimensionFixed = true;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.constrainedWidth) {
                this.mHorizontalDimensionFixed = false;
                if (this.matchConstraintDefaultWidth == 0) {
                    this.matchConstraintDefaultWidth = 1;
                }
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.constrainedHeight) {
                this.mVerticalDimensionFixed = false;
                if (this.matchConstraintDefaultHeight == 0) {
                    this.matchConstraintDefaultHeight = 1;
                }
            }
            if (i == 0 || i == -1) {
                this.mHorizontalDimensionFixed = false;
                if (i == 0 && this.matchConstraintDefaultWidth == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.constrainedWidth = true;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.mVerticalDimensionFixed = false;
                if (i2 == 0 && this.matchConstraintDefaultHeight == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.constrainedHeight = true;
                }
            }
            if (this.guidePercent == -1.0f && this.guideBegin == -1 && this.guideEnd == -1) {
                return;
            }
            this.mIsGuideline = true;
            this.mHorizontalDimensionFixed = true;
            this.mVerticalDimensionFixed = true;
            if (!(this.mWidget instanceof androidx.constraintlayout.core.widgets.Guideline)) {
                this.mWidget = new androidx.constraintlayout.core.widgets.Guideline();
            }
            ((androidx.constraintlayout.core.widgets.Guideline) this.mWidget).setOrientation(this.orientation);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Measurer {
        public final ConstraintLayout mLayout;
        public int mLayoutHeightSpec;
        public int mLayoutWidthSpec;
        public int mPaddingBottom;
        public int mPaddingHeight;
        public int mPaddingTop;
        public int mPaddingWidth;

        public Measurer(ConstraintLayout constraintLayout) {
            this.mLayout = constraintLayout;
        }

        public static boolean isSimilarSpec(int i, int i2, int i3) {
            if (i == i2) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
            }
            return false;
        }

        public final void measure(ConstraintWidget constraintWidget, BasicMeasure.Measure measure) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int iMax;
            int iMax2;
            boolean z;
            int baseline;
            int i;
            if (constraintWidget == null) {
                return;
            }
            ConstraintAnchor constraintAnchor = constraintWidget.mRight;
            ConstraintAnchor constraintAnchor2 = constraintWidget.mLeft;
            if (constraintWidget.mVisibility == 8) {
                measure.measuredWidth = 0;
                measure.measuredHeight = 0;
                measure.measuredBaseline = 0;
                return;
            }
            if (constraintWidget.mParent == null) {
                return;
            }
            SharedValues sharedValues = ConstraintLayout.sSharedValues;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = measure.horizontalBehavior;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = measure.verticalBehavior;
            int i2 = measure.horizontalDimension;
            int i3 = measure.verticalDimension;
            int i4 = this.mPaddingTop + this.mPaddingBottom;
            int i5 = this.mPaddingWidth;
            View view = (View) constraintWidget.mCompanionWidget;
            int iOrdinal = dimensionBehaviour.ordinal();
            if (iOrdinal == 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
            } else if (iOrdinal == 1) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.mLayoutWidthSpec, i5, -2);
            } else if (iOrdinal == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.mLayoutWidthSpec, i5, -2);
                boolean z2 = constraintWidget.mMatchConstraintDefaultWidth == 1;
                int i6 = measure.measureStrategy;
                if (i6 == 1 || i6 == 2) {
                    boolean z3 = view.getMeasuredHeight() == constraintWidget.getHeight();
                    if (measure.measureStrategy == 2 || !z2 || ((z2 && z3) || constraintWidget.isResolvedHorizontally())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.getWidth(), 1073741824);
                    }
                }
            } else if (iOrdinal != 3) {
                iMakeMeasureSpec = 0;
            } else {
                int i7 = this.mLayoutWidthSpec;
                int i8 = constraintAnchor2 != null ? constraintAnchor2.mMargin : 0;
                if (constraintAnchor != null) {
                    i8 += constraintAnchor.mMargin;
                }
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i7, i5 + i8, -1);
            }
            int iOrdinal2 = dimensionBehaviour2.ordinal();
            if (iOrdinal2 == 0) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            } else if (iOrdinal2 == 1) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.mLayoutHeightSpec, i4, -2);
            } else if (iOrdinal2 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.mLayoutHeightSpec, i4, -2);
                boolean z4 = constraintWidget.mMatchConstraintDefaultHeight == 1;
                int i9 = measure.measureStrategy;
                if (i9 == 1 || i9 == 2) {
                    boolean z5 = view.getMeasuredWidth() == constraintWidget.getWidth();
                    if (measure.measureStrategy == 2 || !z4 || ((z4 && z5) || constraintWidget.isResolvedVertically())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.getHeight(), 1073741824);
                    }
                }
            } else if (iOrdinal2 != 3) {
                iMakeMeasureSpec2 = 0;
            } else {
                int i10 = this.mLayoutHeightSpec;
                int i11 = constraintAnchor2 != null ? constraintWidget.mTop.mMargin : 0;
                if (constraintAnchor != null) {
                    i11 += constraintWidget.mBottom.mMargin;
                }
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, i4 + i11, -1);
            }
            ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget.mParent;
            ConstraintLayout constraintLayout = ConstraintLayout.this;
            if (constraintWidgetContainer != null && Optimizer.enabled(constraintLayout.mOptimizationLevel, LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) && view.getMeasuredWidth() == constraintWidget.getWidth() && view.getMeasuredWidth() < constraintWidgetContainer.getWidth() && view.getMeasuredHeight() == constraintWidget.getHeight() && view.getMeasuredHeight() < constraintWidgetContainer.getHeight() && view.getBaseline() == constraintWidget.mBaselineDistance && !constraintWidget.isMeasureRequested() && isSimilarSpec(constraintWidget.mLastHorizontalMeasureSpec, iMakeMeasureSpec, constraintWidget.getWidth()) && isSimilarSpec(constraintWidget.mLastVerticalMeasureSpec, iMakeMeasureSpec2, constraintWidget.getHeight())) {
                measure.measuredWidth = constraintWidget.getWidth();
                measure.measuredHeight = constraintWidget.getHeight();
                measure.measuredBaseline = constraintWidget.mBaselineDistance;
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z6 = dimensionBehaviour == dimensionBehaviour3;
            boolean z7 = dimensionBehaviour2 == dimensionBehaviour3;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            boolean z8 = dimensionBehaviour2 == dimensionBehaviour5 || dimensionBehaviour2 == dimensionBehaviour4;
            boolean z9 = dimensionBehaviour == dimensionBehaviour5 || dimensionBehaviour == dimensionBehaviour4;
            boolean z10 = z6 && constraintWidget.mDimensionRatio > 0.0f;
            boolean z11 = z7 && constraintWidget.mDimensionRatio > 0.0f;
            if (view == null) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i12 = measure.measureStrategy;
            if (i12 != 1 && i12 != 2 && z6 && constraintWidget.mMatchConstraintDefaultWidth == 0 && z7 && constraintWidget.mMatchConstraintDefaultHeight == 0) {
                i = -1;
                z = false;
                baseline = 0;
                iMax = 0;
                iMax2 = 0;
            } else {
                if ((view instanceof Flow) && (constraintWidget instanceof VirtualLayout)) {
                    ((Flow) view).onMeasure((VirtualLayout) constraintWidget, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                constraintWidget.mLastHorizontalMeasureSpec = iMakeMeasureSpec;
                constraintWidget.mLastVerticalMeasureSpec = iMakeMeasureSpec2;
                constraintWidget.mMeasureRequested = false;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                int baseline2 = view.getBaseline();
                int i13 = constraintWidget.mMatchConstraintMinWidth;
                iMax = i13 > 0 ? Math.max(i13, measuredWidth) : measuredWidth;
                int i14 = constraintWidget.mMatchConstraintMaxWidth;
                if (i14 > 0) {
                    iMax = Math.min(i14, iMax);
                }
                int i15 = constraintWidget.mMatchConstraintMinHeight;
                iMax2 = i15 > 0 ? Math.max(i15, measuredHeight) : measuredHeight;
                int i16 = iMakeMeasureSpec2;
                int i17 = constraintWidget.mMatchConstraintMaxHeight;
                if (i17 > 0) {
                    iMax2 = Math.min(i17, iMax2);
                }
                if (!Optimizer.enabled(constraintLayout.mOptimizationLevel, 1)) {
                    if (z10 && z8) {
                        iMax = (int) ((iMax2 * constraintWidget.mDimensionRatio) + 0.5f);
                    } else if (z11 && z9) {
                        iMax2 = (int) ((iMax / constraintWidget.mDimensionRatio) + 0.5f);
                    }
                }
                if (measuredWidth == iMax && measuredHeight == iMax2) {
                    baseline = baseline2;
                    i = -1;
                    z = false;
                } else {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    int iMakeMeasureSpec3 = measuredHeight != iMax2 ? View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824) : i16;
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                    constraintWidget.mLastHorizontalMeasureSpec = iMakeMeasureSpec;
                    constraintWidget.mLastVerticalMeasureSpec = iMakeMeasureSpec3;
                    z = false;
                    constraintWidget.mMeasureRequested = false;
                    int measuredWidth2 = view.getMeasuredWidth();
                    int measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    iMax = measuredWidth2;
                    iMax2 = measuredHeight2;
                    i = -1;
                }
            }
            boolean z12 = baseline != i ? true : z;
            measure.measuredNeedsSolverPass = (iMax == measure.horizontalDimension && iMax2 == measure.verticalDimension) ? z : true;
            boolean z13 = layoutParams.mNeedsBaseline ? true : z12;
            if (z13 && baseline != -1 && constraintWidget.mBaselineDistance != baseline) {
                measure.measuredNeedsSolverPass = true;
            }
            measure.measuredWidth = iMax;
            measure.measuredHeight = iMax2;
            measure.measuredHasBaseline = z13;
            measure.measuredBaseline = baseline;
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this);
        init(null, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x02c4 -> B:161:0x02c5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void applyConstraintsFromLayoutParams(boolean r20, android.view.View r21, androidx.constraintlayout.core.widgets.ConstraintWidget r22, androidx.constraintlayout.widget.ConstraintLayout.LayoutParams r23, android.util.SparseArray r24) {
        /*
            Method dump skipped, instruction units count: 817
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.applyConstraintsFromLayoutParams(boolean, android.view.View, androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams, android.util.SparseArray):void");
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((ConstraintHelper) this.mConstraintHelpers.get(i)).updatePreDraw(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.mDirtyHierarchy = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        LayoutParams layoutParams = new LayoutParams(context, attributeSet);
        layoutParams.guideBegin = -1;
        layoutParams.guideEnd = -1;
        layoutParams.guidePercent = -1.0f;
        layoutParams.guidelineUseRtl = true;
        layoutParams.leftToLeft = -1;
        layoutParams.leftToRight = -1;
        layoutParams.rightToLeft = -1;
        layoutParams.rightToRight = -1;
        layoutParams.topToTop = -1;
        layoutParams.topToBottom = -1;
        layoutParams.bottomToTop = -1;
        layoutParams.bottomToBottom = -1;
        layoutParams.baselineToBaseline = -1;
        layoutParams.baselineToTop = -1;
        layoutParams.baselineToBottom = -1;
        layoutParams.circleConstraint = -1;
        layoutParams.circleRadius = 0;
        layoutParams.circleAngle = 0.0f;
        layoutParams.startToEnd = -1;
        layoutParams.startToStart = -1;
        layoutParams.endToStart = -1;
        layoutParams.endToEnd = -1;
        layoutParams.goneLeftMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams.goneTopMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams.goneRightMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams.goneBottomMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams.goneStartMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams.goneEndMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams.goneBaselineMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams.baselineMargin = 0;
        layoutParams.horizontalBias = 0.5f;
        layoutParams.verticalBias = 0.5f;
        layoutParams.dimensionRatio = null;
        layoutParams.horizontalWeight = -1.0f;
        layoutParams.verticalWeight = -1.0f;
        layoutParams.horizontalChainStyle = 0;
        layoutParams.verticalChainStyle = 0;
        layoutParams.matchConstraintDefaultWidth = 0;
        layoutParams.matchConstraintDefaultHeight = 0;
        layoutParams.matchConstraintMinWidth = 0;
        layoutParams.matchConstraintMinHeight = 0;
        layoutParams.matchConstraintMaxWidth = 0;
        layoutParams.matchConstraintMaxHeight = 0;
        layoutParams.matchConstraintPercentWidth = 1.0f;
        layoutParams.matchConstraintPercentHeight = 1.0f;
        layoutParams.editorAbsoluteX = -1;
        layoutParams.editorAbsoluteY = -1;
        layoutParams.orientation = -1;
        layoutParams.constrainedWidth = false;
        layoutParams.constrainedHeight = false;
        layoutParams.constraintTag = null;
        layoutParams.wrapBehaviorInParent = 0;
        layoutParams.mHorizontalDimensionFixed = true;
        layoutParams.mVerticalDimensionFixed = true;
        layoutParams.mNeedsBaseline = false;
        layoutParams.mIsGuideline = false;
        layoutParams.mIsHelper = false;
        layoutParams.mResolvedLeftToLeft = -1;
        layoutParams.mResolvedLeftToRight = -1;
        layoutParams.mResolvedRightToLeft = -1;
        layoutParams.mResolvedRightToRight = -1;
        layoutParams.mResolveGoneLeftMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams.mResolveGoneRightMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams.mResolvedHorizontalBias = 0.5f;
        layoutParams.mWidget = new ConstraintWidget();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = LayoutParams.Table.sMap.get(index);
            switch (i2) {
                case 1:
                    layoutParams.orientation = typedArrayObtainStyledAttributes.getInt(index, layoutParams.orientation);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.circleConstraint);
                    layoutParams.circleConstraint = resourceId;
                    if (resourceId == -1) {
                        layoutParams.circleConstraint = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    layoutParams.circleRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.circleRadius);
                    break;
                case 4:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, layoutParams.circleAngle) % 360.0f;
                    layoutParams.circleAngle = f;
                    if (f < 0.0f) {
                        layoutParams.circleAngle = (360.0f - f) % 360.0f;
                    }
                    break;
                case 5:
                    layoutParams.guideBegin = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, layoutParams.guideBegin);
                    break;
                case 6:
                    layoutParams.guideEnd = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, layoutParams.guideEnd);
                    break;
                case 7:
                    layoutParams.guidePercent = typedArrayObtainStyledAttributes.getFloat(index, layoutParams.guidePercent);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.leftToLeft);
                    layoutParams.leftToLeft = resourceId2;
                    if (resourceId2 == -1) {
                        layoutParams.leftToLeft = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.leftToRight);
                    layoutParams.leftToRight = resourceId3;
                    if (resourceId3 == -1) {
                        layoutParams.leftToRight = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.rightToLeft);
                    layoutParams.rightToLeft = resourceId4;
                    if (resourceId4 == -1) {
                        layoutParams.rightToLeft = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.rightToRight);
                    layoutParams.rightToRight = resourceId5;
                    if (resourceId5 == -1) {
                        layoutParams.rightToRight = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.topToTop);
                    layoutParams.topToTop = resourceId6;
                    if (resourceId6 == -1) {
                        layoutParams.topToTop = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.topToBottom);
                    layoutParams.topToBottom = resourceId7;
                    if (resourceId7 == -1) {
                        layoutParams.topToBottom = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.bottomToTop);
                    layoutParams.bottomToTop = resourceId8;
                    if (resourceId8 == -1) {
                        layoutParams.bottomToTop = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.bottomToBottom);
                    layoutParams.bottomToBottom = resourceId9;
                    if (resourceId9 == -1) {
                        layoutParams.bottomToBottom = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.baselineToBaseline);
                    layoutParams.baselineToBaseline = resourceId10;
                    if (resourceId10 == -1) {
                        layoutParams.baselineToBaseline = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.startToEnd);
                    layoutParams.startToEnd = resourceId11;
                    if (resourceId11 == -1) {
                        layoutParams.startToEnd = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.startToStart);
                    layoutParams.startToStart = resourceId12;
                    if (resourceId12 == -1) {
                        layoutParams.startToStart = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.endToStart);
                    layoutParams.endToStart = resourceId13;
                    if (resourceId13 == -1) {
                        layoutParams.endToStart = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.endToEnd);
                    layoutParams.endToEnd = resourceId14;
                    if (resourceId14 == -1) {
                        layoutParams.endToEnd = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    layoutParams.goneLeftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.goneLeftMargin);
                    break;
                case 22:
                    layoutParams.goneTopMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.goneTopMargin);
                    break;
                case 23:
                    layoutParams.goneRightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.goneRightMargin);
                    break;
                case 24:
                    layoutParams.goneBottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.goneBottomMargin);
                    break;
                case 25:
                    layoutParams.goneStartMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.goneStartMargin);
                    break;
                case 26:
                    layoutParams.goneEndMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.goneEndMargin);
                    break;
                case 27:
                    layoutParams.constrainedWidth = typedArrayObtainStyledAttributes.getBoolean(index, layoutParams.constrainedWidth);
                    break;
                case 28:
                    layoutParams.constrainedHeight = typedArrayObtainStyledAttributes.getBoolean(index, layoutParams.constrainedHeight);
                    break;
                case 29:
                    layoutParams.horizontalBias = typedArrayObtainStyledAttributes.getFloat(index, layoutParams.horizontalBias);
                    break;
                case 30:
                    layoutParams.verticalBias = typedArrayObtainStyledAttributes.getFloat(index, layoutParams.verticalBias);
                    break;
                case 31:
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    layoutParams.matchConstraintDefaultWidth = i3;
                    if (i3 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case LineageHardwareManager.FEATURE_KEY_DISABLE /* 32 */:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    layoutParams.matchConstraintDefaultHeight = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        layoutParams.matchConstraintMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.matchConstraintMinWidth);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, layoutParams.matchConstraintMinWidth) == -2) {
                            layoutParams.matchConstraintMinWidth = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        layoutParams.matchConstraintMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.matchConstraintMaxWidth);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, layoutParams.matchConstraintMaxWidth) == -2) {
                            layoutParams.matchConstraintMaxWidth = -2;
                        }
                    }
                    break;
                case 35:
                    layoutParams.matchConstraintPercentWidth = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, layoutParams.matchConstraintPercentWidth));
                    layoutParams.matchConstraintDefaultWidth = 2;
                    break;
                case 36:
                    try {
                        layoutParams.matchConstraintMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.matchConstraintMinHeight);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, layoutParams.matchConstraintMinHeight) == -2) {
                            layoutParams.matchConstraintMinHeight = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        layoutParams.matchConstraintMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.matchConstraintMaxHeight);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, layoutParams.matchConstraintMaxHeight) == -2) {
                            layoutParams.matchConstraintMaxHeight = -2;
                        }
                    }
                    break;
                case 38:
                    layoutParams.matchConstraintPercentHeight = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, layoutParams.matchConstraintPercentHeight));
                    layoutParams.matchConstraintDefaultHeight = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            ConstraintSet.parseDimensionRatioString(layoutParams, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            layoutParams.horizontalWeight = typedArrayObtainStyledAttributes.getFloat(index, layoutParams.horizontalWeight);
                            break;
                        case 46:
                            layoutParams.verticalWeight = typedArrayObtainStyledAttributes.getFloat(index, layoutParams.verticalWeight);
                            break;
                        case 47:
                            layoutParams.horizontalChainStyle = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            layoutParams.verticalChainStyle = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            layoutParams.editorAbsoluteX = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, layoutParams.editorAbsoluteX);
                            break;
                        case 50:
                            layoutParams.editorAbsoluteY = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, layoutParams.editorAbsoluteY);
                            break;
                        case 51:
                            layoutParams.constraintTag = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.baselineToTop);
                            layoutParams.baselineToTop = resourceId15;
                            if (resourceId15 == -1) {
                                layoutParams.baselineToTop = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, layoutParams.baselineToBottom);
                            layoutParams.baselineToBottom = resourceId16;
                            if (resourceId16 == -1) {
                                layoutParams.baselineToBottom = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            layoutParams.baselineMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.baselineMargin);
                            break;
                        case 55:
                            layoutParams.goneBaselineMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, layoutParams.goneBaselineMargin);
                            break;
                        default:
                            switch (i2) {
                                case LineageHardwareManager.FEATURE_KEY_SWAP /* 64 */:
                                    ConstraintSet.parseDimensionConstraints(layoutParams, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    ConstraintSet.parseDimensionConstraints(layoutParams, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    layoutParams.wrapBehaviorInParent = typedArrayObtainStyledAttributes.getInt(index, layoutParams.wrapBehaviorInParent);
                                    break;
                                case 67:
                                    layoutParams.guidelineUseRtl = typedArrayObtainStyledAttributes.getBoolean(index, layoutParams.guidelineUseRtl);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        layoutParams.validate();
        return layoutParams;
    }

    public final View getViewById(int i) {
        return (View) this.mChildrenByIds.get(i);
    }

    public final ConstraintWidget getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof LayoutParams) {
            return ((LayoutParams) view.getLayoutParams()).mWidget;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof LayoutParams) {
            return ((LayoutParams) view.getLayoutParams()).mWidget;
        }
        return null;
    }

    public final void init(AttributeSet attributeSet, int i, int i2) {
        ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutWidget;
        constraintWidgetContainer.mCompanionWidget = this;
        Measurer measurer = this.mMeasurer;
        constraintWidgetContainer.mMeasurer = measurer;
        constraintWidgetContainer.mDependencyGraph.mMeasurer = measurer;
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout, i, i2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 16) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == 17) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == 14) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == 15) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == 113) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.mConstraintSet = constraintSet;
                        constraintSet.load(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        ConstraintWidgetContainer constraintWidgetContainer2 = this.mLayoutWidget;
        constraintWidgetContainer2.mOptimizationLevel = this.mOptimizationLevel;
        LinearSystem.USE_DEPENDENCY_ORDERING = constraintWidgetContainer2.optimizeFor(512);
    }

    public final boolean isRtl$1() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.mWidget;
            if (childAt.getVisibility() != 8 || layoutParams.mIsGuideline || layoutParams.mIsHelper || zIsInEditMode) {
                int x = constraintWidget.getX();
                int y = constraintWidget.getY();
                childAt.layout(x, y, constraintWidget.getWidth() + x, constraintWidget.getHeight() + y);
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((ConstraintHelper) this.mConstraintHelpers.get(i6)).updatePostLayout();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        String str;
        int iFindId;
        ConstraintWidget constraintWidget;
        boolean z2 = this.mDirtyHierarchy;
        this.mDirtyHierarchy = z2;
        if (!z2) {
            int childCount = getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                if (getChildAt(i3).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                }
                i3++;
            }
        }
        this.mLayoutWidget.mIsRtl = isRtl$1();
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            int childCount2 = getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount2) {
                    z = false;
                    break;
                } else {
                    if (getChildAt(i4).isLayoutRequested()) {
                        z = true;
                        break;
                    }
                    i4++;
                }
            }
            if (z) {
                boolean zIsInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i5 = 0; i5 < childCount3; i5++) {
                    ConstraintWidget viewWidget = getViewWidget(getChildAt(i5));
                    if (viewWidget != null) {
                        viewWidget.reset();
                    }
                }
                if (zIsInEditMode) {
                    for (int i6 = 0; i6 < childCount3; i6++) {
                        View childAt = getChildAt(i6);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            Integer numValueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                if (this.mDesignIds == null) {
                                    this.mDesignIds = new HashMap();
                                }
                                int iIndexOf = resourceName.indexOf("/");
                                this.mDesignIds.put(iIndexOf != -1 ? resourceName.substring(iIndexOf + 1) : resourceName, numValueOf);
                            }
                            int iIndexOf2 = resourceName.indexOf(47);
                            if (iIndexOf2 != -1) {
                                resourceName = resourceName.substring(iIndexOf2 + 1);
                            }
                            int id = childAt.getId();
                            if (id == 0) {
                                constraintWidget = this.mLayoutWidget;
                            } else {
                                View viewFindViewById = (View) this.mChildrenByIds.get(id);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                constraintWidget = viewFindViewById == this ? this.mLayoutWidget : viewFindViewById == null ? null : ((LayoutParams) viewFindViewById.getLayoutParams()).mWidget;
                            }
                            constraintWidget.mDebugName = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.mConstraintSetId != -1) {
                    for (int i7 = 0; i7 < childCount3; i7++) {
                        getChildAt(i7).getId();
                    }
                }
                ConstraintSet constraintSet = this.mConstraintSet;
                if (constraintSet != null) {
                    constraintSet.applyToInternal(this, true);
                }
                this.mLayoutWidget.mChildren.clear();
                int size = this.mConstraintHelpers.size();
                if (size > 0) {
                    for (int i8 = 0; i8 < size; i8++) {
                        ConstraintHelper constraintHelper = (ConstraintHelper) this.mConstraintHelpers.get(i8);
                        if (constraintHelper.isInEditMode()) {
                            constraintHelper.setIds(constraintHelper.mReferenceIds);
                        }
                        HelperWidget helperWidget = constraintHelper.mHelperWidget;
                        if (helperWidget != null) {
                            helperWidget.mWidgetsCount = 0;
                            Arrays.fill(helperWidget.mWidgets, (Object) null);
                            for (int i9 = 0; i9 < constraintHelper.mCount; i9++) {
                                int i10 = constraintHelper.mIds[i9];
                                View viewById = getViewById(i10);
                                if (viewById == null && (iFindId = constraintHelper.findId(this, (str = (String) constraintHelper.mMap.get(Integer.valueOf(i10))))) != 0) {
                                    constraintHelper.mIds[i9] = iFindId;
                                    constraintHelper.mMap.put(Integer.valueOf(iFindId), str);
                                    viewById = getViewById(iFindId);
                                }
                                if (viewById != null) {
                                    constraintHelper.mHelperWidget.add(getViewWidget(viewById));
                                }
                            }
                            constraintHelper.mHelperWidget.updateConstraints();
                        }
                    }
                }
                for (int i11 = 0; i11 < childCount3; i11++) {
                    getChildAt(i11);
                }
                this.mTempMapIdToWidget.clear();
                this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
                this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
                for (int i12 = 0; i12 < childCount3; i12++) {
                    View childAt2 = getChildAt(i12);
                    this.mTempMapIdToWidget.put(childAt2.getId(), getViewWidget(childAt2));
                }
                for (int i13 = 0; i13 < childCount3; i13++) {
                    View childAt3 = getChildAt(i13);
                    ConstraintWidget viewWidget2 = getViewWidget(childAt3);
                    if (viewWidget2 != null) {
                        LayoutParams layoutParams = (LayoutParams) childAt3.getLayoutParams();
                        ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutWidget;
                        constraintWidgetContainer.mChildren.add(viewWidget2);
                        ConstraintWidget constraintWidget2 = viewWidget2.mParent;
                        if (constraintWidget2 != null) {
                            ((ConstraintWidgetContainer) constraintWidget2).mChildren.remove(viewWidget2);
                            viewWidget2.reset();
                        }
                        viewWidget2.mParent = constraintWidgetContainer;
                        applyConstraintsFromLayoutParams(zIsInEditMode, childAt3, viewWidget2, layoutParams, this.mTempMapIdToWidget);
                    }
                }
            }
            if (z) {
                ConstraintWidgetContainer constraintWidgetContainer2 = this.mLayoutWidget;
                constraintWidgetContainer2.mBasicMeasureSolver.updateHierarchy(constraintWidgetContainer2);
            }
        }
        this.mLayoutWidget.mSystem.getClass();
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i, i2);
        int width = this.mLayoutWidget.getWidth();
        int height = this.mLayoutWidget.getHeight();
        ConstraintWidgetContainer constraintWidgetContainer3 = this.mLayoutWidget;
        resolveMeasuredDimension(i, i2, width, height, constraintWidgetContainer3.mWidthMeasuredTooSmall, constraintWidgetContainer3.mHeightMeasuredTooSmall);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof androidx.constraintlayout.core.widgets.Guideline)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            androidx.constraintlayout.core.widgets.Guideline guideline = new androidx.constraintlayout.core.widgets.Guideline();
            layoutParams.mWidget = guideline;
            layoutParams.mIsGuideline = true;
            guideline.setOrientation(layoutParams.orientation);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.validateParams();
            ((LayoutParams) view.getLayoutParams()).mIsHelper = true;
            if (!this.mConstraintHelpers.contains(constraintHelper)) {
                this.mConstraintHelpers.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        ConstraintWidget viewWidget = getViewWidget(view);
        this.mLayoutWidget.mChildren.remove(viewWidget);
        viewWidget.reset();
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    public void parseLayoutDescription(int i) {
        String str;
        Context context = getContext();
        ConstraintLayoutStates constraintLayoutStates = new ConstraintLayoutStates();
        constraintLayoutStates.mCurrentStateId = -1;
        constraintLayoutStates.mCurrentConstraintNumber = -1;
        constraintLayoutStates.mStateList = new SparseArray();
        constraintLayoutStates.mConstraintSetMap = new SparseArray();
        constraintLayoutStates.mConstraintLayout = this;
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            ConstraintLayoutStates.State state = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                constraintLayoutStates.parseConstraintSet(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                ConstraintLayoutStates.State state2 = new ConstraintLayoutStates.State(context, xml);
                                constraintLayoutStates.mStateList.put(state2.mId, state2);
                                state = state2;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                ConstraintLayoutStates.Variant variant = new ConstraintLayoutStates.Variant(context, xml);
                                if (state != null) {
                                    state.mVariants.add(variant);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e2);
        }
        VarHandle.storeStoreFence();
        this.mConstraintLayoutSpec = constraintLayoutStates;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.mDirtyHierarchy = true;
        super.requestLayout();
    }

    public final void resolveMeasuredDimension(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        Measurer measurer = this.mMeasurer;
        int i5 = measurer.mPaddingHeight;
        int iResolveSizeAndState = ViewGroup.resolveSizeAndState(i3 + measurer.mPaddingWidth, i, 0);
        int iResolveSizeAndState2 = ViewGroup.resolveSizeAndState(i4 + i5, i2, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z) {
            iMin |= 16777216;
        }
        if (z2) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01f7 A[PHI: r2 r9
  0x01f7: PHI (r2v3 boolean) = (r2v2 boolean), (r2v29 boolean) binds: [B:66:0x0193, B:384:0x01f7] A[DONT_GENERATE, DONT_INLINE]
  0x01f7: PHI (r9v10 int) = (r9v9 int), (r9v55 int) binds: [B:66:0x0193, B:384:0x01f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0200 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0202 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void resolveSystem(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r28, int r29, int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 1856
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.resolveSystem(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer, int, int, int):void");
    }

    @Override // android.view.View
    public final void setId(int i) {
        this.mChildrenByIds.remove(getId());
        super.setId(i);
        this.mChildrenByIds.put(getId(), this);
    }

    public final void setMaxWidth(int i) {
        if (i == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i;
        requestLayout();
    }

    public final void setWidgetBaseline(ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray sparseArray, int i, ConstraintAnchor.Type type) {
        View view = (View) this.mChildrenByIds.get(i);
        ConstraintWidget constraintWidget2 = (ConstraintWidget) sparseArray.get(i);
        if (constraintWidget2 == null || view == null || !(view.getLayoutParams() instanceof LayoutParams)) {
            return;
        }
        layoutParams.mNeedsBaseline = true;
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.BASELINE;
        if (type == type2) {
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.mNeedsBaseline = true;
            layoutParams2.mWidget.mHasBaseline = true;
        }
        constraintWidget.getAnchor(type2).connect(constraintWidget2.getAnchor(type), layoutParams.baselineMargin, layoutParams.goneBaselineMargin, true);
        constraintWidget.mHasBaseline = true;
        constraintWidget.getAnchor(ConstraintAnchor.Type.TOP).reset();
        constraintWidget.getAnchor(ConstraintAnchor.Type.BOTTOM).reset();
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return this instanceof KeyguardSecurityContainer;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this);
        init(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this);
        init(attributeSet, i, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new Measurer(this);
        init(attributeSet, i, i2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutParams layoutParams2 = new LayoutParams(layoutParams);
        layoutParams2.guideBegin = -1;
        layoutParams2.guideEnd = -1;
        layoutParams2.guidePercent = -1.0f;
        layoutParams2.guidelineUseRtl = true;
        layoutParams2.leftToLeft = -1;
        layoutParams2.leftToRight = -1;
        layoutParams2.rightToLeft = -1;
        layoutParams2.rightToRight = -1;
        layoutParams2.topToTop = -1;
        layoutParams2.topToBottom = -1;
        layoutParams2.bottomToTop = -1;
        layoutParams2.bottomToBottom = -1;
        layoutParams2.baselineToBaseline = -1;
        layoutParams2.baselineToTop = -1;
        layoutParams2.baselineToBottom = -1;
        layoutParams2.circleConstraint = -1;
        layoutParams2.circleRadius = 0;
        layoutParams2.circleAngle = 0.0f;
        layoutParams2.startToEnd = -1;
        layoutParams2.startToStart = -1;
        layoutParams2.endToStart = -1;
        layoutParams2.endToEnd = -1;
        layoutParams2.goneLeftMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams2.goneTopMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams2.goneRightMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams2.goneBottomMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams2.goneStartMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams2.goneEndMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams2.goneBaselineMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams2.baselineMargin = 0;
        layoutParams2.horizontalBias = 0.5f;
        layoutParams2.verticalBias = 0.5f;
        layoutParams2.dimensionRatio = null;
        layoutParams2.horizontalWeight = -1.0f;
        layoutParams2.verticalWeight = -1.0f;
        layoutParams2.horizontalChainStyle = 0;
        layoutParams2.verticalChainStyle = 0;
        layoutParams2.matchConstraintDefaultWidth = 0;
        layoutParams2.matchConstraintDefaultHeight = 0;
        layoutParams2.matchConstraintMinWidth = 0;
        layoutParams2.matchConstraintMinHeight = 0;
        layoutParams2.matchConstraintMaxWidth = 0;
        layoutParams2.matchConstraintMaxHeight = 0;
        layoutParams2.matchConstraintPercentWidth = 1.0f;
        layoutParams2.matchConstraintPercentHeight = 1.0f;
        layoutParams2.editorAbsoluteX = -1;
        layoutParams2.editorAbsoluteY = -1;
        layoutParams2.orientation = -1;
        layoutParams2.constrainedWidth = false;
        layoutParams2.constrainedHeight = false;
        layoutParams2.constraintTag = null;
        layoutParams2.wrapBehaviorInParent = 0;
        layoutParams2.mHorizontalDimensionFixed = true;
        layoutParams2.mVerticalDimensionFixed = true;
        layoutParams2.mNeedsBaseline = false;
        layoutParams2.mIsGuideline = false;
        layoutParams2.mIsHelper = false;
        layoutParams2.mResolvedLeftToLeft = -1;
        layoutParams2.mResolvedLeftToRight = -1;
        layoutParams2.mResolvedRightToLeft = -1;
        layoutParams2.mResolvedRightToRight = -1;
        layoutParams2.mResolveGoneLeftMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams2.mResolveGoneRightMargin = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        layoutParams2.mResolvedHorizontalBias = 0.5f;
        layoutParams2.mWidget = new ConstraintWidget();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = marginLayoutParams.bottomMargin;
            layoutParams2.setMarginStart(marginLayoutParams.getMarginStart());
            layoutParams2.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (!(layoutParams instanceof LayoutParams)) {
            return layoutParams2;
        }
        LayoutParams layoutParams3 = (LayoutParams) layoutParams;
        layoutParams2.guideBegin = layoutParams3.guideBegin;
        layoutParams2.guideEnd = layoutParams3.guideEnd;
        layoutParams2.guidePercent = layoutParams3.guidePercent;
        layoutParams2.guidelineUseRtl = layoutParams3.guidelineUseRtl;
        layoutParams2.leftToLeft = layoutParams3.leftToLeft;
        layoutParams2.leftToRight = layoutParams3.leftToRight;
        layoutParams2.rightToLeft = layoutParams3.rightToLeft;
        layoutParams2.rightToRight = layoutParams3.rightToRight;
        layoutParams2.topToTop = layoutParams3.topToTop;
        layoutParams2.topToBottom = layoutParams3.topToBottom;
        layoutParams2.bottomToTop = layoutParams3.bottomToTop;
        layoutParams2.bottomToBottom = layoutParams3.bottomToBottom;
        layoutParams2.baselineToBaseline = layoutParams3.baselineToBaseline;
        layoutParams2.baselineToTop = layoutParams3.baselineToTop;
        layoutParams2.baselineToBottom = layoutParams3.baselineToBottom;
        layoutParams2.circleConstraint = layoutParams3.circleConstraint;
        layoutParams2.circleRadius = layoutParams3.circleRadius;
        layoutParams2.circleAngle = layoutParams3.circleAngle;
        layoutParams2.startToEnd = layoutParams3.startToEnd;
        layoutParams2.startToStart = layoutParams3.startToStart;
        layoutParams2.endToStart = layoutParams3.endToStart;
        layoutParams2.endToEnd = layoutParams3.endToEnd;
        layoutParams2.goneLeftMargin = layoutParams3.goneLeftMargin;
        layoutParams2.goneTopMargin = layoutParams3.goneTopMargin;
        layoutParams2.goneRightMargin = layoutParams3.goneRightMargin;
        layoutParams2.goneBottomMargin = layoutParams3.goneBottomMargin;
        layoutParams2.goneStartMargin = layoutParams3.goneStartMargin;
        layoutParams2.goneEndMargin = layoutParams3.goneEndMargin;
        layoutParams2.goneBaselineMargin = layoutParams3.goneBaselineMargin;
        layoutParams2.baselineMargin = layoutParams3.baselineMargin;
        layoutParams2.horizontalBias = layoutParams3.horizontalBias;
        layoutParams2.verticalBias = layoutParams3.verticalBias;
        layoutParams2.dimensionRatio = layoutParams3.dimensionRatio;
        layoutParams2.horizontalWeight = layoutParams3.horizontalWeight;
        layoutParams2.verticalWeight = layoutParams3.verticalWeight;
        layoutParams2.horizontalChainStyle = layoutParams3.horizontalChainStyle;
        layoutParams2.verticalChainStyle = layoutParams3.verticalChainStyle;
        layoutParams2.constrainedWidth = layoutParams3.constrainedWidth;
        layoutParams2.constrainedHeight = layoutParams3.constrainedHeight;
        layoutParams2.matchConstraintDefaultWidth = layoutParams3.matchConstraintDefaultWidth;
        layoutParams2.matchConstraintDefaultHeight = layoutParams3.matchConstraintDefaultHeight;
        layoutParams2.matchConstraintMinWidth = layoutParams3.matchConstraintMinWidth;
        layoutParams2.matchConstraintMaxWidth = layoutParams3.matchConstraintMaxWidth;
        layoutParams2.matchConstraintMinHeight = layoutParams3.matchConstraintMinHeight;
        layoutParams2.matchConstraintMaxHeight = layoutParams3.matchConstraintMaxHeight;
        layoutParams2.matchConstraintPercentWidth = layoutParams3.matchConstraintPercentWidth;
        layoutParams2.matchConstraintPercentHeight = layoutParams3.matchConstraintPercentHeight;
        layoutParams2.editorAbsoluteX = layoutParams3.editorAbsoluteX;
        layoutParams2.editorAbsoluteY = layoutParams3.editorAbsoluteY;
        layoutParams2.orientation = layoutParams3.orientation;
        layoutParams2.mHorizontalDimensionFixed = layoutParams3.mHorizontalDimensionFixed;
        layoutParams2.mVerticalDimensionFixed = layoutParams3.mVerticalDimensionFixed;
        layoutParams2.mNeedsBaseline = layoutParams3.mNeedsBaseline;
        layoutParams2.mIsGuideline = layoutParams3.mIsGuideline;
        layoutParams2.mResolvedLeftToLeft = layoutParams3.mResolvedLeftToLeft;
        layoutParams2.mResolvedLeftToRight = layoutParams3.mResolvedLeftToRight;
        layoutParams2.mResolvedRightToLeft = layoutParams3.mResolvedRightToLeft;
        layoutParams2.mResolvedRightToRight = layoutParams3.mResolvedRightToRight;
        layoutParams2.mResolveGoneLeftMargin = layoutParams3.mResolveGoneLeftMargin;
        layoutParams2.mResolveGoneRightMargin = layoutParams3.mResolveGoneRightMargin;
        layoutParams2.mResolvedHorizontalBias = layoutParams3.mResolvedHorizontalBias;
        layoutParams2.constraintTag = layoutParams3.constraintTag;
        layoutParams2.wrapBehaviorInParent = layoutParams3.wrapBehaviorInParent;
        layoutParams2.mWidget = layoutParams3.mWidget;
        return layoutParams2;
    }
}
