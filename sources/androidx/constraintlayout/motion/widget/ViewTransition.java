package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R$styleable;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTransition {
    public final ConstraintSet.Constraint mConstraintDelta;
    public final Context mContext;
    public int mId;
    public final KeyFrames mKeyFrames;
    public int mTargetId;
    public String mTargetString;
    public int mViewTransitionMode;
    public int mOnStateTransition = -1;
    public boolean mDisabled = false;
    public int mPathMotionArc = 0;
    public int mDuration = -1;
    public int mUpDuration = -1;
    public int mDefaultInterpolator = 0;
    public String mDefaultInterpolatorString = null;
    public int mDefaultInterpolatorID = -1;
    public int mSetsTag = -1;
    public int mClearsTag = -1;
    public int mIfTagSet = -1;
    public int mIfTagNotSet = -1;
    public int mSharedValueTarget = -1;
    public int mSharedValueID = -1;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.ViewTransition$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Interpolator {
        public /* synthetic */ Easing val$easing;

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            return (float) this.val$easing.get(f);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Animate {
        public KeyCache mCache;
        public int mClearsTag;
        public float mDpositionDt;
        public boolean mHoldAt100;
        public Interpolator mInterpolator;
        public long mLastRender;
        public MotionController mMC;
        public float mPosition;
        public boolean mReverse;
        public int mSetsTag;
        public Rect mTempRec;
        public int mUpDuration;
        public ViewTransitionController mVtController;

        public final void mutate() {
            int i = this.mClearsTag;
            int i2 = this.mSetsTag;
            ViewTransitionController viewTransitionController = this.mVtController;
            MotionController motionController = this.mMC;
            if (this.mReverse) {
                long jNanoTime = System.nanoTime();
                long j = jNanoTime - this.mLastRender;
                this.mLastRender = jNanoTime;
                float f = this.mPosition - (((float) (j * 1.0E-6d)) * this.mDpositionDt);
                this.mPosition = f;
                if (f < 0.0f) {
                    this.mPosition = 0.0f;
                }
                Interpolator interpolator = this.mInterpolator;
                boolean zInterpolate = motionController.interpolate(interpolator == null ? this.mPosition : interpolator.getInterpolation(this.mPosition), jNanoTime, motionController.mView, this.mCache);
                if (this.mPosition <= 0.0f) {
                    if (i2 != -1) {
                        motionController.mView.setTag(i2, Long.valueOf(System.nanoTime()));
                    }
                    if (i != -1) {
                        motionController.mView.setTag(i, null);
                    }
                    viewTransitionController.mRemoveList.add(this);
                }
                if (this.mPosition > 0.0f || zInterpolate) {
                    viewTransitionController.mMotionLayout.invalidate();
                    return;
                }
                return;
            }
            long jNanoTime2 = System.nanoTime();
            long j2 = jNanoTime2 - this.mLastRender;
            this.mLastRender = jNanoTime2;
            float f2 = (((float) (j2 * 1.0E-6d)) * this.mDpositionDt) + this.mPosition;
            this.mPosition = f2;
            if (f2 >= 1.0f) {
                this.mPosition = 1.0f;
            }
            Interpolator interpolator2 = this.mInterpolator;
            boolean zInterpolate2 = motionController.interpolate(interpolator2 == null ? this.mPosition : interpolator2.getInterpolation(this.mPosition), jNanoTime2, motionController.mView, this.mCache);
            if (this.mPosition >= 1.0f) {
                if (i2 != -1) {
                    motionController.mView.setTag(i2, Long.valueOf(System.nanoTime()));
                }
                if (i != -1) {
                    motionController.mView.setTag(i, null);
                }
                if (!this.mHoldAt100) {
                    viewTransitionController.mRemoveList.add(this);
                }
            }
            if (this.mPosition < 1.0f || zInterpolate2) {
                viewTransitionController.mMotionLayout.invalidate();
            }
        }

        public final void reverse() {
            this.mReverse = true;
            int i = this.mUpDuration;
            if (i != -1) {
                this.mDpositionDt = i == 0 ? Float.MAX_VALUE : 1.0f / i;
            }
            this.mVtController.mMotionLayout.invalidate();
            this.mLastRender = System.nanoTime();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097 A[Catch: IOException -> 0x0043, XmlPullParserException -> 0x0046, TryCatch #2 {IOException -> 0x0043, XmlPullParserException -> 0x0046, blocks: (B:3:0x0028, B:37:0x00ca, B:11:0x0037, B:18:0x0049, B:19:0x0051, B:36:0x0097, B:21:0x0055, B:26:0x0066, B:24:0x005e, B:27:0x006e, B:29:0x0074, B:30:0x0078, B:32:0x0080, B:33:0x0088, B:35:0x0090), top: B:42:0x0028 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ViewTransition(android.content.Context r6, org.xmlpull.v1.XmlPullParser r7) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public final void applyTransition(ViewTransitionController viewTransitionController, MotionLayout motionLayout, int i, ConstraintSet constraintSet, View... viewArr) {
        int[] iArr;
        Interpolator anticipateInterpolator;
        if (this.mDisabled) {
            return;
        }
        int i2 = this.mViewTransitionMode;
        KeyFrames keyFrames = this.mKeyFrames;
        int i3 = 0;
        if (i2 == 2) {
            View view = viewArr[0];
            MotionController motionController = new MotionController(view);
            MotionPaths motionPaths = motionController.mStartMotionPath;
            motionPaths.mTime = 0.0f;
            motionPaths.mPosition = 0.0f;
            motionController.mNoMovement = true;
            motionPaths.setBounds(view.getX(), view.getY(), view.getWidth(), view.getHeight());
            motionController.mEndMotionPath.setBounds(view.getX(), view.getY(), view.getWidth(), view.getHeight());
            MotionConstrainedPoint motionConstrainedPoint = motionController.mStartPoint;
            motionConstrainedPoint.getClass();
            view.getX();
            view.getY();
            view.getWidth();
            view.getHeight();
            motionConstrainedPoint.mVisibility = view.getVisibility();
            motionConstrainedPoint.mAlpha = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
            motionConstrainedPoint.mElevation = view.getElevation();
            motionConstrainedPoint.mRotation = view.getRotation();
            motionConstrainedPoint.mRotationX = view.getRotationX();
            motionConstrainedPoint.rotationY = view.getRotationY();
            motionConstrainedPoint.mScaleX = view.getScaleX();
            motionConstrainedPoint.mScaleY = view.getScaleY();
            motionConstrainedPoint.mPivotX = view.getPivotX();
            motionConstrainedPoint.mPivotY = view.getPivotY();
            motionConstrainedPoint.mTranslationX = view.getTranslationX();
            motionConstrainedPoint.mTranslationY = view.getTranslationY();
            motionConstrainedPoint.mTranslationZ = view.getTranslationZ();
            MotionConstrainedPoint motionConstrainedPoint2 = motionController.mEndPoint;
            motionConstrainedPoint2.getClass();
            view.getX();
            view.getY();
            view.getWidth();
            view.getHeight();
            motionConstrainedPoint2.mVisibility = view.getVisibility();
            motionConstrainedPoint2.mAlpha = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
            motionConstrainedPoint2.mElevation = view.getElevation();
            motionConstrainedPoint2.mRotation = view.getRotation();
            motionConstrainedPoint2.mRotationX = view.getRotationX();
            motionConstrainedPoint2.rotationY = view.getRotationY();
            motionConstrainedPoint2.mScaleX = view.getScaleX();
            motionConstrainedPoint2.mScaleY = view.getScaleY();
            motionConstrainedPoint2.mPivotX = view.getPivotX();
            motionConstrainedPoint2.mPivotY = view.getPivotY();
            motionConstrainedPoint2.mTranslationX = view.getTranslationX();
            motionConstrainedPoint2.mTranslationY = view.getTranslationY();
            motionConstrainedPoint2.mTranslationZ = view.getTranslationZ();
            ArrayList arrayList = (ArrayList) keyFrames.mFramesMap.get(-1);
            if (arrayList != null) {
                motionController.mKeyList.addAll(arrayList);
            }
            motionController.setup(motionLayout.getWidth(), motionLayout.getHeight(), System.nanoTime());
            int i4 = this.mDuration;
            int i5 = this.mUpDuration;
            int i6 = this.mOnStateTransition;
            Context context = motionLayout.getContext();
            int i7 = this.mDefaultInterpolator;
            if (i7 == -2) {
                anticipateInterpolator = AnimationUtils.loadInterpolator(context, this.mDefaultInterpolatorID);
            } else if (i7 != -1) {
                anticipateInterpolator = i7 != 0 ? i7 != 1 ? i7 != 2 ? i7 != 4 ? i7 != 5 ? i7 != 6 ? null : new AnticipateInterpolator() : new OvershootInterpolator() : new BounceInterpolator() : new DecelerateInterpolator() : new AccelerateInterpolator() : new AccelerateDecelerateInterpolator();
            } else {
                Easing interpolator = Easing.getInterpolator(this.mDefaultInterpolatorString);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.val$easing = interpolator;
                VarHandle.storeStoreFence();
                anticipateInterpolator = anonymousClass1;
            }
            int i8 = this.mSetsTag;
            int i9 = this.mClearsTag;
            Animate animate = new Animate();
            animate.mCache = new KeyCache();
            animate.mReverse = false;
            animate.mTempRec = new Rect();
            animate.mHoldAt100 = false;
            animate.mVtController = viewTransitionController;
            animate.mMC = motionController;
            animate.mUpDuration = i5;
            animate.mLastRender = System.nanoTime();
            if (viewTransitionController.mAnimations == null) {
                viewTransitionController.mAnimations = new ArrayList();
            }
            viewTransitionController.mAnimations.add(animate);
            animate.mInterpolator = anticipateInterpolator;
            animate.mSetsTag = i8;
            animate.mClearsTag = i9;
            if (i6 == 3) {
                animate.mHoldAt100 = true;
            }
            animate.mDpositionDt = i4 == 0 ? Float.MAX_VALUE : 1.0f / i4;
            animate.mutate();
            VarHandle.storeStoreFence();
            return;
        }
        ConstraintSet.Constraint constraint = this.mConstraintDelta;
        if (i2 == 1) {
            MotionScene motionScene = motionLayout.mScene;
            if (motionScene == null) {
                iArr = null;
            } else {
                int size = motionScene.mConstraintSetMap.size();
                iArr = new int[size];
                for (int i10 = 0; i10 < size; i10++) {
                    iArr[i10] = motionScene.mConstraintSetMap.keyAt(i10);
                }
            }
            int i11 = 0;
            while (i11 < iArr.length) {
                int i12 = iArr[i11];
                if (i12 != i) {
                    ConstraintSet constraintSet2 = motionLayout.getConstraintSet(i12);
                    int length = viewArr.length;
                    for (int i13 = i3; i13 < length; i13++) {
                        ConstraintSet.Constraint constraint2 = constraintSet2.getConstraint(viewArr[i13].getId());
                        if (constraint != null) {
                            constraint.applyDelta(constraint2);
                            constraint2.mCustomConstraints.putAll(constraint.mCustomConstraints);
                        }
                    }
                }
                i11++;
                i3 = 0;
            }
        }
        ConstraintSet constraintSet3 = new ConstraintSet();
        constraintSet3.clone(constraintSet);
        for (View view2 : viewArr) {
            ConstraintSet.Constraint constraint3 = constraintSet3.getConstraint(view2.getId());
            if (constraint != null) {
                constraint.applyDelta(constraint3);
                constraint3.mCustomConstraints.putAll(constraint.mCustomConstraints);
            }
        }
        motionLayout.updateState(i, constraintSet3);
        motionLayout.updateState(R.id.view_transition, constraintSet);
        motionLayout.setState(R.id.view_transition);
        MotionScene motionScene2 = motionLayout.mScene;
        MotionScene.Transition transition = new MotionScene.Transition();
        transition.mId = -1;
        transition.mIsAbstract = false;
        transition.mConstraintSetEnd = -1;
        transition.mConstraintSetStart = -1;
        transition.mDefaultInterpolator = 0;
        transition.mDefaultInterpolatorString = null;
        transition.mDefaultInterpolatorID = -1;
        transition.mDuration = 400;
        transition.mStagger = 0.0f;
        transition.mKeyFramesList = new ArrayList();
        transition.mTouchResponse = null;
        transition.mOnClicks = new ArrayList();
        transition.mAutoTransition = 0;
        transition.mDisable = false;
        transition.mPathMotionArc = -1;
        transition.mLayoutDuringTransition = 0;
        transition.mTransitionFlags = 0;
        transition.mId = -1;
        transition.mMotionScene = motionScene2;
        transition.mConstraintSetStart = R.id.view_transition;
        transition.mConstraintSetEnd = i;
        transition.mDuration = motionScene2.mDefaultDuration;
        transition.mLayoutDuringTransition = motionScene2.mLayoutDuringTransition;
        VarHandle.storeStoreFence();
        for (View view3 : viewArr) {
            int i14 = this.mDuration;
            if (i14 != -1) {
                transition.mDuration = Math.max(i14, 8);
            }
            transition.mPathMotionArc = this.mPathMotionArc;
            int i15 = this.mDefaultInterpolator;
            String str = this.mDefaultInterpolatorString;
            int i16 = this.mDefaultInterpolatorID;
            transition.mDefaultInterpolator = i15;
            transition.mDefaultInterpolatorString = str;
            transition.mDefaultInterpolatorID = i16;
            int id = view3.getId();
            if (keyFrames != null) {
                ArrayList arrayList2 = (ArrayList) keyFrames.mFramesMap.get(-1);
                KeyFrames keyFrames2 = new KeyFrames();
                keyFrames2.mFramesMap = new HashMap();
                int size2 = arrayList2.size();
                int i17 = 0;
                while (i17 < size2) {
                    Object obj = arrayList2.get(i17);
                    i17++;
                    Key keyClone = ((Key) obj).clone();
                    keyClone.mTargetId = id;
                    keyFrames2.addKey(keyClone);
                }
                transition.mKeyFramesList.add(keyFrames2);
            }
        }
        motionLayout.setTransition(transition);
        ViewTransition$$ExternalSyntheticLambda0 viewTransition$$ExternalSyntheticLambda0 = new ViewTransition$$ExternalSyntheticLambda0();
        viewTransition$$ExternalSyntheticLambda0.f$0 = this;
        viewTransition$$ExternalSyntheticLambda0.f$1 = viewArr;
        VarHandle.storeStoreFence();
        motionLayout.animateTo(1.0f);
        motionLayout.mOnComplete = viewTransition$$ExternalSyntheticLambda0;
    }

    public final boolean checkTags(View view) {
        int i = this.mIfTagSet;
        boolean z = i == -1 || view.getTag(i) != null;
        int i2 = this.mIfTagNotSet;
        return z && (i2 == -1 || view.getTag(i2) == null);
    }

    public final boolean matchesView(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.mTargetId == -1 && this.mTargetString == null) || !checkTags(view)) {
            return false;
        }
        if (view.getId() == this.mTargetId) {
            return true;
        }
        return this.mTargetString != null && (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (str = ((ConstraintLayout.LayoutParams) view.getLayoutParams()).constraintTag) != null && str.matches(this.mTargetString);
    }

    public final void parseViewTransitionTags(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.ViewTransition);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.mId = typedArrayObtainStyledAttributes.getResourceId(index, this.mId);
            } else if (index == 8) {
                if (MotionLayout.IS_IN_EDIT_MODE) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.mTargetId);
                    this.mTargetId = resourceId;
                    if (resourceId == -1) {
                        this.mTargetString = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.mTargetString = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.mTargetId = typedArrayObtainStyledAttributes.getResourceId(index, this.mTargetId);
                }
            } else if (index == 9) {
                this.mOnStateTransition = typedArrayObtainStyledAttributes.getInt(index, this.mOnStateTransition);
            } else if (index == 12) {
                this.mDisabled = typedArrayObtainStyledAttributes.getBoolean(index, this.mDisabled);
            } else if (index == 10) {
                this.mPathMotionArc = typedArrayObtainStyledAttributes.getInt(index, this.mPathMotionArc);
            } else if (index == 4) {
                this.mDuration = typedArrayObtainStyledAttributes.getInt(index, this.mDuration);
            } else if (index == 13) {
                this.mUpDuration = typedArrayObtainStyledAttributes.getInt(index, this.mUpDuration);
            } else if (index == 14) {
                this.mViewTransitionMode = typedArrayObtainStyledAttributes.getInt(index, this.mViewTransitionMode);
            } else if (index == 7) {
                int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i2 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.mDefaultInterpolatorID = resourceId2;
                    if (resourceId2 != -1) {
                        this.mDefaultInterpolator = -2;
                    }
                } else if (i2 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.mDefaultInterpolatorString = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.mDefaultInterpolator = -1;
                    } else {
                        this.mDefaultInterpolatorID = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.mDefaultInterpolator = -2;
                    }
                } else {
                    this.mDefaultInterpolator = typedArrayObtainStyledAttributes.getInteger(index, this.mDefaultInterpolator);
                }
            } else if (index == 11) {
                this.mSetsTag = typedArrayObtainStyledAttributes.getResourceId(index, this.mSetsTag);
            } else if (index == 3) {
                this.mClearsTag = typedArrayObtainStyledAttributes.getResourceId(index, this.mClearsTag);
            } else if (index == 6) {
                this.mIfTagSet = typedArrayObtainStyledAttributes.getResourceId(index, this.mIfTagSet);
            } else if (index == 5) {
                this.mIfTagNotSet = typedArrayObtainStyledAttributes.getResourceId(index, this.mIfTagNotSet);
            } else if (index == 2) {
                this.mSharedValueID = typedArrayObtainStyledAttributes.getResourceId(index, this.mSharedValueID);
            } else if (index == 1) {
                this.mSharedValueTarget = typedArrayObtainStyledAttributes.getInteger(index, this.mSharedValueTarget);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final String toString() {
        return "ViewTransition(" + Debug.getName(this.mId, this.mContext) + ")";
    }
}
