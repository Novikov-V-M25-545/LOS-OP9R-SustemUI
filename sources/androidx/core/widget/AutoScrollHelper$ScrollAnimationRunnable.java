package androidx.core.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.DropDownListView;
import androidx.core.view.ViewCompat;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AutoScrollHelper$ScrollAnimationRunnable implements Runnable {
    public /* synthetic */ ListViewAutoScrollHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ListViewAutoScrollHelper listViewAutoScrollHelper = this.this$0;
        if (listViewAutoScrollHelper.mAnimating) {
            if (listViewAutoScrollHelper.mNeedsReset) {
                listViewAutoScrollHelper.mNeedsReset = false;
                AutoScrollHelper$ClampedScroller autoScrollHelper$ClampedScroller = listViewAutoScrollHelper.mScroller;
                autoScrollHelper$ClampedScroller.getClass();
                long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                autoScrollHelper$ClampedScroller.mStartTime = jCurrentAnimationTimeMillis;
                autoScrollHelper$ClampedScroller.mStopTime = -1L;
                autoScrollHelper$ClampedScroller.mDeltaTime = jCurrentAnimationTimeMillis;
                autoScrollHelper$ClampedScroller.mStopValue = 0.5f;
            }
            AutoScrollHelper$ClampedScroller autoScrollHelper$ClampedScroller2 = this.this$0.mScroller;
            if ((autoScrollHelper$ClampedScroller2.mStopTime > 0 && AnimationUtils.currentAnimationTimeMillis() > autoScrollHelper$ClampedScroller2.mStopTime + ((long) autoScrollHelper$ClampedScroller2.mEffectiveRampDown)) || !this.this$0.shouldAnimate()) {
                this.this$0.mAnimating = false;
                return;
            }
            ListViewAutoScrollHelper listViewAutoScrollHelper2 = this.this$0;
            if (listViewAutoScrollHelper2.mNeedsCancel) {
                listViewAutoScrollHelper2.mNeedsCancel = false;
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                listViewAutoScrollHelper2.mTarget$1.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
            if (autoScrollHelper$ClampedScroller2.mDeltaTime == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
            float valueAt = autoScrollHelper$ClampedScroller2.getValueAt(jCurrentAnimationTimeMillis2);
            long j = jCurrentAnimationTimeMillis2 - autoScrollHelper$ClampedScroller2.mDeltaTime;
            autoScrollHelper$ClampedScroller2.mDeltaTime = jCurrentAnimationTimeMillis2;
            this.this$0.mTarget.scrollListBy((int) (j * ((valueAt * 4.0f) + ((-4.0f) * valueAt * valueAt)) * autoScrollHelper$ClampedScroller2.mTargetVelocityY));
            DropDownListView dropDownListView = this.this$0.mTarget$1;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            dropDownListView.postOnAnimation(this);
        }
    }
}
