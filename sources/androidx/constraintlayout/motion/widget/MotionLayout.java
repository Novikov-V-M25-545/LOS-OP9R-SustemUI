package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.ArcCurveFit;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Flow;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.core.widgets.Placeholder;
import androidx.constraintlayout.core.widgets.VirtualLayout;
import androidx.constraintlayout.motion.utils.StopLogic;
import androidx.constraintlayout.motion.utils.ViewOscillator;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.motion.widget.MotionController;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.motion.widget.TouchResponse;
import androidx.constraintlayout.motion.widget.ViewTransition;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayoutStates;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.StateSet;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.widget.NestedScrollView;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.volume.dialog.ringer.ui.util.VolumeDialogRingerDrawerTransitionListener;
import com.android.wm.shell.R;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements NestedScrollingParent3 {
    public static boolean IS_IN_EDIT_MODE;
    public long mAnimationStartTime;
    public int mBeginState;
    public final RectF mBoundsCheck;
    public int mCurrentState;
    public int mDebugPath;
    public final DecelerateInterpolator mDecelerateLogic;
    public DevModeDraw mDevModeDraw;
    public int mEndState;
    public int mEndWrapHeight;
    public int mEndWrapWidth;
    public final HashMap mFrameArrayList;
    public int mFrames;
    public int mHeightMeasureMode;
    public boolean mInLayout;
    public boolean mInTransition;
    public final boolean mInteractionEnabled;
    public MotionInterpolator mInterpolator;
    public Matrix mInverseMatrix;
    public boolean mKeepAnimating;
    public final KeyCache mKeyCache;
    public long mLastDrawTime;
    public float mLastFps;
    public int mLastHeightMeasureSpec;
    public int mLastLayoutHeight;
    public int mLastLayoutWidth;
    public float mLastVelocity;
    public int mLastWidthMeasureSpec;
    public float mListenerPosition;
    public int mListenerState;
    public boolean mMeasureDuringTransition;
    public final Model mModel;
    public boolean mNeedsFireTransitionCompleted;
    public ViewTransition$$ExternalSyntheticLambda0 mOnComplete;
    public float mPostInterpolationPosition;
    public final HashMap mPreRotate;
    public Interpolator mProgressInterpolator;
    public View mRegionView;
    public MotionScene mScene;
    public float mScrollTargetDT;
    public float mScrollTargetDX;
    public float mScrollTargetDY;
    public long mScrollTargetTime;
    public int mStartWrapHeight;
    public int mStartWrapWidth;
    public StateCache mStateCache;
    public final StopLogic mStopLogic;
    public final Rect mTempRect;
    public boolean mTemporalInterpolator;
    public final ArrayList mTransitionCompleted;
    public float mTransitionDuration;
    public float mTransitionGoalPosition;
    public boolean mTransitionInstantly;
    public float mTransitionLastPosition;
    public long mTransitionLastTime;
    public VolumeDialogRingerDrawerTransitionListener mTransitionListener;
    public float mTransitionPosition;
    public TransitionState mTransitionState;
    public boolean mUndergoingMotion;
    public int mWidthMeasureMode;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ View val$target;

        @Override // java.lang.Runnable
        public final void run() {
            this.val$target.setNestedScrollingEnabled(true);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DecelerateInterpolator extends MotionInterpolator {
        public float mMaxA;
        public float mInitialV = 0.0f;
        public float mCurrentP = 0.0f;

        public DecelerateInterpolator() {
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = this.mInitialV;
            if (f2 > 0.0f) {
                float f3 = this.mMaxA;
                if (f2 / f3 < f) {
                    f = f2 / f3;
                }
                MotionLayout.this.mLastVelocity = f2 - (f3 * f);
                return ((f2 * f) - (((f3 * f) * f) / 2.0f)) + this.mCurrentP;
            }
            float f4 = this.mMaxA;
            if ((-f2) / f4 < f) {
                f = (-f2) / f4;
            }
            MotionLayout.this.mLastVelocity = (f4 * f) + f2;
            return (((f4 * f) * f) / 2.0f) + (f2 * f) + this.mCurrentP;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
        public final float getVelocity() {
            return MotionLayout.this.mLastVelocity;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DevModeDraw {
        public Rect mBounds;
        public Paint mFillPaint;
        public int mKeyFrameCount;
        public float[] mKeyFramePoints;
        public Paint mPaint;
        public Paint mPaintGraph;
        public Paint mPaintKeyframes;
        public Path mPath;
        public int[] mPathMode;
        public float[] mPoints;
        public float[] mRectangle;
        public int mShadowTranslate;
        public Paint mTextPaint;
        public /* synthetic */ MotionLayout this$0;

        public final void drawAll(Canvas canvas, int i, int i2, MotionController motionController) {
            Canvas canvas2;
            int width;
            int height;
            boolean z;
            float f;
            float f2;
            int[] iArr = this.mPathMode;
            boolean z2 = false;
            if (i == 4) {
                int i3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (i3 < this.mKeyFrameCount) {
                    int i4 = iArr[i3];
                    boolean z5 = z3;
                    if (i4 == 1) {
                        z5 = true;
                    }
                    if (i4 == 0) {
                        z4 = true;
                    }
                    i3++;
                    z3 = z5;
                    z4 = z4;
                }
                if (z3) {
                    float[] fArr = this.mPoints;
                    canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.mPaintGraph);
                }
                if (z4) {
                    drawPathCartesian(canvas);
                }
            }
            if (i == 2) {
                float[] fArr2 = this.mPoints;
                canvas2 = canvas;
                canvas2.drawLine(fArr2[0], fArr2[1], fArr2[fArr2.length - 2], fArr2[fArr2.length - 1], this.mPaintGraph);
            } else {
                canvas2 = canvas;
            }
            if (i == 3) {
                drawPathCartesian(canvas);
            }
            canvas2.drawLines(this.mPoints, this.mPaint);
            View view = motionController.mView;
            if (view != null) {
                width = view.getWidth();
                height = motionController.mView.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            int i5 = 1;
            while (i5 < i2 - 1) {
                if (i == 4 && iArr[i5 - 1] == 0) {
                    z = z2;
                } else {
                    float[] fArr3 = this.mKeyFramePoints;
                    int i6 = i5 * 2;
                    float f3 = fArr3[i6];
                    float f4 = fArr3[i6 + 1];
                    this.mPath.reset();
                    z = z2;
                    this.mPath.moveTo(f3, f4 + 10.0f);
                    this.mPath.lineTo(f3 + 10.0f, f4);
                    this.mPath.lineTo(f3, f4 - 10.0f);
                    this.mPath.lineTo(f3 - 10.0f, f4);
                    this.mPath.close();
                    int i7 = i5 - 1;
                    if (i == 4) {
                        int i8 = iArr[i7];
                        if (i8 == 1) {
                            f = 0.0f;
                            drawPathRelativeTicks(canvas2, f3 - 0.0f, f4 - 0.0f);
                        } else {
                            f = 0.0f;
                            if (i8 == 0) {
                                drawPathCartesianTicks(canvas2, f3 - 0.0f, f4 - 0.0f);
                            } else {
                                if (i8 == 2) {
                                    f2 = f4;
                                    drawPathScreenTicks(canvas2, f3 - 0.0f, f2 - 0.0f, width, height);
                                }
                                canvas2.drawPath(this.mPath, this.mFillPaint);
                            }
                        }
                        f2 = f4;
                        canvas2.drawPath(this.mPath, this.mFillPaint);
                    } else {
                        f = 0.0f;
                        f2 = f4;
                    }
                    if (i == 2) {
                        drawPathRelativeTicks(canvas2, f3 - f, f2 - f);
                    }
                    if (i == 3) {
                        drawPathCartesianTicks(canvas2, f3 - f, f2 - f);
                    }
                    if (i == 6) {
                        drawPathScreenTicks(canvas2, f3 - f, f2 - f, width, height);
                    }
                    canvas2.drawPath(this.mPath, this.mFillPaint);
                }
                i5++;
                z2 = z;
            }
            boolean z6 = z2;
            float[] fArr4 = this.mPoints;
            if (fArr4.length > 1) {
                canvas2.drawCircle(fArr4[z6 ? 1 : 0], fArr4[1], 8.0f, this.mPaintKeyframes);
                float[] fArr5 = this.mPoints;
                canvas2.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, this.mPaintKeyframes);
            }
        }

        public final void drawPathCartesian(Canvas canvas) {
            float[] fArr = this.mPoints;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.mPaintGraph);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.mPaintGraph);
        }

        public final void drawPathCartesianTicks(Canvas canvas, float f, float f2) {
            float[] fArr = this.mPoints;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float fMin = Math.min(f3, f5);
            float fMax = Math.max(f4, f6);
            float fMin2 = f - Math.min(f3, f5);
            float fMax2 = Math.max(f4, f6) - f2;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f5 - f3))) + 0.5d)) / 100.0f);
            this.mTextPaint.getTextBounds(str, 0, str.length(), this.mBounds);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.mBounds.width() / 2)) + fMin, f2 - 20.0f, this.mTextPaint);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.mPaintGraph);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f6 - f4))) + 0.5d)) / 100.0f);
            this.mTextPaint.getTextBounds(str2, 0, str2.length(), this.mBounds);
            canvas.drawText(str2, f + 5.0f, fMax - ((fMax2 / 2.0f) - (this.mBounds.height() / 2)), this.mTextPaint);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.mPaintGraph);
        }

        public final void drawPathRelativeTicks(Canvas canvas, float f, float f2) {
            float[] fArr = this.mPoints;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f3 - f5, f4 - f6);
            float f7 = f5 - f3;
            float f8 = f6 - f4;
            float f9 = (((f2 - f4) * f8) + ((f - f3) * f7)) / (fHypot * fHypot);
            float f10 = (f7 * f9) + f3;
            float f11 = (f9 * f8) + f4;
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f10, f11);
            float fHypot2 = (float) Math.hypot(f10 - f, f11 - f2);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            this.mTextPaint.getTextBounds(str, 0, str.length(), this.mBounds);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.mBounds.width() / 2), -20.0f, this.mTextPaint);
            canvas.drawLine(f, f2, f10, f11, this.mPaintGraph);
        }

        public final void drawPathScreenTicks(Canvas canvas, float f, float f2, int i, int i2) {
            StringBuilder sb = new StringBuilder("");
            MotionLayout motionLayout = this.this$0;
            sb.append(((int) (((double) (((f - (i / 2)) * 100.0f) / (motionLayout.getWidth() - i))) + 0.5d)) / 100.0f);
            String string = sb.toString();
            this.mTextPaint.getTextBounds(string, 0, string.length(), this.mBounds);
            canvas.drawText(string, ((f / 2.0f) - (this.mBounds.width() / 2)) + 0.0f, f2 - 20.0f, this.mTextPaint);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.mPaintGraph);
            String str = "" + (((int) (((double) (((f2 - (i2 / 2)) * 100.0f) / (motionLayout.getHeight() - i2))) + 0.5d)) / 100.0f);
            this.mTextPaint.getTextBounds(str, 0, str.length(), this.mBounds);
            canvas.drawText(str, f + 5.0f, 0.0f - ((f2 / 2.0f) - (this.mBounds.height() / 2)), this.mTextPaint);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.mPaintGraph);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Model {
        public int mEndId;
        public int mStartId;
        public ConstraintWidgetContainer mLayoutStart = new ConstraintWidgetContainer();
        public ConstraintWidgetContainer mLayoutEnd = new ConstraintWidgetContainer();
        public ConstraintSet mStart = null;
        public ConstraintSet mEnd = null;

        public Model() {
        }

        public static void copy(ConstraintWidgetContainer constraintWidgetContainer, ConstraintWidgetContainer constraintWidgetContainer2) {
            ArrayList arrayList = constraintWidgetContainer.mChildren;
            HashMap map = new HashMap();
            map.put(constraintWidgetContainer, constraintWidgetContainer2);
            constraintWidgetContainer2.mChildren.clear();
            constraintWidgetContainer2.copy(constraintWidgetContainer, map);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ConstraintWidget constraintWidget = (ConstraintWidget) obj;
                ConstraintWidget barrier = constraintWidget instanceof Barrier ? new Barrier() : constraintWidget instanceof Guideline ? new Guideline() : constraintWidget instanceof Flow ? new Flow() : constraintWidget instanceof Placeholder ? new Placeholder() : constraintWidget instanceof HelperWidget ? new HelperWidget() : new ConstraintWidget();
                constraintWidgetContainer2.mChildren.add(barrier);
                ConstraintWidget constraintWidget2 = barrier.mParent;
                if (constraintWidget2 != null) {
                    ((ConstraintWidgetContainer) constraintWidget2).mChildren.remove(barrier);
                    barrier.reset();
                }
                barrier.mParent = constraintWidgetContainer2;
                map.put(constraintWidget, barrier);
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                ConstraintWidget constraintWidget3 = (ConstraintWidget) obj2;
                ((ConstraintWidget) map.get(constraintWidget3)).copy(constraintWidget3, map);
            }
        }

        public static ConstraintWidget getWidget(ConstraintWidgetContainer constraintWidgetContainer, View view) {
            if (constraintWidgetContainer.mCompanionWidget == view) {
                return constraintWidgetContainer;
            }
            ArrayList arrayList = constraintWidgetContainer.mChildren;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) arrayList.get(i);
                if (constraintWidget.mCompanionWidget == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        public final void build() {
            int i;
            SparseArray sparseArray;
            int[] iArr;
            int i2;
            Interpolator interpolatorLoadInterpolator;
            MotionLayout motionLayout = MotionLayout.this;
            int childCount = motionLayout.getChildCount();
            motionLayout.mFrameArrayList.clear();
            SparseArray sparseArray2 = new SparseArray();
            int[] iArr2 = new int[childCount];
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = motionLayout.getChildAt(i3);
                MotionController motionController = new MotionController(childAt);
                int id = childAt.getId();
                iArr2[i3] = id;
                sparseArray2.put(id, motionController);
                motionLayout.mFrameArrayList.put(childAt, motionController);
            }
            int i4 = 0;
            while (i4 < childCount) {
                View childAt2 = motionLayout.getChildAt(i4);
                MotionController motionController2 = (MotionController) motionLayout.mFrameArrayList.get(childAt2);
                if (motionController2 == null) {
                    i = childCount;
                    sparseArray = sparseArray2;
                    iArr = iArr2;
                    i2 = i4;
                } else {
                    MotionPaths motionPaths = motionController2.mStartMotionPath;
                    if (this.mStart != null) {
                        ConstraintWidget widget = getWidget(this.mLayoutStart, childAt2);
                        if (widget != null) {
                            Rect rectAccess$2000 = MotionLayout.access$2000(motionLayout, widget);
                            ConstraintSet constraintSet = this.mStart;
                            int width = motionLayout.getWidth();
                            iArr = iArr2;
                            int height = motionLayout.getHeight();
                            i2 = i4;
                            int i5 = constraintSet.mRotate;
                            sparseArray = sparseArray2;
                            if (i5 != 0) {
                                MotionController.rotate(rectAccess$2000, motionController2.mTempRect, i5, width, height);
                            }
                            motionPaths.mTime = 0.0f;
                            motionPaths.mPosition = 0.0f;
                            motionController2.readView(motionPaths);
                            i = childCount;
                            motionPaths.setBounds(rectAccess$2000.left, rectAccess$2000.top, rectAccess$2000.width(), rectAccess$2000.height());
                            ConstraintSet.Constraint parameters = constraintSet.getParameters(motionController2.mId);
                            motionPaths.applyParameters(parameters);
                            motionController2.mMotionStagger = parameters.motion.mMotionStagger;
                            motionController2.mStartPoint.setState(rectAccess$2000, constraintSet, i5, motionController2.mId);
                            motionController2.mTransformPivotTarget = parameters.transform.transformPivotTarget;
                            ConstraintSet.Motion motion = parameters.motion;
                            motionController2.mQuantizeMotionSteps = motion.mQuantizeMotionSteps;
                            motionController2.mQuantizeMotionPhase = motion.mQuantizeMotionPhase;
                            Context context = motionController2.mView.getContext();
                            ConstraintSet.Motion motion2 = parameters.motion;
                            int i6 = motion2.mQuantizeInterpolatorType;
                            String str = motion2.mQuantizeInterpolatorString;
                            int i7 = motion2.mQuantizeInterpolatorID;
                            if (i6 == -2) {
                                interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, i7);
                            } else if (i6 != -1) {
                                interpolatorLoadInterpolator = i6 != 0 ? i6 != 1 ? i6 != 2 ? i6 != 4 ? i6 != 5 ? null : new OvershootInterpolator() : new BounceInterpolator() : new android.view.animation.DecelerateInterpolator() : new AccelerateInterpolator() : new AccelerateDecelerateInterpolator();
                            } else {
                                Easing interpolator = Easing.getInterpolator(str);
                                MotionController.AnonymousClass1 anonymousClass1 = new MotionController.AnonymousClass1();
                                anonymousClass1.val$easing = interpolator;
                                VarHandle.storeStoreFence();
                                interpolatorLoadInterpolator = anonymousClass1;
                            }
                            motionController2.mQuantizeMotionInterpolator = interpolatorLoadInterpolator;
                        } else {
                            i = childCount;
                            sparseArray = sparseArray2;
                            iArr = iArr2;
                            i2 = i4;
                            if (motionLayout.mDebugPath != 0) {
                                Log.e("MotionLayout", Debug.getLocation() + "no widget for  " + Debug.getName(childAt2) + " (" + childAt2.getClass().getName() + ")");
                            }
                        }
                    } else {
                        i = childCount;
                        sparseArray = sparseArray2;
                        iArr = iArr2;
                        i2 = i4;
                    }
                    if (this.mEnd != null) {
                        ConstraintWidget widget2 = getWidget(this.mLayoutEnd, childAt2);
                        if (widget2 != null) {
                            Rect rectAccess$20002 = MotionLayout.access$2000(motionLayout, widget2);
                            ConstraintSet constraintSet2 = this.mEnd;
                            int width2 = motionLayout.getWidth();
                            int height2 = motionLayout.getHeight();
                            MotionPaths motionPaths2 = motionController2.mEndMotionPath;
                            int i8 = constraintSet2.mRotate;
                            if (i8 != 0) {
                                MotionController.rotate(rectAccess$20002, motionController2.mTempRect, i8, width2, height2);
                                rectAccess$20002 = motionController2.mTempRect;
                            }
                            motionPaths2.mTime = 1.0f;
                            motionPaths2.mPosition = 1.0f;
                            motionController2.readView(motionPaths2);
                            motionPaths2.setBounds(rectAccess$20002.left, rectAccess$20002.top, rectAccess$20002.width(), rectAccess$20002.height());
                            motionPaths2.applyParameters(constraintSet2.getParameters(motionController2.mId));
                            motionController2.mEndPoint.setState(rectAccess$20002, constraintSet2, i8, motionController2.mId);
                        } else if (motionLayout.mDebugPath != 0) {
                            Log.e("MotionLayout", Debug.getLocation() + "no widget for  " + Debug.getName(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
                i4 = i2 + 1;
                iArr2 = iArr;
                sparseArray2 = sparseArray;
                childCount = i;
            }
            SparseArray sparseArray3 = sparseArray2;
            int[] iArr3 = iArr2;
            int i9 = childCount;
            int i10 = 0;
            while (i10 < i9) {
                SparseArray sparseArray4 = sparseArray3;
                MotionController motionController3 = (MotionController) sparseArray4.get(iArr3[i10]);
                int i11 = motionController3.mStartMotionPath.mAnimateRelativeTo;
                if (i11 != -1) {
                    MotionController motionController4 = (MotionController) sparseArray4.get(i11);
                    motionController3.mStartMotionPath.setupRelative(motionController4, motionController4.mStartMotionPath);
                    motionController3.mEndMotionPath.setupRelative(motionController4, motionController4.mEndMotionPath);
                }
                i10++;
                sparseArray3 = sparseArray4;
            }
        }

        public final void computeStartEndSize(int i, int i2) {
            MotionLayout motionLayout = MotionLayout.this;
            int i3 = motionLayout.mLayoutWidget.mOptimizationLevel;
            if (motionLayout.mCurrentState == motionLayout.mBeginState) {
                ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutEnd;
                ConstraintSet constraintSet = this.mEnd;
                motionLayout.resolveSystem(constraintWidgetContainer, i3, (constraintSet == null || constraintSet.mRotate == 0) ? i : i2, (constraintSet == null || constraintSet.mRotate == 0) ? i2 : i);
                ConstraintSet constraintSet2 = this.mStart;
                if (constraintSet2 != null) {
                    ConstraintWidgetContainer constraintWidgetContainer2 = this.mLayoutStart;
                    int i4 = constraintSet2.mRotate;
                    int i5 = i4 == 0 ? i : i2;
                    if (i4 == 0) {
                        i = i2;
                    }
                    motionLayout.resolveSystem(constraintWidgetContainer2, i3, i5, i);
                    return;
                }
                return;
            }
            ConstraintSet constraintSet3 = this.mStart;
            if (constraintSet3 != null) {
                ConstraintWidgetContainer constraintWidgetContainer3 = this.mLayoutStart;
                int i6 = constraintSet3.mRotate;
                motionLayout.resolveSystem(constraintWidgetContainer3, i3, i6 == 0 ? i : i2, i6 == 0 ? i2 : i);
            }
            ConstraintWidgetContainer constraintWidgetContainer4 = this.mLayoutEnd;
            ConstraintSet constraintSet4 = this.mEnd;
            int i7 = (constraintSet4 == null || constraintSet4.mRotate == 0) ? i : i2;
            if (constraintSet4 == null || constraintSet4.mRotate == 0) {
                i = i2;
            }
            motionLayout.resolveSystem(constraintWidgetContainer4, i3, i7, i);
        }

        public final void initFrom(ConstraintSet constraintSet, ConstraintSet constraintSet2) {
            this.mStart = constraintSet;
            this.mEnd = constraintSet2;
            this.mLayoutStart = new ConstraintWidgetContainer();
            ConstraintWidgetContainer constraintWidgetContainer = new ConstraintWidgetContainer();
            this.mLayoutEnd = constraintWidgetContainer;
            ConstraintWidgetContainer constraintWidgetContainer2 = this.mLayoutStart;
            boolean z = MotionLayout.IS_IN_EDIT_MODE;
            MotionLayout motionLayout = MotionLayout.this;
            ConstraintWidgetContainer constraintWidgetContainer3 = motionLayout.mLayoutWidget;
            ConstraintLayout.Measurer measurer = constraintWidgetContainer3.mMeasurer;
            constraintWidgetContainer2.mMeasurer = measurer;
            constraintWidgetContainer2.mDependencyGraph.mMeasurer = measurer;
            ConstraintLayout.Measurer measurer2 = constraintWidgetContainer3.mMeasurer;
            constraintWidgetContainer.mMeasurer = measurer2;
            constraintWidgetContainer.mDependencyGraph.mMeasurer = measurer2;
            constraintWidgetContainer2.mChildren.clear();
            this.mLayoutEnd.mChildren.clear();
            copy(motionLayout.mLayoutWidget, this.mLayoutStart);
            copy(motionLayout.mLayoutWidget, this.mLayoutEnd);
            if (motionLayout.mTransitionLastPosition > 0.5d) {
                if (constraintSet != null) {
                    setupConstraintWidget(this.mLayoutStart, constraintSet);
                }
                setupConstraintWidget(this.mLayoutEnd, constraintSet2);
            } else {
                setupConstraintWidget(this.mLayoutEnd, constraintSet2);
                if (constraintSet != null) {
                    setupConstraintWidget(this.mLayoutStart, constraintSet);
                }
            }
            this.mLayoutStart.mIsRtl = motionLayout.isRtl$1();
            ConstraintWidgetContainer constraintWidgetContainer4 = this.mLayoutStart;
            constraintWidgetContainer4.mBasicMeasureSolver.updateHierarchy(constraintWidgetContainer4);
            this.mLayoutEnd.mIsRtl = motionLayout.isRtl$1();
            ConstraintWidgetContainer constraintWidgetContainer5 = this.mLayoutEnd;
            constraintWidgetContainer5.mBasicMeasureSolver.updateHierarchy(constraintWidgetContainer5);
            ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
            if (layoutParams != null) {
                int i = layoutParams.width;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (i == -2) {
                    this.mLayoutStart.setHorizontalDimensionBehaviour(dimensionBehaviour);
                    this.mLayoutEnd.setHorizontalDimensionBehaviour(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    this.mLayoutStart.setVerticalDimensionBehaviour(dimensionBehaviour);
                    this.mLayoutEnd.setVerticalDimensionBehaviour(dimensionBehaviour);
                }
            }
        }

        public final void reEvaluateState() {
            ConstraintWidgetContainer constraintWidgetContainer;
            boolean z;
            MotionLayout motionLayout = MotionLayout.this;
            int i = motionLayout.mLastWidthMeasureSpec;
            int i2 = motionLayout.mLastHeightMeasureSpec;
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            motionLayout.mWidthMeasureMode = mode;
            motionLayout.mHeightMeasureMode = mode2;
            computeStartEndSize(i, i2);
            int i3 = 0;
            if (!(motionLayout.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                computeStartEndSize(i, i2);
                motionLayout.mStartWrapWidth = this.mLayoutStart.getWidth();
                motionLayout.mStartWrapHeight = this.mLayoutStart.getHeight();
                motionLayout.mEndWrapWidth = this.mLayoutEnd.getWidth();
                int height = this.mLayoutEnd.getHeight();
                motionLayout.mEndWrapHeight = height;
                motionLayout.mMeasureDuringTransition = (motionLayout.mStartWrapWidth == motionLayout.mEndWrapWidth && motionLayout.mStartWrapHeight == height) ? false : true;
            }
            int i4 = motionLayout.mStartWrapWidth;
            int i5 = motionLayout.mStartWrapHeight;
            int i6 = motionLayout.mWidthMeasureMode;
            if (i6 == Integer.MIN_VALUE || i6 == 0) {
                i4 = (int) ((motionLayout.mPostInterpolationPosition * (motionLayout.mEndWrapWidth - i4)) + i4);
            }
            int i7 = motionLayout.mHeightMeasureMode;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                i5 = (int) ((motionLayout.mPostInterpolationPosition * (motionLayout.mEndWrapHeight - i5)) + i5);
            }
            ConstraintWidgetContainer constraintWidgetContainer2 = this.mLayoutStart;
            if (constraintWidgetContainer2.mWidthMeasuredTooSmall || this.mLayoutEnd.mWidthMeasuredTooSmall) {
                constraintWidgetContainer = constraintWidgetContainer2;
                z = true;
            } else {
                constraintWidgetContainer = constraintWidgetContainer2;
                z = false;
            }
            motionLayout.resolveMeasuredDimension(i, i2, i4, i5, z, constraintWidgetContainer.mHeightMeasuredTooSmall || this.mLayoutEnd.mHeightMeasuredTooSmall);
            int childCount = motionLayout.getChildCount();
            motionLayout.mModel.build();
            motionLayout.mInTransition = true;
            SparseArray sparseArray = new SparseArray();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = motionLayout.getChildAt(i8);
                sparseArray.put(childAt.getId(), (MotionController) motionLayout.mFrameArrayList.get(childAt));
            }
            int width = motionLayout.getWidth();
            int height2 = motionLayout.getHeight();
            MotionScene.Transition transition = motionLayout.mScene.mCurrentTransition;
            int i9 = transition != null ? transition.mPathMotionArc : -1;
            if (i9 != -1) {
                for (int i10 = 0; i10 < childCount; i10++) {
                    MotionController motionController = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i10));
                    if (motionController != null) {
                        motionController.mPathMotionArc = i9;
                    }
                }
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = new int[motionLayout.mFrameArrayList.size()];
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                MotionController motionController2 = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i12));
                int i13 = motionController2.mStartMotionPath.mAnimateRelativeTo;
                if (i13 != -1) {
                    sparseBooleanArray.put(i13, true);
                    iArr[i11] = motionController2.mStartMotionPath.mAnimateRelativeTo;
                    i11++;
                }
            }
            for (int i14 = 0; i14 < i11; i14++) {
                MotionController motionController3 = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.findViewById(iArr[i14]));
                if (motionController3 != null) {
                    motionLayout.mScene.getKeyFrames(motionController3);
                    motionController3.setup(width, height2, System.nanoTime());
                }
            }
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt2 = motionLayout.getChildAt(i15);
                MotionController motionController4 = (MotionController) motionLayout.mFrameArrayList.get(childAt2);
                if (!sparseBooleanArray.get(childAt2.getId()) && motionController4 != null) {
                    motionLayout.mScene.getKeyFrames(motionController4);
                    motionController4.setup(width, height2, System.nanoTime());
                }
            }
            MotionScene.Transition transition2 = motionLayout.mScene.mCurrentTransition;
            float f = transition2 != null ? transition2.mStagger : 0.0f;
            if (f != 0.0f) {
                boolean z2 = ((double) f) < 0.0d;
                float fAbs = Math.abs(f);
                float fMax = -3.4028235E38f;
                float fMin = Float.MAX_VALUE;
                float fMax2 = -3.4028235E38f;
                float fMin2 = Float.MAX_VALUE;
                for (int i16 = 0; i16 < childCount; i16++) {
                    MotionController motionController5 = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i16));
                    if (!Float.isNaN(motionController5.mMotionStagger)) {
                        for (int i17 = 0; i17 < childCount; i17++) {
                            MotionController motionController6 = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i17));
                            if (!Float.isNaN(motionController6.mMotionStagger)) {
                                fMin = Math.min(fMin, motionController6.mMotionStagger);
                                fMax = Math.max(fMax, motionController6.mMotionStagger);
                            }
                        }
                        while (i3 < childCount) {
                            MotionController motionController7 = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i3));
                            if (!Float.isNaN(motionController7.mMotionStagger)) {
                                motionController7.mStaggerScale = 1.0f / (1.0f - fAbs);
                                if (z2) {
                                    motionController7.mStaggerOffset = fAbs - (((fMax - motionController7.mMotionStagger) / (fMax - fMin)) * fAbs);
                                } else {
                                    motionController7.mStaggerOffset = fAbs - (((motionController7.mMotionStagger - fMin) * fAbs) / (fMax - fMin));
                                }
                            }
                            i3++;
                        }
                        return;
                    }
                    MotionPaths motionPaths = motionController5.mEndMotionPath;
                    float f2 = motionPaths.mX;
                    float f3 = motionPaths.mY;
                    float f4 = z2 ? f3 - f2 : f3 + f2;
                    fMin2 = Math.min(fMin2, f4);
                    fMax2 = Math.max(fMax2, f4);
                }
                while (i3 < childCount) {
                    MotionController motionController8 = (MotionController) motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i3));
                    MotionPaths motionPaths2 = motionController8.mEndMotionPath;
                    float f5 = motionPaths2.mX;
                    float f6 = motionPaths2.mY;
                    float f7 = z2 ? f6 - f5 : f6 + f5;
                    motionController8.mStaggerScale = 1.0f / (1.0f - fAbs);
                    motionController8.mStaggerOffset = fAbs - (((f7 - fMin2) * fAbs) / (fMax2 - fMin2));
                    i3++;
                }
            }
        }

        public final void setupConstraintWidget(ConstraintWidgetContainer constraintWidgetContainer, ConstraintSet constraintSet) {
            SparseArray sparseArray = new SparseArray();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, constraintWidgetContainer);
            MotionLayout motionLayout = MotionLayout.this;
            sparseArray.put(motionLayout.getId(), constraintWidgetContainer);
            if (constraintSet != null && constraintSet.mRotate != 0) {
                ConstraintWidgetContainer constraintWidgetContainer2 = this.mLayoutEnd;
                int i = motionLayout.mLayoutWidget.mOptimizationLevel;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(motionLayout.getHeight(), 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(motionLayout.getWidth(), 1073741824);
                boolean z = MotionLayout.IS_IN_EDIT_MODE;
                motionLayout.resolveSystem(constraintWidgetContainer2, i, iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            ArrayList arrayList = constraintWidgetContainer.mChildren;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ConstraintWidget constraintWidget = (ConstraintWidget) obj;
                constraintWidget.mAnimated = true;
                sparseArray.put(((View) constraintWidget.mCompanionWidget).getId(), constraintWidget);
            }
            ArrayList arrayList2 = constraintWidgetContainer.mChildren;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                int i4 = i3 + 1;
                ConstraintWidget constraintWidget2 = (ConstraintWidget) arrayList2.get(i3);
                View view = (View) constraintWidget2.mCompanionWidget;
                constraintSet.applyToLayoutParams(view.getId(), layoutParams);
                constraintWidget2.setWidth(constraintSet.getWidth(view.getId()));
                constraintWidget2.setHeight(constraintSet.getHeight(view.getId()));
                if (view instanceof ConstraintHelper) {
                    constraintSet.applyToHelper((ConstraintHelper) view, constraintWidget2, layoutParams, sparseArray);
                    if (view instanceof androidx.constraintlayout.widget.Barrier) {
                        ((androidx.constraintlayout.widget.Barrier) view).validateParams();
                    }
                }
                layoutParams.resolveLayoutDirection(motionLayout.getLayoutDirection());
                boolean z2 = MotionLayout.IS_IN_EDIT_MODE;
                motionLayout.applyConstraintsFromLayoutParams(false, view, constraintWidget2, layoutParams, sparseArray);
                if (constraintSet.getVisibilityMode(view.getId()) == 1) {
                    constraintWidget2.mVisibility = view.getVisibility();
                } else {
                    constraintWidget2.mVisibility = constraintSet.getVisibility(view.getId());
                }
                i3 = i4;
            }
            ArrayList arrayList3 = constraintWidgetContainer.mChildren;
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj2 = arrayList3.get(i5);
                i5++;
                ConstraintWidget constraintWidget3 = (ConstraintWidget) obj2;
                if (constraintWidget3 instanceof VirtualLayout) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) constraintWidget3.mCompanionWidget;
                    HelperWidget helperWidget = (HelperWidget) constraintWidget3;
                    constraintHelper.getClass();
                    helperWidget.mWidgetsCount = 0;
                    Arrays.fill(helperWidget.mWidgets, (Object) null);
                    for (int i6 = 0; i6 < constraintHelper.mCount; i6++) {
                        helperWidget.add((ConstraintWidget) sparseArray.get(constraintHelper.mIds[i6]));
                    }
                    VirtualLayout virtualLayout = (VirtualLayout) helperWidget;
                    for (int i7 = 0; i7 < virtualLayout.mWidgetsCount; i7++) {
                        ConstraintWidget constraintWidget4 = virtualLayout.mWidgets[i7];
                        if (constraintWidget4 != null) {
                            constraintWidget4.mInVirtualLayout = true;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MyTracker {
        public static MyTracker sMe = new MyTracker();
        public VelocityTracker mTracker;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StateCache {
        public float mProgress = Float.NaN;
        public int mStartState = -1;
        public int mEndState = -1;

        public StateCache() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class TransitionState {
        public static final /* synthetic */ TransitionState[] $VALUES;
        public static final TransitionState FINISHED;
        public static final TransitionState MOVING;
        public static final TransitionState SETUP;
        public static final TransitionState UNDEFINED;

        static {
            TransitionState transitionState = new TransitionState("UNDEFINED", 0);
            UNDEFINED = transitionState;
            TransitionState transitionState2 = new TransitionState("SETUP", 1);
            SETUP = transitionState2;
            TransitionState transitionState3 = new TransitionState("MOVING", 2);
            MOVING = transitionState3;
            TransitionState transitionState4 = new TransitionState("FINISHED", 3);
            FINISHED = transitionState4;
            $VALUES = new TransitionState[]{transitionState, transitionState2, transitionState3, transitionState4};
        }

        public static TransitionState valueOf(String str) {
            return (TransitionState) Enum.valueOf(TransitionState.class, str);
        }

        public static TransitionState[] values() {
            return (TransitionState[]) $VALUES.clone();
        }
    }

    public MotionLayout(Context context) {
        super(context);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new StopLogic();
        this.mDecelerateLogic = new DecelerateInterpolator();
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new KeyCache();
        this.mInLayout = false;
        this.mOnComplete = null;
        this.mPreRotate = new HashMap();
        this.mTempRect = new Rect();
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new Model();
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList();
        init(null);
    }

    public static Rect access$2000(MotionLayout motionLayout, ConstraintWidget constraintWidget) {
        motionLayout.mTempRect.top = constraintWidget.getY();
        motionLayout.mTempRect.left = constraintWidget.getX();
        Rect rect = motionLayout.mTempRect;
        int width = constraintWidget.getWidth();
        Rect rect2 = motionLayout.mTempRect;
        rect.right = width + rect2.left;
        int height = constraintWidget.getHeight();
        Rect rect3 = motionLayout.mTempRect;
        rect2.bottom = height + rect3.top;
        return rect3;
    }

    public final void animateTo(float f) {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            return;
        }
        float f2 = this.mTransitionLastPosition;
        float f3 = this.mTransitionPosition;
        if (f2 != f3 && this.mTransitionInstantly) {
            this.mTransitionLastPosition = f3;
        }
        float f4 = this.mTransitionLastPosition;
        if (f4 == f) {
            return;
        }
        this.mTemporalInterpolator = false;
        this.mTransitionGoalPosition = f;
        this.mTransitionDuration = (motionScene.mCurrentTransition != null ? r3.mDuration : motionScene.mDefaultDuration) / 1000.0f;
        setProgress(f);
        Interpolator interpolatorLoadInterpolator = null;
        this.mInterpolator = null;
        MotionScene motionScene2 = this.mScene;
        MotionScene.Transition transition = motionScene2.mCurrentTransition;
        int i = transition.mDefaultInterpolator;
        if (i == -2) {
            interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(motionScene2.mMotionLayout.getContext(), motionScene2.mCurrentTransition.mDefaultInterpolatorID);
        } else if (i == -1) {
            Easing interpolator = Easing.getInterpolator(transition.mDefaultInterpolatorString);
            MotionScene.AnonymousClass1 anonymousClass1 = new MotionScene.AnonymousClass1();
            anonymousClass1.val$easing = interpolator;
            VarHandle.storeStoreFence();
            interpolatorLoadInterpolator = anonymousClass1;
        } else if (i == 0) {
            interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
        } else if (i == 1) {
            interpolatorLoadInterpolator = new AccelerateInterpolator();
        } else if (i == 2) {
            interpolatorLoadInterpolator = new android.view.animation.DecelerateInterpolator();
        } else if (i == 4) {
            interpolatorLoadInterpolator = new BounceInterpolator();
        } else if (i == 5) {
            interpolatorLoadInterpolator = new OvershootInterpolator();
        } else if (i == 6) {
            interpolatorLoadInterpolator = new AnticipateInterpolator();
        }
        this.mProgressInterpolator = interpolatorLoadInterpolator;
        this.mTransitionInstantly = false;
        this.mAnimationStartTime = System.nanoTime();
        this.mInTransition = true;
        this.mTransitionPosition = f4;
        this.mTransitionLastPosition = f4;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        int i3;
        Iterator it;
        int i4;
        int i5;
        float f2;
        float f3;
        MotionController motionController;
        float fCos;
        float[] fArr;
        float f4;
        float fMin;
        int i6;
        double d;
        int i7;
        float f5;
        ViewTransitionController viewTransitionController;
        ArrayList arrayList;
        evaluate(false);
        MotionScene motionScene = this.mScene;
        if (motionScene != null && (viewTransitionController = motionScene.mViewTransitionController) != null && (arrayList = viewTransitionController.mAnimations) != null) {
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((ViewTransition.Animate) obj).mutate();
            }
            viewTransitionController.mAnimations.removeAll(viewTransitionController.mRemoveList);
            viewTransitionController.mRemoveList.clear();
            if (viewTransitionController.mAnimations.isEmpty()) {
                viewTransitionController.mAnimations = null;
            }
        }
        super.dispatchDraw(canvas);
        if (this.mScene == null) {
            return;
        }
        int i9 = 1;
        if ((this.mDebugPath & 1) == 1 && !isInEditMode()) {
            this.mFrames++;
            long jNanoTime = System.nanoTime();
            long j = this.mLastDrawTime;
            if (j != -1) {
                if (jNanoTime - j > 200000000) {
                    this.mLastFps = ((int) ((this.mFrames / (r10 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.mFrames = 0;
                    this.mLastDrawTime = jNanoTime;
                }
            } else {
                this.mLastDrawTime = jNanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            float f6 = ((int) (this.mTransitionLastPosition * 1000.0f)) / 10.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(this.mLastFps);
            sb.append(" fps ");
            int i10 = this.mBeginState;
            String strM = MediaType$$ExternalSyntheticOutline0.m(sb, i10 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i10), " -> ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM);
            int i11 = this.mEndState;
            sb2.append(i11 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i11));
            sb2.append(" (progress: ");
            sb2.append(f6);
            sb2.append(" ) state=");
            int i12 = this.mCurrentState;
            sb2.append(i12 == -1 ? "undefined" : i12 != -1 ? getContext().getResources().getResourceEntryName(i12) : "UNDEFINED");
            String string = sb2.toString();
            paint.setColor(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.mDebugPath > 1) {
            if (this.mDevModeDraw == null) {
                DevModeDraw devModeDraw = new DevModeDraw();
                devModeDraw.this$0 = this;
                devModeDraw.mBounds = new Rect();
                devModeDraw.mShadowTranslate = 1;
                Paint paint2 = new Paint();
                devModeDraw.mPaint = paint2;
                paint2.setAntiAlias(true);
                paint2.setColor(-21965);
                paint2.setStrokeWidth(2.0f);
                i = 0;
                Paint.Style style = Paint.Style.STROKE;
                paint2.setStyle(style);
                Paint paint3 = new Paint();
                devModeDraw.mPaintKeyframes = paint3;
                paint3.setAntiAlias(true);
                paint3.setColor(-2067046);
                paint3.setStrokeWidth(2.0f);
                paint3.setStyle(style);
                Paint paint4 = new Paint();
                devModeDraw.mPaintGraph = paint4;
                paint4.setAntiAlias(true);
                paint4.setColor(-13391360);
                paint4.setStrokeWidth(2.0f);
                paint4.setStyle(style);
                Paint paint5 = new Paint();
                devModeDraw.mTextPaint = paint5;
                paint5.setAntiAlias(true);
                paint5.setColor(-13391360);
                f = 2.0f;
                paint5.setTextSize(getContext().getResources().getDisplayMetrics().density * 12.0f);
                devModeDraw.mRectangle = new float[8];
                Paint paint6 = new Paint();
                devModeDraw.mFillPaint = paint6;
                paint6.setAntiAlias(true);
                paint4.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
                devModeDraw.mKeyFramePoints = new float[100];
                devModeDraw.mPathMode = new int[50];
                VarHandle.storeStoreFence();
                this.mDevModeDraw = devModeDraw;
            } else {
                i = 0;
                f = 2.0f;
            }
            DevModeDraw devModeDraw2 = this.mDevModeDraw;
            HashMap map = this.mFrameArrayList;
            MotionScene motionScene2 = this.mScene;
            MotionScene.Transition transition = motionScene2.mCurrentTransition;
            int i13 = transition != null ? transition.mDuration : motionScene2.mDefaultDuration;
            int i14 = this.mDebugPath;
            int i15 = devModeDraw2.mShadowTranslate;
            MotionLayout motionLayout = devModeDraw2.this$0;
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!motionLayout.isInEditMode() && (i14 & 1) == 2) {
                String str = motionLayout.getContext().getResources().getResourceName(motionLayout.mEndState) + ":" + motionLayout.mTransitionLastPosition;
                canvas.drawText(str, 10.0f, motionLayout.getHeight() - 30, devModeDraw2.mTextPaint);
                canvas.drawText(str, 11.0f, motionLayout.getHeight() - 29, devModeDraw2.mPaint);
            }
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                MotionController motionController2 = (MotionController) it2.next();
                MotionPaths motionPaths = motionController2.mStartMotionPath;
                int iMax = motionPaths.mDrawPath;
                ArrayList arrayList2 = motionController2.mMotionPaths;
                int size2 = arrayList2.size();
                int i16 = i;
                while (i16 < size2) {
                    Object obj2 = arrayList2.get(i16);
                    i16++;
                    iMax = Math.max(iMax, ((MotionPaths) obj2).mDrawPath);
                }
                int iMax2 = Math.max(iMax, motionController2.mEndMotionPath.mDrawPath);
                if (i14 > 0 && iMax2 == 0) {
                    iMax2 = i9;
                }
                if (iMax2 != 0) {
                    float[] fArr2 = devModeDraw2.mKeyFramePoints;
                    int[] iArr = devModeDraw2.mPathMode;
                    if (fArr2 != null) {
                        double[] timePoints = motionController2.mSpline[i].getTimePoints();
                        if (iArr != null) {
                            ArrayList arrayList3 = motionController2.mMotionPaths;
                            int size3 = arrayList3.size();
                            int i17 = i;
                            int i18 = i17;
                            while (i17 < size3) {
                                Object obj3 = arrayList3.get(i17);
                                i17++;
                                iArr[i18] = ((MotionPaths) obj3).mMode;
                                i18++;
                            }
                        }
                        int i19 = i;
                        int i20 = i19;
                        while (i19 < timePoints.length) {
                            motionController2.mSpline[i].getPos(timePoints[i19], motionController2.mInterpolateData);
                            motionController2.mStartMotionPath.getCenter(timePoints[i19], motionController2.mInterpolateVariables, motionController2.mInterpolateData, fArr2, i20);
                            i20 += 2;
                            i19++;
                        }
                        i2 = i20 / 2;
                    } else {
                        i2 = i;
                    }
                    devModeDraw2.mKeyFrameCount = i2;
                    if (iMax2 >= 1) {
                        int i21 = i13 / 16;
                        float[] fArr3 = devModeDraw2.mPoints;
                        if (fArr3 == null || fArr3.length != i21 * 2) {
                            devModeDraw2.mPoints = new float[i21 * 2];
                            devModeDraw2.mPath = new Path();
                        }
                        float f7 = i15;
                        canvas.translate(f7, f7);
                        devModeDraw2.mPaint.setColor(1996488704);
                        devModeDraw2.mFillPaint.setColor(1996488704);
                        devModeDraw2.mPaintKeyframes.setColor(1996488704);
                        devModeDraw2.mPaintGraph.setColor(1996488704);
                        float[] fArr4 = devModeDraw2.mPoints;
                        float f8 = 1.0f / (i21 - 1);
                        HashMap map2 = motionController2.mAttributesMap;
                        ViewSpline viewSpline = map2 == null ? null : (ViewSpline) map2.get("translationX");
                        HashMap map3 = motionController2.mAttributesMap;
                        float f9 = 1.0f;
                        ViewSpline viewSpline2 = map3 == null ? null : (ViewSpline) map3.get("translationY");
                        i3 = i14;
                        HashMap map4 = motionController2.mCycleMap;
                        ViewOscillator viewOscillator = map4 == null ? null : (ViewOscillator) map4.get("translationX");
                        HashMap map5 = motionController2.mCycleMap;
                        ViewOscillator viewOscillator2 = map5 == null ? null : (ViewOscillator) map5.get("translationY");
                        int i22 = i;
                        while (i22 < i21) {
                            Iterator it3 = it2;
                            float f10 = i22 * f8;
                            float f11 = motionController2.mStaggerScale;
                            if (f11 != f9) {
                                float f12 = motionController2.mStaggerOffset;
                                if (f10 < f12) {
                                    f5 = f12;
                                    fMin = 0.0f;
                                } else {
                                    f5 = f12;
                                    fMin = f10;
                                }
                                fArr = fArr4;
                                f4 = f8;
                                if (fMin > f5 && fMin < 1.0d) {
                                    fMin = Math.min((fMin - f5) * f11, f9);
                                }
                            } else {
                                fArr = fArr4;
                                f4 = f8;
                                fMin = f10;
                            }
                            double d2 = fMin;
                            int i23 = i21;
                            Easing easing = motionPaths.mKeyFrameEasing;
                            ArrayList arrayList4 = motionController2.mMotionPaths;
                            int size4 = arrayList4.size();
                            int i24 = i22;
                            int i25 = i;
                            Easing easing2 = easing;
                            float f13 = Float.NaN;
                            float f14 = 0.0f;
                            while (i25 < size4) {
                                Object obj4 = arrayList4.get(i25);
                                i25++;
                                ArrayList arrayList5 = arrayList4;
                                MotionPaths motionPaths2 = (MotionPaths) obj4;
                                int i26 = size4;
                                Easing easing3 = motionPaths2.mKeyFrameEasing;
                                if (easing3 != null) {
                                    float f15 = motionPaths2.mTime;
                                    if (f15 < fMin) {
                                        f14 = f15;
                                        easing2 = easing3;
                                    } else if (Float.isNaN(f13)) {
                                        f13 = motionPaths2.mTime;
                                    }
                                }
                                size4 = i26;
                                arrayList4 = arrayList5;
                            }
                            if (easing2 != null) {
                                if (Float.isNaN(f13)) {
                                    f13 = 1.0f;
                                }
                                i6 = i13;
                                d = (((float) easing2.get((fMin - f14) / r24)) * (f13 - f14)) + f14;
                            } else {
                                i6 = i13;
                                d = d2;
                            }
                            motionController2.mSpline[i].getPos(d, motionController2.mInterpolateData);
                            ArcCurveFit arcCurveFit = motionController2.mArcSpline;
                            if (arcCurveFit != null) {
                                double[] dArr = motionController2.mInterpolateData;
                                i7 = i6;
                                if (dArr.length > 0) {
                                    arcCurveFit.getPos(d, dArr);
                                }
                            } else {
                                i7 = i6;
                            }
                            int i27 = i24 * 2;
                            motionController2.mStartMotionPath.getCenter(d, motionController2.mInterpolateVariables, motionController2.mInterpolateData, fArr, i27);
                            if (viewOscillator != null) {
                                fArr[i27] = viewOscillator.get(fMin) + fArr[i27];
                            } else if (viewSpline != null) {
                                fArr[i27] = viewSpline.get(fMin) + fArr[i27];
                            }
                            if (viewOscillator2 != null) {
                                int i28 = i27 + 1;
                                fArr[i28] = viewOscillator2.get(fMin) + fArr[i28];
                            } else if (viewSpline2 != null) {
                                int i29 = i27 + 1;
                                fArr[i29] = viewSpline2.get(fMin) + fArr[i29];
                            }
                            i22 = i24 + 1;
                            fArr4 = fArr;
                            it2 = it3;
                            f8 = f4;
                            i21 = i23;
                            i13 = i7;
                            f9 = 1.0f;
                        }
                        it = it2;
                        i5 = i13;
                        devModeDraw2.drawAll(canvas, iMax2, devModeDraw2.mKeyFrameCount, motionController2);
                        devModeDraw2.mPaint.setColor(-21965);
                        devModeDraw2.mPaintKeyframes.setColor(-2067046);
                        devModeDraw2.mFillPaint.setColor(-2067046);
                        devModeDraw2.mPaintGraph.setColor(-13391360);
                        float f16 = -i15;
                        canvas.translate(f16, f16);
                        devModeDraw2.drawAll(canvas, iMax2, devModeDraw2.mKeyFrameCount, motionController2);
                        char c = 5;
                        if (iMax2 == 5) {
                            float[] fArr5 = devModeDraw2.mRectangle;
                            devModeDraw2.mPath.reset();
                            int i30 = i;
                            while (i30 <= 50) {
                                int i31 = i30;
                                motionController2.mSpline[i].getPos(motionController2.getAdjustedPosition(i30 / 50, null), motionController2.mInterpolateData);
                                int[] iArr2 = motionController2.mInterpolateVariables;
                                double[] dArr2 = motionController2.mInterpolateData;
                                float f17 = motionPaths.mX;
                                float f18 = motionPaths.mY;
                                char c2 = c;
                                float f19 = motionPaths.mWidth;
                                float f20 = motionPaths.mHeight;
                                for (int i32 = i; i32 < iArr2.length; i32++) {
                                    float f21 = f18;
                                    float f22 = (float) dArr2[i32];
                                    int i33 = iArr2[i32];
                                    float f23 = f19;
                                    if (i33 == 1) {
                                        f18 = f21;
                                        f17 = f22;
                                    } else if (i33 == 2) {
                                        f18 = f22;
                                    } else if (i33 == 3) {
                                        f18 = f21;
                                        f19 = f22;
                                    } else if (i33 != 4) {
                                        f18 = f21;
                                    } else {
                                        f18 = f21;
                                        f20 = f22;
                                    }
                                    f19 = f23;
                                }
                                float f24 = f19;
                                float f25 = f18;
                                if (motionPaths.mRelativeToController != null) {
                                    double d3 = 0.0f;
                                    double d4 = f17;
                                    f3 = f20;
                                    motionController = motionController2;
                                    double d5 = f25;
                                    float fSin = (float) (((Math.sin(d5) * d4) + d3) - ((double) (f24 / f)));
                                    fCos = (float) ((d3 - (Math.cos(d5) * d4)) - ((double) (f3 / f)));
                                    f17 = fSin;
                                } else {
                                    f3 = f20;
                                    motionController = motionController2;
                                    fCos = f25;
                                }
                                float f26 = f17 + f24;
                                float f27 = fCos + f3;
                                Float.isNaN(Float.NaN);
                                Float.isNaN(Float.NaN);
                                float f28 = f17 + 0.0f;
                                float f29 = fCos + 0.0f;
                                float f30 = f26 + 0.0f;
                                float f31 = f27 + 0.0f;
                                fArr5[i] = f28;
                                fArr5[1] = f29;
                                fArr5[2] = f30;
                                fArr5[3] = f29;
                                fArr5[4] = f30;
                                fArr5[c2] = f31;
                                fArr5[6] = f28;
                                fArr5[7] = f31;
                                devModeDraw2.mPath.moveTo(f28, f29);
                                devModeDraw2.mPath.lineTo(fArr5[2], fArr5[3]);
                                devModeDraw2.mPath.lineTo(fArr5[4], fArr5[c2]);
                                devModeDraw2.mPath.lineTo(fArr5[6], fArr5[7]);
                                devModeDraw2.mPath.close();
                                i30 = i31 + 1;
                                motionController2 = motionController;
                                c = c2;
                            }
                            i4 = 1;
                            devModeDraw2.mPaint.setColor(1140850688);
                            f2 = f;
                            canvas.translate(f2, f2);
                            canvas.drawPath(devModeDraw2.mPath, devModeDraw2.mPaint);
                            canvas.translate(-2.0f, -2.0f);
                            devModeDraw2.mPaint.setColor(-65536);
                            canvas.drawPath(devModeDraw2.mPath, devModeDraw2.mPaint);
                        } else {
                            f2 = f;
                            i4 = 1;
                        }
                    } else {
                        i3 = i14;
                        it = it2;
                        i4 = 1;
                        i5 = i13;
                        f2 = f;
                    }
                    f = f2;
                    i9 = i4;
                    i14 = i3;
                    it2 = it;
                    i13 = i5;
                }
            }
            canvas.restore();
        }
    }

    public final void endTrigger(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            MotionController motionController = (MotionController) this.mFrameArrayList.get(getChildAt(i));
            if (motionController != null && "button".equals(Debug.getName(motionController.mView)) && motionController.mKeyTriggers != null) {
                int i2 = 0;
                while (true) {
                    KeyTrigger[] keyTriggerArr = motionController.mKeyTriggers;
                    if (i2 < keyTriggerArr.length) {
                        keyTriggerArr[i2].conditionallyFire(motionController.mView, z ? -100.0f : 100.0f);
                        i2++;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e0 A[PHI: r3
  0x00e0: PHI (r3v13 float) = (r3v12 float), (r3v14 float), (r3v14 float) binds: [B:49:0x00ae, B:60:0x00d4, B:62:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void evaluate(boolean r22) {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.evaluate(boolean):void");
    }

    public final void fireTransitionChange() {
        VolumeDialogRingerDrawerTransitionListener volumeDialogRingerDrawerTransitionListener = this.mTransitionListener;
        if (volumeDialogRingerDrawerTransitionListener == null) {
            return;
        }
        float f = this.mListenerPosition;
        float f2 = this.mTransitionPosition;
        if (f != f2) {
            this.mListenerState = -1;
            this.mListenerPosition = f2;
            if (volumeDialogRingerDrawerTransitionListener == null || !volumeDialogRingerDrawerTransitionListener.notifyProgressChangeEnabled) {
                return;
            }
            volumeDialogRingerDrawerTransitionListener.onProgressChanged.invoke(Float.valueOf(f2));
        }
    }

    public final void fireTransitionCompleted() {
        if (this.mTransitionListener != null && this.mListenerState == -1) {
            this.mListenerState = this.mCurrentState;
            int iIntValue = !this.mTransitionCompleted.isEmpty() ? ((Integer) CascadingMenuPopup$$ExternalSyntheticOutline0.m(this.mTransitionCompleted, 1)).intValue() : -1;
            int i = this.mCurrentState;
            if (iIntValue != i && i != -1) {
                this.mTransitionCompleted.add(Integer.valueOf(i));
            }
        }
        processTransitionCompleted();
        ViewTransition$$ExternalSyntheticLambda0 viewTransition$$ExternalSyntheticLambda0 = this.mOnComplete;
        if (viewTransition$$ExternalSyntheticLambda0 != null) {
            viewTransition$$ExternalSyntheticLambda0.run();
            this.mOnComplete = null;
        }
    }

    public final void getAnchorDpDt(int i, float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        HashMap map = this.mFrameArrayList;
        View viewById = getViewById(i);
        MotionController motionController = (MotionController) map.get(viewById);
        if (motionController == null) {
            MotionLayout$$ExternalSyntheticOutline0.m("WARNING could not find view id ", viewById == null ? SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "") : viewById.getContext().getResources().getResourceName(i), "MotionLayout");
            return;
        }
        MotionPaths motionPaths = motionController.mStartMotionPath;
        float[] fArr2 = motionController.mVelocity;
        float adjustedPosition = motionController.getAdjustedPosition(f, fArr2);
        CurveFit[] curveFitArr = motionController.mSpline;
        int i2 = 0;
        if (curveFitArr != null) {
            double d = adjustedPosition;
            curveFitArr[0].getSlope(d, motionController.mInterpolateVelocity);
            motionController.mSpline[0].getPos(d, motionController.mInterpolateData);
            float f4 = fArr2[0];
            while (true) {
                dArr = motionController.mInterpolateVelocity;
                if (i2 >= dArr.length) {
                    break;
                }
                dArr[i2] = dArr[i2] * ((double) f4);
                i2++;
            }
            ArcCurveFit arcCurveFit = motionController.mArcSpline;
            if (arcCurveFit != null) {
                double[] dArr2 = motionController.mInterpolateData;
                if (dArr2.length > 0) {
                    arcCurveFit.getPos(d, dArr2);
                    motionController.mArcSpline.getSlope(d, motionController.mInterpolateVelocity);
                    int[] iArr = motionController.mInterpolateVariables;
                    double[] dArr3 = motionController.mInterpolateVelocity;
                    double[] dArr4 = motionController.mInterpolateData;
                    motionPaths.getClass();
                    MotionPaths.setDpDt(f2, f3, fArr, iArr, dArr3, dArr4);
                }
            } else {
                int[] iArr2 = motionController.mInterpolateVariables;
                double[] dArr5 = motionController.mInterpolateData;
                motionPaths.getClass();
                MotionPaths.setDpDt(f2, f3, fArr, iArr2, dArr, dArr5);
            }
        } else {
            MotionPaths motionPaths2 = motionController.mEndMotionPath;
            float f5 = motionPaths2.mX - motionPaths.mX;
            float f6 = motionPaths2.mY - motionPaths.mY;
            float f7 = motionPaths2.mWidth - motionPaths.mWidth;
            float f8 = (motionPaths2.mHeight - motionPaths.mHeight) + f6;
            fArr[0] = ((f7 + f5) * f2) + ((1.0f - f2) * f5);
            fArr[1] = (f8 * f3) + ((1.0f - f3) * f6);
        }
        viewById.getY();
    }

    public final ConstraintSet getConstraintSet(int i) {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            return null;
        }
        return motionScene.getConstraintSet(i);
    }

    public final MotionScene.Transition getTransition(int i) {
        ArrayList arrayList = this.mScene.mTransitionList;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            MotionScene.Transition transition = (MotionScene.Transition) obj;
            if (transition.mId == i) {
                return transition;
            }
        }
        return null;
    }

    public final boolean handlesTouchEvent(float f, float f2, View view, MotionEvent motionEvent) {
        boolean z;
        boolean zOnTouchEvent;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (handlesTouchEvent((r3.getLeft() + f) - view.getScrollX(), (r3.getTop() + f2) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (!z) {
            this.mBoundsCheck.set(f, f2, (view.getRight() + f) - view.getLeft(), (view.getBottom() + f2) - view.getTop());
            if (motionEvent.getAction() != 0 || this.mBoundsCheck.contains(motionEvent.getX(), motionEvent.getY())) {
                float f3 = -f;
                float f4 = -f2;
                Matrix matrix = view.getMatrix();
                if (matrix.isIdentity()) {
                    motionEvent.offsetLocation(f3, f4);
                    zOnTouchEvent = view.onTouchEvent(motionEvent);
                    motionEvent.offsetLocation(-f3, -f4);
                } else {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(f3, f4);
                    if (this.mInverseMatrix == null) {
                        this.mInverseMatrix = new Matrix();
                    }
                    matrix.invert(this.mInverseMatrix);
                    motionEventObtain.transform(this.mInverseMatrix);
                    zOnTouchEvent = view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zOnTouchEvent) {
                    return true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    public final void init(AttributeSet attributeSet) {
        MotionScene motionScene;
        boolean z;
        boolean z2;
        IS_IN_EDIT_MODE = isInEditMode();
        int i = -1;
        int i2 = 0;
        i2 = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z3 = true;
            int i3 = 0;
            boolean z4 = true;
            while (i3 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i4 = 2;
                if (index == 2) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, i);
                    Context context = getContext();
                    MotionScene motionScene2 = new MotionScene();
                    motionScene2.mStateSet = null;
                    motionScene2.mCurrentTransition = null;
                    motionScene2.mTransitionList = new ArrayList();
                    motionScene2.mDefaultTransition = null;
                    motionScene2.mAbstractTransitionList = new ArrayList();
                    motionScene2.mConstraintSetMap = new SparseArray();
                    motionScene2.mConstraintSetIdMap = new HashMap();
                    motionScene2.mDeriveMap = new SparseIntArray();
                    motionScene2.mDefaultDuration = 400;
                    motionScene2.mLayoutDuringTransition = i2;
                    motionScene2.mIgnoreTouch = i2;
                    motionScene2.mMotionOutsideRegion = i2;
                    motionScene2.mMotionLayout = this;
                    ViewTransitionController viewTransitionController = new ViewTransitionController();
                    viewTransitionController.mViewTransitions = new ArrayList();
                    viewTransitionController.mTAG = "ViewTransitionController";
                    viewTransitionController.mRemoveList = new ArrayList();
                    viewTransitionController.mMotionLayout = this;
                    VarHandle.storeStoreFence();
                    motionScene2.mViewTransitionController = viewTransitionController;
                    XmlResourceParser xml = context.getResources().getXml(resourceId);
                    try {
                        MotionScene.Transition transition = null;
                        int eventType = xml.getEventType();
                        while (eventType != z3) {
                            if (eventType == i4) {
                                String name = xml.getName();
                                switch (name.hashCode()) {
                                    case -1349929691:
                                        if (name.equals("ConstraintSet")) {
                                            motionScene2.parseConstraintSet(context, xml);
                                        }
                                        break;
                                    case -1239391468:
                                        if (name.equals("KeyFrameSet")) {
                                            KeyFrames keyFrames = new KeyFrames(context, xml);
                                            if (transition != null) {
                                                transition.mKeyFramesList.add(keyFrames);
                                            }
                                        }
                                        break;
                                    case -687739768:
                                        if (name.equals("Include")) {
                                            motionScene2.parseInclude(context, xml);
                                        }
                                        break;
                                    case 61998586:
                                        if (name.equals("ViewTransition")) {
                                            ViewTransition viewTransition = new ViewTransition(context, xml);
                                            ViewTransitionController viewTransitionController2 = motionScene2.mViewTransitionController;
                                            viewTransitionController2.mViewTransitions.add(viewTransition);
                                            viewTransitionController2.mRelatedViews = null;
                                            int i5 = viewTransition.mOnStateTransition;
                                            if (i5 == 4 || i5 == 5) {
                                                ViewTransitionController.listenForSharedVariable(viewTransition);
                                            }
                                        }
                                        break;
                                    case 269306229:
                                        if (name.equals("Transition")) {
                                            ArrayList arrayList = motionScene2.mTransitionList;
                                            transition = new MotionScene.Transition(motionScene2, context, xml);
                                            arrayList.add(transition);
                                            if (motionScene2.mCurrentTransition == null && !transition.mIsAbstract) {
                                                motionScene2.mCurrentTransition = transition;
                                                TouchResponse touchResponse = transition.mTouchResponse;
                                                if (touchResponse != null) {
                                                    touchResponse.setRTL(motionScene2.mRtl);
                                                }
                                            }
                                            if (transition.mIsAbstract) {
                                                if (transition.mConstraintSetEnd == -1) {
                                                    motionScene2.mDefaultTransition = transition;
                                                } else {
                                                    motionScene2.mAbstractTransitionList.add(transition);
                                                }
                                                motionScene2.mTransitionList.remove(transition);
                                            }
                                        }
                                        break;
                                    case 312750793:
                                        if (name.equals("OnClick") && transition != null && !isInEditMode()) {
                                            transition.addOnClick(context, xml);
                                        }
                                        break;
                                    case 327855227:
                                        if (name.equals("OnSwipe")) {
                                            if (transition == null) {
                                                context.getResources().getResourceEntryName(resourceId);
                                                xml.getLineNumber();
                                            }
                                            if (transition != null) {
                                                transition.mTouchResponse = new TouchResponse(context, this, xml);
                                            }
                                        }
                                        break;
                                    case 793277014:
                                        if (name.equals("MotionScene")) {
                                            motionScene2.parseMotionSceneTags(context, xml);
                                        }
                                        break;
                                    case 1382829617:
                                        if (name.equals("StateSet")) {
                                            motionScene2.mStateSet = new StateSet(context, xml);
                                        }
                                        break;
                                    case 1942574248:
                                        if (name.equals("include")) {
                                            motionScene2.parseInclude(context, xml);
                                        }
                                        break;
                                }
                            }
                            eventType = xml.next();
                            z3 = true;
                            i4 = 2;
                        }
                    } catch (IOException e) {
                        Log.e("MotionScene", "Error parsing resource: " + resourceId, e);
                    } catch (XmlPullParserException e2) {
                        Log.e("MotionScene", "Error parsing resource: " + resourceId, e2);
                    }
                    motionScene2.mConstraintSetMap.put(R.id.motion_base, new ConstraintSet());
                    motionScene2.mConstraintSetIdMap.put("motion_base", Integer.valueOf(R.id.motion_base));
                    VarHandle.storeStoreFence();
                    this.mScene = motionScene2;
                    z = true;
                } else {
                    z = z3;
                    if (index == z) {
                        this.mCurrentState = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    } else if (index == 4) {
                        this.mTransitionGoalPosition = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                        this.mInTransition = z;
                    } else if (index == 0) {
                        z4 = typedArrayObtainStyledAttributes.getBoolean(index, z4);
                    } else {
                        if (index == 5) {
                            z2 = false;
                            z2 = false;
                            if (this.mDebugPath == 0) {
                                this.mDebugPath = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                            }
                        } else {
                            z2 = false;
                            z2 = false;
                            if (index == 3) {
                                this.mDebugPath = typedArrayObtainStyledAttributes.getInt(index, 0);
                            }
                        }
                        i3++;
                        z3 = z;
                        i = -1;
                        i2 = z2;
                    }
                }
                z2 = false;
                i3++;
                z3 = z;
                i = -1;
                i2 = z2;
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.mScene == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z4) {
                this.mScene = null;
            }
        }
        if (this.mDebugPath != 0) {
            MotionScene motionScene3 = this.mScene;
            if (motionScene3 == null) {
                Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            } else {
                int startId = motionScene3.getStartId();
                MotionScene motionScene4 = this.mScene;
                ConstraintSet constraintSet = motionScene4.getConstraintSet(motionScene4.getStartId());
                String name2 = Debug.getName(startId, getContext());
                int childCount = getChildCount();
                for (int i6 = i2; i6 < childCount; i6++) {
                    View childAt = getChildAt(i6);
                    int id = childAt.getId();
                    if (id == -1) {
                        StringBuilder sbM = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("CHECK: ", name2, " ALL VIEWS SHOULD HAVE ID's ");
                        sbM.append(childAt.getClass().getName());
                        sbM.append(" does not!");
                        Log.w("MotionLayout", sbM.toString());
                    }
                    if (constraintSet.getConstraint(id) == null) {
                        StringBuilder sbM2 = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("CHECK: ", name2, " NO CONSTRAINTS for ");
                        sbM2.append(Debug.getName(childAt));
                        Log.w("MotionLayout", sbM2.toString());
                    }
                }
                int[] knownIds = constraintSet.getKnownIds();
                for (int i7 = i2; i7 < knownIds.length; i7++) {
                    int i8 = knownIds[i7];
                    String name3 = Debug.getName(i8, getContext());
                    if (findViewById(knownIds[i7]) == null) {
                        Log.w("MotionLayout", "CHECK: " + name2 + " NO View matches id " + name3);
                    }
                    if (constraintSet.getHeight(i8) == -1) {
                        Log.w("MotionLayout", MotionLayout$$ExternalSyntheticOutline0.m("CHECK: ", name2, "(", name3, ") no LAYOUT_HEIGHT"));
                    }
                    if (constraintSet.getWidth(i8) == -1) {
                        Log.w("MotionLayout", MotionLayout$$ExternalSyntheticOutline0.m("CHECK: ", name2, "(", name3, ") no LAYOUT_HEIGHT"));
                    }
                }
                SparseIntArray sparseIntArray = new SparseIntArray();
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                ArrayList arrayList2 = this.mScene.mTransitionList;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    MotionScene.Transition transition2 = (MotionScene.Transition) obj;
                    MotionScene.Transition transition3 = this.mScene.mCurrentTransition;
                    if (transition2.mConstraintSetStart == transition2.mConstraintSetEnd) {
                        Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
                    }
                    int i9 = transition2.mConstraintSetStart;
                    int i10 = transition2.mConstraintSetEnd;
                    String name4 = Debug.getName(i9, getContext());
                    String name5 = Debug.getName(i10, getContext());
                    if (sparseIntArray.get(i9) == i10) {
                        Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + name4 + "->" + name5);
                    }
                    if (sparseIntArray2.get(i10) == i9) {
                        Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + name4 + "->" + name5);
                    }
                    sparseIntArray.put(i9, i10);
                    sparseIntArray2.put(i10, i9);
                    if (this.mScene.getConstraintSet(i9) == null) {
                        Log.e("MotionLayout", " no such constraintSetStart " + name4);
                    }
                    if (this.mScene.getConstraintSet(i10) == null) {
                        Log.e("MotionLayout", " no such constraintSetEnd " + name4);
                    }
                }
            }
        }
        if (this.mCurrentState != -1 || (motionScene = this.mScene) == null) {
            return;
        }
        this.mCurrentState = motionScene.getStartId();
        this.mBeginState = this.mScene.getStartId();
        MotionScene.Transition transition4 = this.mScene.mCurrentTransition;
        this.mEndState = transition4 == null ? -1 : transition4.mConstraintSetEnd;
    }

    public final void jumpToState(int i) {
        if (!isAttachedToWindow()) {
            this.mCurrentState = i;
        }
        if (this.mBeginState == i) {
            setProgress(0.0f);
        } else if (this.mEndState == i) {
            setProgress(1.0f);
        } else {
            setTransition(i, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        MotionScene.Transition transition;
        int i;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        MotionScene motionScene = this.mScene;
        if (motionScene != null && (i = this.mCurrentState) != -1) {
            ConstraintSet constraintSet = motionScene.getConstraintSet(i);
            MotionScene motionScene2 = this.mScene;
            loop0: for (int i2 = 0; i2 < motionScene2.mConstraintSetMap.size(); i2++) {
                int iKeyAt = motionScene2.mConstraintSetMap.keyAt(i2);
                int i3 = motionScene2.mDeriveMap.get(iKeyAt);
                int size = motionScene2.mDeriveMap.size();
                while (i3 > 0) {
                    if (i3 != iKeyAt) {
                        int i4 = size - 1;
                        if (size >= 0) {
                            i3 = motionScene2.mDeriveMap.get(i3);
                            size = i4;
                        }
                    }
                    Log.e("MotionScene", "Cannot be derived from yourself");
                    break loop0;
                }
                motionScene2.readConstraintChain(iKeyAt, this);
            }
            if (constraintSet != null) {
                constraintSet.applyTo(this);
            }
            this.mBeginState = this.mCurrentState;
        }
        onNewStateAttachHandlers();
        StateCache stateCache = this.mStateCache;
        TransitionState transitionState = TransitionState.MOVING;
        TransitionState transitionState2 = TransitionState.SETUP;
        if (stateCache == null) {
            MotionScene motionScene3 = this.mScene;
            if (motionScene3 == null || (transition = motionScene3.mCurrentTransition) == null || transition.mAutoTransition != 4) {
                return;
            }
            animateTo(1.0f);
            this.mOnComplete = null;
            setState(transitionState2);
            setState(transitionState);
            return;
        }
        MotionLayout motionLayout = MotionLayout.this;
        int i5 = stateCache.mStartState;
        if (i5 != -1 || stateCache.mEndState != -1) {
            if (i5 == -1) {
                motionLayout.transitionToState(stateCache.mEndState);
            } else {
                int i6 = stateCache.mEndState;
                if (i6 == -1) {
                    motionLayout.setState(i5);
                } else {
                    motionLayout.setTransition(i5, i6);
                }
            }
            motionLayout.setState(transitionState2);
        }
        if (Float.isNaN(Float.NaN)) {
            if (Float.isNaN(stateCache.mProgress)) {
                return;
            }
            motionLayout.setProgress(stateCache.mProgress);
            return;
        }
        float f = stateCache.mProgress;
        if (motionLayout.isAttachedToWindow()) {
            motionLayout.setProgress(f);
            motionLayout.setState(transitionState);
            motionLayout.mLastVelocity = Float.NaN;
            motionLayout.animateTo(0.0f);
        } else {
            if (motionLayout.mStateCache == null) {
                motionLayout.mStateCache = motionLayout.new StateCache();
            }
            motionLayout.mStateCache.mProgress = f;
        }
        stateCache.mProgress = Float.NaN;
        stateCache.mStartState = -1;
        stateCache.mEndState = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instruction units count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.mInLayout = true;
        try {
            if (this.mScene == null) {
                super.onLayout(z, i, i2, i3, i4);
                this.mInLayout = false;
                return;
            }
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (this.mLastLayoutWidth != i5 || this.mLastLayoutHeight != i6) {
                rebuildScene();
                evaluate(true);
            }
            this.mLastLayoutWidth = i5;
            this.mLastLayoutHeight = i6;
            this.mInLayout = false;
        } catch (Throwable th) {
            this.mInLayout = false;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        MotionScene.Transition transition;
        boolean z;
        float f;
        char c;
        TouchResponse touchResponse;
        float f2;
        TouchResponse touchResponse2;
        TouchResponse touchResponse3;
        TouchResponse touchResponse4;
        int i4;
        MotionScene motionScene = this.mScene;
        if (motionScene == null || (transition = motionScene.mCurrentTransition) == null || (z = transition.mDisable)) {
            return;
        }
        int i5 = -1;
        if (z || (touchResponse4 = transition.mTouchResponse) == null || (i4 = touchResponse4.mTouchRegionId) == -1 || view.getId() == i4) {
            MotionScene.Transition transition2 = motionScene.mCurrentTransition;
            if ((transition2 == null || (touchResponse3 = transition2.mTouchResponse) == null) ? false : touchResponse3.mMoveWhenScrollAtTop) {
                TouchResponse touchResponse5 = transition.mTouchResponse;
                if (touchResponse5 != null && (touchResponse5.mFlags & 4) != 0) {
                    i5 = i2;
                }
                float f3 = this.mTransitionPosition;
                if ((f3 == 1.0f || f3 == 0.0f) && view.canScrollVertically(i5)) {
                    return;
                }
            }
            TouchResponse touchResponse6 = transition.mTouchResponse;
            if (touchResponse6 == null || (touchResponse6.mFlags & 1) == 0) {
                f = 0.0f;
            } else {
                float f4 = i;
                float f5 = i2;
                MotionScene.Transition transition3 = motionScene.mCurrentTransition;
                if (transition3 == null || (touchResponse2 = transition3.mTouchResponse) == null) {
                    f = 0.0f;
                    f2 = 0.0f;
                } else {
                    float[] fArr = touchResponse2.mAnchorDpDt;
                    MotionLayout motionLayout = touchResponse2.mMotionLayout;
                    f = 0.0f;
                    motionLayout.getAnchorDpDt(touchResponse2.mTouchAnchorId, motionLayout.mTransitionLastPosition, touchResponse2.mTouchAnchorX, touchResponse2.mTouchAnchorY, fArr);
                    float f6 = touchResponse2.mTouchDirectionX;
                    if (f6 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f2 = (f4 * f6) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f2 = (f5 * touchResponse2.mTouchDirectionY) / fArr[1];
                    }
                }
                float f7 = this.mTransitionLastPosition;
                if ((f7 <= f && f2 < f) || (f7 >= 1.0f && f2 > f)) {
                    view.setNestedScrollingEnabled(false);
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                    anonymousClass3.val$target = view;
                    VarHandle.storeStoreFence();
                    view.post(anonymousClass3);
                    return;
                }
            }
            float f8 = this.mTransitionPosition;
            long jNanoTime = System.nanoTime();
            float f9 = i;
            this.mScrollTargetDX = f9;
            float f10 = i2;
            this.mScrollTargetDY = f10;
            this.mScrollTargetDT = (float) ((jNanoTime - this.mScrollTargetTime) * 1.0E-9d);
            this.mScrollTargetTime = jNanoTime;
            MotionScene.Transition transition4 = motionScene.mCurrentTransition;
            if (transition4 == null || (touchResponse = transition4.mTouchResponse) == null) {
                c = 1;
            } else {
                float[] fArr2 = touchResponse.mAnchorDpDt;
                MotionLayout motionLayout2 = touchResponse.mMotionLayout;
                float f11 = motionLayout2.mTransitionLastPosition;
                if (!touchResponse.mDragStarted) {
                    touchResponse.mDragStarted = true;
                    motionLayout2.setProgress(f11);
                }
                c = 1;
                touchResponse.mMotionLayout.getAnchorDpDt(touchResponse.mTouchAnchorId, f11, touchResponse.mTouchAnchorX, touchResponse.mTouchAnchorY, fArr2);
                if (Math.abs((touchResponse.mTouchDirectionY * fArr2[1]) + (touchResponse.mTouchDirectionX * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f12 = touchResponse.mTouchDirectionX;
                float fMax = Math.max(Math.min(f11 + (f12 != f ? (f9 * f12) / fArr2[0] : (f10 * touchResponse.mTouchDirectionY) / fArr2[1]), 1.0f), f);
                if (fMax != motionLayout2.mTransitionLastPosition) {
                    motionLayout2.setProgress(fMax);
                }
            }
            if (f8 != this.mTransitionPosition) {
                iArr[0] = i;
                iArr[c] = i2;
            }
            evaluate(false);
            if (iArr[0] == 0 && iArr[c] == 0) {
                return;
            }
            this.mUndergoingMotion = c;
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        this.mScrollTargetTime = System.nanoTime();
        this.mScrollTargetDT = 0.0f;
        this.mScrollTargetDX = 0.0f;
        this.mScrollTargetDY = 0.0f;
    }

    public final void onNewStateAttachHandlers() {
        MotionScene.Transition transition;
        TouchResponse touchResponse;
        View viewFindViewById;
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            return;
        }
        if (motionScene.autoTransition(this.mCurrentState, this)) {
            requestLayout();
            return;
        }
        int i = this.mCurrentState;
        if (i != -1) {
            MotionScene motionScene2 = this.mScene;
            ArrayList arrayList = motionScene2.mTransitionList;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                MotionScene.Transition transition2 = (MotionScene.Transition) obj;
                if (transition2.mOnClicks.size() > 0) {
                    ArrayList arrayList2 = transition2.mOnClicks;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        ((MotionScene.Transition.TransitionOnClick) obj2).removeOnClickListeners(this);
                    }
                }
            }
            ArrayList arrayList3 = motionScene2.mAbstractTransitionList;
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                MotionScene.Transition transition3 = (MotionScene.Transition) obj3;
                if (transition3.mOnClicks.size() > 0) {
                    ArrayList arrayList4 = transition3.mOnClicks;
                    int size4 = arrayList4.size();
                    int i5 = 0;
                    while (i5 < size4) {
                        Object obj4 = arrayList4.get(i5);
                        i5++;
                        ((MotionScene.Transition.TransitionOnClick) obj4).removeOnClickListeners(this);
                    }
                }
            }
            ArrayList arrayList5 = motionScene2.mTransitionList;
            int size5 = arrayList5.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj5 = arrayList5.get(i6);
                i6++;
                MotionScene.Transition transition4 = (MotionScene.Transition) obj5;
                if (transition4.mOnClicks.size() > 0) {
                    ArrayList arrayList6 = transition4.mOnClicks;
                    int size6 = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size6) {
                        Object obj6 = arrayList6.get(i7);
                        i7++;
                        ((MotionScene.Transition.TransitionOnClick) obj6).addOnClickListeners(this, i, transition4);
                    }
                }
            }
            ArrayList arrayList7 = motionScene2.mAbstractTransitionList;
            int size7 = arrayList7.size();
            int i8 = 0;
            while (i8 < size7) {
                Object obj7 = arrayList7.get(i8);
                i8++;
                MotionScene.Transition transition5 = (MotionScene.Transition) obj7;
                if (transition5.mOnClicks.size() > 0) {
                    ArrayList arrayList8 = transition5.mOnClicks;
                    int size8 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size8) {
                        Object obj8 = arrayList8.get(i9);
                        i9++;
                        ((MotionScene.Transition.TransitionOnClick) obj8).addOnClickListeners(this, i, transition5);
                    }
                }
            }
        }
        if (!this.mScene.supportTouch() || (transition = this.mScene.mCurrentTransition) == null || (touchResponse = transition.mTouchResponse) == null) {
            return;
        }
        MotionLayout motionLayout = touchResponse.mMotionLayout;
        int i10 = touchResponse.mTouchAnchorId;
        if (i10 != -1) {
            viewFindViewById = motionLayout.findViewById(i10);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + Debug.getName(touchResponse.mTouchAnchorId, motionLayout.getContext()));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new TouchResponse.AnonymousClass1());
            nestedScrollView.mOnScrollChangeListener = new TouchResponse.AnonymousClass2();
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        TouchResponse touchResponse;
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            boolean zIsRtl$1 = isRtl$1();
            motionScene.mRtl = zIsRtl$1;
            MotionScene.Transition transition = motionScene.mCurrentTransition;
            if (transition == null || (touchResponse = transition.mTouchResponse) == null) {
                return;
            }
            touchResponse.setRTL(zIsRtl$1);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        MotionScene.Transition transition;
        TouchResponse touchResponse;
        MotionScene motionScene = this.mScene;
        return (motionScene == null || (transition = motionScene.mCurrentTransition) == null || (touchResponse = transition.mTouchResponse) == null || (touchResponse.mFlags & 2) != 0) ? false : true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View view, int i) {
        TouchResponse touchResponse;
        int i2;
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            float f = this.mScrollTargetDT;
            if (f == 0.0f) {
                return;
            }
            float f2 = this.mScrollTargetDX / f;
            float f3 = this.mScrollTargetDY / f;
            MotionScene.Transition transition = motionScene.mCurrentTransition;
            if (transition == null || (touchResponse = transition.mTouchResponse) == null) {
                return;
            }
            float[] fArr = touchResponse.mAnchorDpDt;
            touchResponse.mDragStarted = false;
            MotionLayout motionLayout = touchResponse.mMotionLayout;
            float f4 = motionLayout.mTransitionLastPosition;
            motionLayout.getAnchorDpDt(touchResponse.mTouchAnchorId, f4, touchResponse.mTouchAnchorX, touchResponse.mTouchAnchorY, fArr);
            float f5 = touchResponse.mTouchDirectionX;
            float f6 = f5 != 0.0f ? (f2 * f5) / fArr[0] : (f3 * touchResponse.mTouchDirectionY) / fArr[1];
            if (!Float.isNaN(f6)) {
                f4 += f6 / 3.0f;
            }
            if (f4 == 0.0f || f4 == 1.0f || (i2 = touchResponse.mOnTouchUp) == 3) {
                return;
            }
            motionLayout.touchAnimateTo(i2, ((double) f4) >= 0.5d ? 1.0f : 0.0f, f6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0580  */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v20 */
    /* JADX WARN: Type inference failed for: r18v21 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r31) {
        /*
            Method dump skipped, instruction units count: 2013
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void parseLayoutDescription(int i) {
        this.mConstraintLayoutSpec = null;
    }

    public final void processTransitionCompleted() {
        if (this.mTransitionListener == null) {
            return;
        }
        ArrayList arrayList = this.mTransitionCompleted;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Integer num = (Integer) obj;
            if (this.mTransitionListener != null) {
                num.getClass();
            }
        }
        this.mTransitionCompleted.clear();
    }

    public final void rebuildScene() {
        this.mModel.reEvaluateState();
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        MotionScene motionScene;
        MotionScene.Transition transition;
        if (!this.mMeasureDuringTransition && this.mCurrentState == -1 && (motionScene = this.mScene) != null && (transition = motionScene.mCurrentTransition) != null) {
            int i = transition.mLayoutDuringTransition;
            if (i == 0) {
                return;
            }
            if (i == 2) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    ((MotionController) this.mFrameArrayList.get(getChildAt(i2))).mForceMeasure = true;
                }
                return;
            }
        }
        super.requestLayout();
    }

    public final void setProgress(float f) {
        if (f < 0.0f || f > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new StateCache();
            }
            this.mStateCache.mProgress = f;
            return;
        }
        TransitionState transitionState = TransitionState.FINISHED;
        TransitionState transitionState2 = TransitionState.MOVING;
        if (f <= 0.0f) {
            if (this.mTransitionLastPosition == 1.0f && this.mCurrentState == this.mEndState) {
                setState(transitionState2);
            }
            this.mCurrentState = this.mBeginState;
            if (this.mTransitionLastPosition == 0.0f) {
                setState(transitionState);
            }
        } else if (f >= 1.0f) {
            if (this.mTransitionLastPosition == 0.0f && this.mCurrentState == this.mBeginState) {
                setState(transitionState2);
            }
            this.mCurrentState = this.mEndState;
            if (this.mTransitionLastPosition == 1.0f) {
                setState(transitionState);
            }
        } else {
            this.mCurrentState = -1;
            setState(transitionState2);
        }
        if (this.mScene == null) {
            return;
        }
        this.mTransitionInstantly = true;
        this.mTransitionGoalPosition = f;
        this.mTransitionPosition = f;
        this.mTransitionLastTime = -1L;
        this.mAnimationStartTime = -1L;
        this.mInterpolator = null;
        this.mInTransition = true;
        invalidate();
    }

    public final void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.mCurrentState == -1) {
            return;
        }
        TransitionState transitionState3 = this.mTransitionState;
        this.mTransitionState = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            fireTransitionChange();
        }
        int iOrdinal = transitionState3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && transitionState == transitionState2) {
                fireTransitionCompleted();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            fireTransitionChange();
        }
        if (transitionState == transitionState2) {
            fireTransitionCompleted();
        }
    }

    public final void setTransition(int i, int i2) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new StateCache();
            }
            StateCache stateCache = this.mStateCache;
            stateCache.mStartState = i;
            stateCache.mEndState = i2;
            return;
        }
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            this.mBeginState = i;
            this.mEndState = i2;
            motionScene.setTransition(i, i2);
            this.mModel.initFrom(this.mScene.getConstraintSet(i), this.mScene.getConstraintSet(i2));
            rebuildScene();
            this.mTransitionLastPosition = 0.0f;
            animateTo(0.0f);
        }
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return Debug.getName(this.mBeginState, context) + "->" + Debug.getName(this.mEndState, context) + " (pos:" + this.mTransitionLastPosition + " Dpos/Dt:" + this.mLastVelocity;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void touchAnimateTo(int r14, float r15, float r16) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.touchAnimateTo(int, float, float):void");
    }

    public final void transitionToState(int i) {
        StateSet stateSet;
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new StateCache();
            }
            this.mStateCache.mEndState = i;
            return;
        }
        MotionScene motionScene = this.mScene;
        if (motionScene != null && (stateSet = motionScene.mStateSet) != null) {
            int i2 = this.mCurrentState;
            float f = -1;
            StateSet.State state = (StateSet.State) stateSet.mStateList.get(i);
            if (state == null) {
                i2 = i;
            } else {
                int i3 = state.mConstraintID;
                if (f != -1.0f && f != -1.0f) {
                    ArrayList arrayList = state.mVariants;
                    int size = arrayList.size();
                    StateSet.Variant variant = null;
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            StateSet.Variant variant2 = (StateSet.Variant) obj;
                            if (variant2.match(f, f)) {
                                if (i2 == variant2.mConstraintID) {
                                    break;
                                } else {
                                    variant = variant2;
                                }
                            }
                        } else if (variant != null) {
                            i2 = variant.mConstraintID;
                        }
                    }
                } else if (i3 != i2) {
                    ArrayList arrayList2 = state.mVariants;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        if (i2 == ((StateSet.Variant) obj2).mConstraintID) {
                            break;
                        }
                    }
                    i2 = i3;
                }
            }
            if (i2 != -1) {
                i = i2;
            }
        }
        int i6 = this.mCurrentState;
        if (i6 == i) {
            return;
        }
        if (this.mBeginState == i) {
            animateTo(0.0f);
            return;
        }
        if (this.mEndState == i) {
            animateTo(1.0f);
            return;
        }
        this.mEndState = i;
        if (i6 != -1) {
            setTransition(i6, i);
            animateTo(1.0f);
            this.mTransitionLastPosition = 0.0f;
            animateTo(1.0f);
            this.mOnComplete = null;
            return;
        }
        this.mTemporalInterpolator = false;
        this.mTransitionGoalPosition = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionLastTime = System.nanoTime();
        this.mAnimationStartTime = System.nanoTime();
        this.mTransitionInstantly = false;
        this.mInterpolator = null;
        MotionScene motionScene2 = this.mScene;
        this.mTransitionDuration = (motionScene2.mCurrentTransition != null ? r4.mDuration : motionScene2.mDefaultDuration) / 1000.0f;
        this.mBeginState = -1;
        motionScene2.setTransition(-1, this.mEndState);
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        this.mFrameArrayList.clear();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            this.mFrameArrayList.put(childAt, new MotionController(childAt));
            sparseArray.put(childAt.getId(), (MotionController) this.mFrameArrayList.get(childAt));
        }
        this.mInTransition = true;
        this.mModel.initFrom(null, this.mScene.getConstraintSet(i));
        rebuildScene();
        this.mModel.build();
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            MotionController motionController = (MotionController) this.mFrameArrayList.get(childAt2);
            if (motionController != null) {
                MotionPaths motionPaths = motionController.mStartMotionPath;
                motionPaths.mTime = 0.0f;
                motionPaths.mPosition = 0.0f;
                motionPaths.setBounds(childAt2.getX(), childAt2.getY(), childAt2.getWidth(), childAt2.getHeight());
                MotionConstrainedPoint motionConstrainedPoint = motionController.mStartPoint;
                motionConstrainedPoint.getClass();
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                motionConstrainedPoint.mVisibility = childAt2.getVisibility();
                motionConstrainedPoint.mAlpha = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                motionConstrainedPoint.mElevation = childAt2.getElevation();
                motionConstrainedPoint.mRotation = childAt2.getRotation();
                motionConstrainedPoint.mRotationX = childAt2.getRotationX();
                motionConstrainedPoint.rotationY = childAt2.getRotationY();
                motionConstrainedPoint.mScaleX = childAt2.getScaleX();
                motionConstrainedPoint.mScaleY = childAt2.getScaleY();
                motionConstrainedPoint.mPivotX = childAt2.getPivotX();
                motionConstrainedPoint.mPivotY = childAt2.getPivotY();
                motionConstrainedPoint.mTranslationX = childAt2.getTranslationX();
                motionConstrainedPoint.mTranslationY = childAt2.getTranslationY();
                motionConstrainedPoint.mTranslationZ = childAt2.getTranslationZ();
            }
        }
        int width = getWidth();
        int height = getHeight();
        for (int i9 = 0; i9 < childCount; i9++) {
            MotionController motionController2 = (MotionController) this.mFrameArrayList.get(getChildAt(i9));
            if (motionController2 != null) {
                this.mScene.getKeyFrames(motionController2);
                motionController2.setup(width, height, System.nanoTime());
            }
        }
        MotionScene.Transition transition = this.mScene.mCurrentTransition;
        float f2 = transition != null ? transition.mStagger : 0.0f;
        if (f2 != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i10 = 0; i10 < childCount; i10++) {
                MotionPaths motionPaths2 = ((MotionController) this.mFrameArrayList.get(getChildAt(i10))).mEndMotionPath;
                float f3 = motionPaths2.mY + motionPaths2.mX;
                fMin = Math.min(fMin, f3);
                fMax = Math.max(fMax, f3);
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                MotionController motionController3 = (MotionController) this.mFrameArrayList.get(getChildAt(i11));
                MotionPaths motionPaths3 = motionController3.mEndMotionPath;
                float f4 = motionPaths3.mX;
                float f5 = motionPaths3.mY;
                motionController3.mStaggerScale = 1.0f / (1.0f - f2);
                motionController3.mStaggerOffset = f2 - ((((f4 + f5) - fMin) * f2) / (fMax - fMin));
            }
        }
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mInTransition = true;
        invalidate();
    }

    public final void updateState(int i, ConstraintSet constraintSet) {
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            motionScene.mConstraintSetMap.put(i, constraintSet);
        }
        this.mModel.initFrom(this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
        rebuildScene();
        if (this.mCurrentState == i) {
            constraintSet.applyTo(this);
        }
    }

    public final void viewTransition(int i, View... viewArr) {
        MotionScene motionScene = this.mScene;
        if (motionScene == null) {
            Log.e("MotionLayout", " no motionScene");
            return;
        }
        ViewTransitionController viewTransitionController = motionScene.mViewTransitionController;
        String str = viewTransitionController.mTAG;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = viewTransitionController.mViewTransitions;
        int size = arrayList2.size();
        ViewTransition viewTransition = null;
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            ViewTransition viewTransition2 = (ViewTransition) arrayList2.get(i2);
            if (viewTransition2.mId == i) {
                for (View view : viewArr) {
                    if (viewTransition2.checkTags(view)) {
                        arrayList.add(view);
                    }
                }
                if (arrayList.isEmpty()) {
                    viewTransition = viewTransition2;
                } else {
                    View[] viewArr2 = (View[]) arrayList.toArray(new View[0]);
                    MotionLayout motionLayout = viewTransitionController.mMotionLayout;
                    viewTransition = viewTransition2;
                    int i4 = motionLayout.mCurrentState;
                    if (viewTransition.mViewTransitionMode == 2) {
                        viewTransition.applyTransition(viewTransitionController, motionLayout, i4, null, viewArr2);
                    } else if (i4 == -1) {
                        Log.w(str, "No support for ViewTransition within transition yet. Currently: ".concat(motionLayout.toString()));
                    } else {
                        ConstraintSet constraintSet = motionLayout.getConstraintSet(i4);
                        if (constraintSet != null) {
                            viewTransition.applyTransition(viewTransitionController, viewTransitionController.mMotionLayout, i4, constraintSet, viewArr2);
                        }
                    }
                    arrayList.clear();
                }
            }
            i2 = i3;
        }
        if (viewTransition == null) {
            Log.e(str, " Could not find ViewTransition");
        }
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.mUndergoingMotion || i != 0 || i2 != 0) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
        }
        this.mUndergoingMotion = false;
    }

    public final void setState(int i) {
        ConstraintSet constraintSet;
        ConstraintLayoutStates.State state;
        setState(TransitionState.SETUP);
        this.mCurrentState = i;
        this.mBeginState = -1;
        this.mEndState = -1;
        ConstraintLayoutStates constraintLayoutStates = this.mConstraintLayoutSpec;
        if (constraintLayoutStates != null) {
            float f = -1;
            ConstraintLayout constraintLayout = constraintLayoutStates.mConstraintLayout;
            int i2 = constraintLayoutStates.mCurrentStateId;
            int i3 = 0;
            if (i2 == i) {
                if (i == -1) {
                    state = (ConstraintLayoutStates.State) constraintLayoutStates.mStateList.valueAt(0);
                } else {
                    state = (ConstraintLayoutStates.State) constraintLayoutStates.mStateList.get(i2);
                }
                int i4 = constraintLayoutStates.mCurrentConstraintNumber;
                if (i4 == -1 || !((ConstraintLayoutStates.Variant) state.mVariants.get(i4)).match(f, f)) {
                    while (true) {
                        if (i3 >= state.mVariants.size()) {
                            i3 = -1;
                            break;
                        } else if (((ConstraintLayoutStates.Variant) state.mVariants.get(i3)).match(f, f)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (constraintLayoutStates.mCurrentConstraintNumber == i3) {
                        return;
                    }
                    ConstraintSet constraintSet2 = i3 == -1 ? null : ((ConstraintLayoutStates.Variant) state.mVariants.get(i3)).mConstraintSet;
                    if (i3 != -1) {
                        int i5 = ((ConstraintLayoutStates.Variant) state.mVariants.get(i3)).mConstraintID;
                    }
                    if (constraintSet2 == null) {
                        return;
                    }
                    constraintLayoutStates.mCurrentConstraintNumber = i3;
                    constraintSet2.applyTo(constraintLayout);
                    return;
                }
                return;
            }
            constraintLayoutStates.mCurrentStateId = i;
            ConstraintLayoutStates.State state2 = (ConstraintLayoutStates.State) constraintLayoutStates.mStateList.get(i);
            while (true) {
                if (i3 >= state2.mVariants.size()) {
                    i3 = -1;
                    break;
                } else if (((ConstraintLayoutStates.Variant) state2.mVariants.get(i3)).match(f, f)) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 == -1) {
                constraintSet = state2.mConstraintSet;
            } else {
                constraintSet = ((ConstraintLayoutStates.Variant) state2.mVariants.get(i3)).mConstraintSet;
            }
            if (i3 != -1) {
                int i6 = ((ConstraintLayoutStates.Variant) state2.mVariants.get(i3)).mConstraintID;
            }
            if (constraintSet == null) {
                return;
            }
            constraintLayoutStates.mCurrentConstraintNumber = i3;
            constraintSet.applyTo(constraintLayout);
            return;
        }
        MotionScene motionScene = this.mScene;
        if (motionScene != null) {
            motionScene.getConstraintSet(i).applyTo(this);
        }
    }

    public final void setTransition(int i) {
        float f;
        if (this.mScene != null) {
            MotionScene.Transition transition = getTransition(i);
            this.mBeginState = transition.mConstraintSetStart;
            this.mEndState = transition.mConstraintSetEnd;
            if (!isAttachedToWindow()) {
                if (this.mStateCache == null) {
                    this.mStateCache = new StateCache();
                }
                StateCache stateCache = this.mStateCache;
                stateCache.mStartState = this.mBeginState;
                stateCache.mEndState = this.mEndState;
                return;
            }
            int i2 = this.mCurrentState;
            if (i2 == this.mBeginState) {
                f = 0.0f;
            } else {
                f = i2 == this.mEndState ? 1.0f : Float.NaN;
            }
            MotionScene motionScene = this.mScene;
            motionScene.mCurrentTransition = transition;
            TouchResponse touchResponse = transition.mTouchResponse;
            if (touchResponse != null) {
                touchResponse.setRTL(motionScene.mRtl);
            }
            this.mModel.initFrom(this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
            rebuildScene();
            if (this.mTransitionLastPosition != f) {
                if (f == 0.0f) {
                    endTrigger(true);
                    this.mScene.getConstraintSet(this.mBeginState).applyTo(this);
                } else if (f == 1.0f) {
                    endTrigger(false);
                    this.mScene.getConstraintSet(this.mEndState).applyTo(this);
                }
            }
            this.mTransitionLastPosition = Float.isNaN(f) ? 0.0f : f;
            if (Float.isNaN(f)) {
                Debug.getLocation();
                animateTo(0.0f);
            } else {
                setProgress(f);
            }
        }
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new StopLogic();
        this.mDecelerateLogic = new DecelerateInterpolator();
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new KeyCache();
        this.mInLayout = false;
        this.mOnComplete = null;
        this.mPreRotate = new HashMap();
        this.mTempRect = new Rect();
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new Model();
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList();
        init(attributeSet);
    }

    public final void setTransition(MotionScene.Transition transition) {
        MotionScene motionScene = this.mScene;
        motionScene.mCurrentTransition = transition;
        TouchResponse touchResponse = transition.mTouchResponse;
        if (touchResponse != null) {
            touchResponse.setRTL(motionScene.mRtl);
        }
        setState(TransitionState.SETUP);
        int i = this.mCurrentState;
        MotionScene.Transition transition2 = this.mScene.mCurrentTransition;
        if (i == (transition2 == null ? -1 : transition2.mConstraintSetEnd)) {
            this.mTransitionLastPosition = 1.0f;
            this.mTransitionPosition = 1.0f;
            this.mTransitionGoalPosition = 1.0f;
        } else {
            this.mTransitionLastPosition = 0.0f;
            this.mTransitionPosition = 0.0f;
            this.mTransitionGoalPosition = 0.0f;
        }
        this.mTransitionLastTime = (transition.mTransitionFlags & 1) != 0 ? -1L : System.nanoTime();
        int startId = this.mScene.getStartId();
        MotionScene motionScene2 = this.mScene;
        MotionScene.Transition transition3 = motionScene2.mCurrentTransition;
        int i2 = transition3 != null ? transition3.mConstraintSetEnd : -1;
        if (startId == this.mBeginState && i2 == this.mEndState) {
            return;
        }
        this.mBeginState = startId;
        this.mEndState = i2;
        motionScene2.setTransition(startId, i2);
        this.mModel.initFrom(this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
        Model model = this.mModel;
        int i3 = this.mBeginState;
        int i4 = this.mEndState;
        model.mStartId = i3;
        model.mEndId = i4;
        model.reEvaluateState();
        rebuildScene();
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new StopLogic();
        this.mDecelerateLogic = new DecelerateInterpolator();
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new KeyCache();
        this.mInLayout = false;
        this.mOnComplete = null;
        this.mPreRotate = new HashMap();
        this.mTempRect = new Rect();
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new Model();
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList();
        init(attributeSet);
    }
}
