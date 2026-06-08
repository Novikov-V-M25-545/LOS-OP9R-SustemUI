package com.android.systemui.classifier;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DistanceClassifier extends FalsingClassifier {
    public DistanceVectors mCachedDistance;
    public boolean mDistanceDirty;
    public float mHorizontalFlingThresholdPx;
    public float mHorizontalSwipeThresholdPx;
    public float mVelocityToDistanceMultiplier;
    public float mVerticalFlingThresholdPx;
    public float mVerticalSwipeThresholdPx;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DistanceVectors {
        public final float mDx;
        public final float mDy;
        public final float mVx;
        public final float mVy;

        public DistanceVectors(float f, float f2, float f3, float f4) {
            this.mDx = f;
            this.mDy = f2;
            this.mVx = f3;
            this.mVy = f4;
        }

        public final String toString() {
            return String.format(null, "{dx=%f, vx=%f, dy=%f, vy=%f}", Float.valueOf(this.mDx), Float.valueOf(this.mVx), Float.valueOf(this.mDy), Float.valueOf(this.mVy));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:
    
        if (java.lang.Math.abs(r2) >= r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ac, code lost:
    
        if (java.lang.Math.abs(r4) >= r13) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b2, code lost:
    
        return com.android.systemui.classifier.FalsingClassifier.Result.passed(0.5d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bb, code lost:
    
        return falsed(0.5d, getReason$1());
     */
    @Override // com.android.systemui.classifier.FalsingClassifier
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.systemui.classifier.FalsingClassifier.Result calculateFalsingResult(int r13) {
        /*
            r12 = this;
            r0 = 10
            if (r13 == r0) goto Lbc
            r0 = 18
            if (r13 == r0) goto Lbc
            r0 = 21
            if (r13 == r0) goto Lbc
            r0 = 11
            if (r13 == r0) goto Lbc
            r0 = 12
            if (r13 == r0) goto Lbc
            r0 = 13
            if (r13 == r0) goto Lbc
            r0 = 15
            if (r13 == r0) goto Lbc
            r0 = 17
            if (r13 == r0) goto Lbc
            r0 = 19
            if (r13 == r0) goto Lbc
            r0 = 20
            if (r13 != r0) goto L2a
            goto Lbc
        L2a:
            float r13 = r12.mVerticalFlingThresholdPx
            float r0 = r12.mHorizontalFlingThresholdPx
            com.android.systemui.classifier.DistanceClassifier$DistanceVectors r1 = r12.getDistances()
            float r2 = r1.mDx
            float r3 = r1.mVx
            float r4 = r12.mVelocityToDistanceMultiplier
            float r3 = r3 * r4
            float r2 = r2 + r3
            float r5 = r1.mDy
            float r6 = r1.mVy
            float r6 = r6 * r4
            float r4 = r6 + r5
            com.android.systemui.classifier.FalsingDataProvider r7 = r12.mDataProvider
            boolean r7 = r7.isHorizontal()
            r8 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            java.lang.String r10 = "Threshold: "
            java.lang.String r11 = ", "
            if (r7 == 0) goto L80
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r4 = "Horizontal swipe and fling distance: "
            r13.<init>(r4)
            float r1 = r1.mDx
            r13.append(r1)
            r13.append(r11)
            r13.append(r3)
            java.lang.String r13 = r13.toString()
            com.android.systemui.classifier.BrightLineFalsingManager.logDebug(r13)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>(r10)
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            com.android.systemui.classifier.BrightLineFalsingManager.logDebug(r13)
            float r13 = java.lang.Math.abs(r2)
            int r13 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r13 < 0) goto Lb3
            goto Lae
        L80:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Vertical swipe and fling distance: "
            r0.<init>(r1)
            r0.append(r5)
            r0.append(r11)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            com.android.systemui.classifier.BrightLineFalsingManager.logDebug(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r10)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            com.android.systemui.classifier.BrightLineFalsingManager.logDebug(r0)
            float r0 = java.lang.Math.abs(r4)
            int r13 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r13 < 0) goto Lb3
        Lae:
            com.android.systemui.classifier.FalsingClassifier$Result r12 = com.android.systemui.classifier.FalsingClassifier.Result.passed(r8)
            return r12
        Lb3:
            java.lang.String r13 = r12.getReason$1()
            com.android.systemui.classifier.FalsingClassifier$Result r12 = r12.falsed(r8, r13)
            return r12
        Lbc:
            r12 = 0
            com.android.systemui.classifier.FalsingClassifier$Result r12 = com.android.systemui.classifier.FalsingClassifier.Result.passed(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.classifier.DistanceClassifier.calculateFalsingResult(int):com.android.systemui.classifier.FalsingClassifier$Result");
    }

    public final DistanceVectors getDistances() {
        DistanceVectors distanceVectors;
        if (this.mDistanceDirty) {
            FalsingDataProvider falsingDataProvider = this.mDataProvider;
            List recentMotionEvents = falsingDataProvider.getRecentMotionEvents();
            if (recentMotionEvents.size() < 3) {
                BrightLineFalsingManager.logDebug("Only " + recentMotionEvents.size() + " motion events recorded.");
                distanceVectors = new DistanceVectors(0.0f, 0.0f, 0.0f, 0.0f);
            } else {
                VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                Iterator it = recentMotionEvents.iterator();
                while (it.hasNext()) {
                    velocityTrackerObtain.addMovement((MotionEvent) it.next());
                }
                velocityTrackerObtain.computeCurrentVelocity(1);
                float xVelocity = velocityTrackerObtain.getXVelocity();
                float yVelocity = velocityTrackerObtain.getYVelocity();
                velocityTrackerObtain.recycle();
                falsingDataProvider.recalculateData();
                float x = falsingDataProvider.mLastMotionEvent.getX();
                falsingDataProvider.recalculateData();
                float x2 = x - falsingDataProvider.mFirstRecentMotionEvent.getX();
                falsingDataProvider.recalculateData();
                float y = falsingDataProvider.mLastMotionEvent.getY();
                falsingDataProvider.recalculateData();
                distanceVectors = new DistanceVectors(x2, y - falsingDataProvider.mFirstRecentMotionEvent.getY(), xVelocity, yVelocity);
            }
            this.mCachedDistance = distanceVectors;
            this.mDistanceDirty = false;
        }
        return this.mCachedDistance;
    }

    public final String getReason$1() {
        return String.format(null, "{distanceVectors=%s, isHorizontal=%s, velocityToDistanceMultiplier=%f, horizontalFlingThreshold=%f, verticalFlingThreshold=%f, horizontalSwipeThreshold=%f, verticalSwipeThreshold=%s}", getDistances(), Boolean.valueOf(this.mDataProvider.isHorizontal()), Float.valueOf(this.mVelocityToDistanceMultiplier), Float.valueOf(this.mHorizontalFlingThresholdPx), Float.valueOf(this.mVerticalFlingThresholdPx), Float.valueOf(this.mHorizontalSwipeThresholdPx), Float.valueOf(this.mVerticalSwipeThresholdPx));
    }

    @Override // com.android.systemui.classifier.FalsingClassifier
    public final void onTouchEvent(MotionEvent motionEvent) {
        this.mDistanceDirty = true;
    }
}
