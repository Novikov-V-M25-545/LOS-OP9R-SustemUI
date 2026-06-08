package com.android.systemui;

import android.content.Context;
import android.util.FloatProperty;
import android.util.Log;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.Keyframe;
import androidx.core.animation.ObjectAnimator;
import androidx.core.animation.PropertyValuesHolder;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.android.wm.shell.animation.FlingAnimationUtils$AnimatorProperties$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandHelper implements Gefingerpoken {
    public static final AnonymousClass1 VIEW_SCALER_HEIGHT_PROPERTY = new AnonymousClass1("ViewScalerHeight");
    public NotificationStackScrollLayout.AnonymousClass6 mCallback;
    public Context mContext;
    public float mCurrentHeight;
    public boolean mEnabled;
    public NotificationStackScrollLayout mEventSource;
    public boolean mExpanding;
    public int mExpansionStyle;
    public FlingAnimationUtils mFlingAnimationUtils;
    public int mGravity;
    public boolean mHasPopped;
    public float mInitialTouchFocusY;
    public float mInitialTouchSpan;
    public float mInitialTouchX;
    public float mInitialTouchY;
    public float mLastFocusY;
    public float mLastMotionY;
    public float mLastSpanY;
    public float mNaturalHeight;
    public float mOldHeight;
    public boolean mOnlyMovements;
    public float mPullGestureMinXSpan;
    public ExpandableView mResizedView;
    public ScaleGestureDetector mSGD;
    public ObjectAnimator mScaleAnimation;
    public AnonymousClass2 mScaleGestureListener;
    public ViewScaler mScaler;
    public NotificationStackScrollLayout.AnonymousClass6 mScrollAdapter;
    public float mSlopMultiplier;
    public int mSmallSize;
    public int mTouchSlop;
    public VelocityTracker mVelocityTracker;
    public boolean mWatchingForPull;

    /* JADX INFO: renamed from: com.android.systemui.ExpandHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends FloatProperty {
        @Override // android.util.Property
        public final Float get(Object obj) {
            return Float.valueOf(((ViewScaler) obj).mView.mActualHeight);
        }

        @Override // android.util.FloatProperty
        public final void setValue(Object obj, float f) {
            ViewScaler viewScaler = (ViewScaler) obj;
            viewScaler.mView.setFinalActualHeight((int) f);
            viewScaler.this$0.mCurrentHeight = f;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.ExpandHelper$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends AnimatorListenerAdapter {
        public boolean mCancelled;
        public /* synthetic */ ExpandHelper this$0;
        public /* synthetic */ boolean val$expand;
        public /* synthetic */ View val$scaledView;
        public /* synthetic */ boolean val$wasClosed;

        @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
        public final void onAnimationCancel() {
            this.mCancelled = true;
        }

        @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
        public final void onAnimationEnd$1(Animator animator) {
            ExpandHelper expandHelper = this.this$0;
            NotificationStackScrollLayout.AnonymousClass6 anonymousClass6 = expandHelper.mCallback;
            if (this.mCancelled) {
                View view = this.val$scaledView;
                anonymousClass6.getClass();
                if (view instanceof ExpandableNotificationRow) {
                    ((ExpandableNotificationRow) view).mGroupExpansionChanging = false;
                }
            } else {
                anonymousClass6.setUserExpandedChild(this.val$scaledView, this.val$expand);
                if (!expandHelper.mExpanding) {
                    expandHelper.mScaler.mView = null;
                }
            }
            anonymousClass6.setUserLockedChild(this.val$scaledView, false);
            expandHelper.mScaleAnimation.removeListener(this);
            if (this.val$wasClosed) {
                InteractionJankMonitor.getInstance().end(3);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewScaler {
        public ExpandableNotificationRow mView;
        public /* synthetic */ ExpandHelper this$0;
    }

    public final ExpandableView findView$1(float f, float f2) {
        NotificationStackScrollLayout.AnonymousClass6 anonymousClass6 = this.mCallback;
        NotificationStackScrollLayout notificationStackScrollLayout = this.mEventSource;
        if (notificationStackScrollLayout == null) {
            NotificationStackScrollLayout notificationStackScrollLayout2 = anonymousClass6.this$0;
            int i = NotificationStackScrollLayout.$r8$clinit;
            return notificationStackScrollLayout2.getChildAtPosition(f, f2, true, true);
        }
        notificationStackScrollLayout.getLocationOnScreen(new int[2]);
        return anonymousClass6.this$0.getChildAtRawPosition(f + r2[0], f2 + r2[1]);
    }

    public void finishExpanding(boolean z, float f) {
        finishExpanding(f, z, true);
    }

    public ObjectAnimator getScaleAnimation() {
        return this.mScaleAnimation;
    }

    public final boolean isInside(View view, float f, float f2) {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mEventSource;
        if (notificationStackScrollLayout != null) {
            notificationStackScrollLayout.getLocationOnScreen(new int[2]);
            f += r3[0];
            f2 += r3[1];
        }
        view.getLocationOnScreen(new int[2]);
        float f3 = f - r4[0];
        float f4 = f2 - r4[1];
        if (f3 > 0.0f && f4 > 0.0f) {
            if ((f3 < ((float) view.getWidth())) & (f4 < ((float) view.getHeight()))) {
                return true;
            }
        }
        return false;
    }

    public final void maybeRecycleVelocityTracker(MotionEvent motionEvent) {
        if (this.mVelocityTracker != null) {
            if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1) {
                this.mVelocityTracker.recycle();
                this.mVelocityTracker = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d9  */
    @Override // com.android.systemui.Gefingerpoken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.ExpandHelper.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0127  */
    @Override // com.android.systemui.Gefingerpoken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.ExpandHelper.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean startExpanding(ExpandableView expandableView, int i) {
        ViewScaler viewScaler = this.mScaler;
        NotificationStackScrollLayout.AnonymousClass6 anonymousClass6 = this.mCallback;
        if (!(expandableView instanceof ExpandableNotificationRow)) {
            return false;
        }
        this.mExpansionStyle = i;
        if (this.mExpanding && expandableView == this.mResizedView) {
            return true;
        }
        this.mExpanding = true;
        anonymousClass6.expansionStateChanged(true);
        anonymousClass6.setUserLockedChild(expandableView, true);
        viewScaler.mView = (ExpandableNotificationRow) expandableView;
        float f = expandableView.mActualHeight;
        this.mOldHeight = f;
        this.mCurrentHeight = f;
        if (anonymousClass6.canChildBeExpanded(expandableView)) {
            NotificationStackScrollLayout.AnonymousClass6 anonymousClass62 = viewScaler.this$0.mCallback;
            ExpandableNotificationRow expandableNotificationRow = viewScaler.mView;
            anonymousClass62.getClass();
            this.mNaturalHeight = expandableNotificationRow.getMaxContentHeight();
            this.mSmallSize = expandableView.getCollapsedHeight();
        } else {
            this.mNaturalHeight = this.mOldHeight;
        }
        InteractionJankMonitor.getInstance().begin(expandableView, 3);
        return true;
    }

    public final void trackVelocity(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                return;
            }
            if (this.mVelocityTracker == null) {
                this.mVelocityTracker = VelocityTracker.obtain();
            }
            this.mVelocityTracker.addMovement(motionEvent);
            return;
        }
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        this.mVelocityTracker.addMovement(motionEvent);
    }

    public void updateExpansion() {
        float currentSpan = (this.mSGD.getCurrentSpan() - this.mInitialTouchSpan) * 1.0f;
        float focusY = (this.mSGD.getFocusY() - this.mInitialTouchFocusY) * 1.0f * (this.mGravity == 80 ? -1.0f : 1.0f);
        float fAbs = Math.abs(currentSpan) + Math.abs(focusY) + 1.0f;
        float fAbs2 = ((Math.abs(currentSpan) * currentSpan) / fAbs) + ((Math.abs(focusY) * focusY) / fAbs) + this.mOldHeight;
        float f = this.mSmallSize;
        if (fAbs2 < f) {
            fAbs2 = f;
        }
        float f2 = this.mNaturalHeight;
        if (fAbs2 > f2) {
            fAbs2 = f2;
        }
        ViewScaler viewScaler = this.mScaler;
        viewScaler.mView.setFinalActualHeight((int) fAbs2);
        viewScaler.this$0.mCurrentHeight = fAbs2;
        this.mLastFocusY = this.mSGD.getFocusY();
        this.mLastSpanY = this.mSGD.getCurrentSpan();
    }

    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void finishExpanding(float f, boolean z, boolean z2) {
        boolean z3;
        ?? r4;
        float f2;
        NotificationStackScrollLayout.AnonymousClass6 anonymousClass6 = this.mCallback;
        ViewScaler viewScaler = this.mScaler;
        ObjectAnimator objectAnimator = this.mScaleAnimation;
        if (this.mExpanding) {
            ExpandableNotificationRow expandableNotificationRow = viewScaler.mView;
            ExpandHelper expandHelper = viewScaler.this$0;
            float f3 = expandableNotificationRow.mActualHeight;
            float f4 = this.mOldHeight;
            float f5 = this.mSmallSize;
            int i = 0;
            boolean z4 = f4 == f5;
            float f6 = 0.0f;
            if (z) {
                z3 = !z4;
            } else {
                z3 = (!z4 ? !(f3 >= f4 || f > 0.0f) : !(f3 > f4 && f >= 0.0f)) | (this.mNaturalHeight == f5);
            }
            if (objectAnimator.mRunning) {
                objectAnimator.cancel();
            }
            anonymousClass6.expansionStateChanged(false);
            NotificationStackScrollLayout.AnonymousClass6 anonymousClass62 = expandHelper.mCallback;
            ExpandableNotificationRow expandableNotificationRow2 = viewScaler.mView;
            anonymousClass62.getClass();
            int maxContentHeight = expandableNotificationRow2.getMaxContentHeight();
            if (!z3) {
                maxContentHeight = this.mSmallSize;
            }
            float f7 = maxContentHeight;
            if (f7 != f3 && this.mEnabled && z2) {
                objectAnimator.setFloatValues(f7);
                objectAnimator.initAnimation$1();
                WeakReference weakReference = objectAnimator.mTarget;
                Object obj = weakReference == null ? null : weakReference.get();
                if (obj != null) {
                    int length = objectAnimator.mValues.length;
                    int i2 = 0;
                    while (i2 < length) {
                        PropertyValuesHolder propertyValuesHolder = objectAnimator.mValues[i2];
                        List list = propertyValuesHolder.mKeyframes.mKeyframes;
                        if (list.isEmpty()) {
                            f2 = f6;
                        } else {
                            Keyframe keyframe = (Keyframe) list.get(i);
                            Property property = propertyValuesHolder.mProperty;
                            if (property != null) {
                                keyframe.setValue(property.get(obj));
                                f2 = f6;
                            } else {
                                try {
                                    if (propertyValuesHolder.mGetter == null) {
                                        f2 = f6;
                                        try {
                                            Method method = propertyValuesHolder.setupSetterOrGetter(obj.getClass(), PropertyValuesHolder.sGetterPropertyMap, "get", null);
                                            propertyValuesHolder.mGetter = method;
                                            if (method == null) {
                                            }
                                        } catch (IllegalAccessException e) {
                                            e = e;
                                            Log.e("PropertyValuesHolder", e.toString());
                                        } catch (InvocationTargetException e2) {
                                            e = e2;
                                            Log.e("PropertyValuesHolder", e.toString());
                                        }
                                    } else {
                                        f2 = f6;
                                    }
                                    keyframe.setValue(propertyValuesHolder.mGetter.invoke(obj, null));
                                } catch (IllegalAccessException e3) {
                                    e = e3;
                                    f2 = f6;
                                } catch (InvocationTargetException e4) {
                                    e = e4;
                                    f2 = f6;
                                }
                            }
                        }
                        i2++;
                        f6 = f2;
                        i = 0;
                    }
                }
                float f8 = f6;
                ExpandableView expandableView = this.mResizedView;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = this;
                anonymousClass3.val$scaledView = expandableView;
                anonymousClass3.val$expand = z3;
                anonymousClass3.val$wasClosed = z4;
                VarHandle.storeStoreFence();
                objectAnimator.addListener(anonymousClass3);
                float f9 = z3 == ((f > f8 ? 1 : (f == f8 ? 0 : -1)) >= 0) ? f : f8;
                FlingAnimationUtils flingAnimationUtils = this.mFlingAnimationUtils;
                flingAnimationUtils.getClass();
                FlingAnimationUtils.AnimatorProperties properties = flingAnimationUtils.getProperties(f3, f7, f9, Math.abs(f7 - f3));
                objectAnimator.setDuration(properties.mDuration);
                Interpolator interpolator = properties.mInterpolator;
                Objects.requireNonNull(interpolator);
                FlingAnimationUtils$AnimatorProperties$$ExternalSyntheticLambda0 flingAnimationUtils$AnimatorProperties$$ExternalSyntheticLambda0 = new FlingAnimationUtils$AnimatorProperties$$ExternalSyntheticLambda0();
                flingAnimationUtils$AnimatorProperties$$ExternalSyntheticLambda0.f$0 = interpolator;
                VarHandle.storeStoreFence();
                objectAnimator.mInterpolator = flingAnimationUtils$AnimatorProperties$$ExternalSyntheticLambda0;
                objectAnimator.start();
                r4 = 0;
            } else {
                if (f7 != f3) {
                    viewScaler.mView.setFinalActualHeight((int) f7);
                    expandHelper.mCurrentHeight = f7;
                }
                anonymousClass6.setUserExpandedChild(this.mResizedView, z3);
                r4 = 0;
                r4 = 0;
                anonymousClass6.setUserLockedChild(this.mResizedView, false);
                viewScaler.mView = null;
                if (z4) {
                    InteractionJankMonitor.getInstance().end(3);
                }
            }
            this.mExpanding = r4;
            this.mExpansionStyle = r4;
        }
    }
}
