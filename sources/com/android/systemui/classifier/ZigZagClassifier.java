package com.android.systemui.classifier;

import android.graphics.Point;
import android.view.MotionEvent;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapperImpl$$ExternalSyntheticOutline0;
import com.android.systemui.classifier.FalsingClassifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ZigZagClassifier extends FalsingClassifier {
    public float mLastDevianceX;
    public float mLastDevianceY;
    public float mLastMaxXDeviance;
    public float mLastMaxYDeviance;
    public float mMaxXPrimaryDeviance;
    public float mMaxXSecondaryDeviance;
    public float mMaxYPrimaryDeviance;
    public float mMaxYSecondaryDeviance;

    public static List rotateMotionEvents(List list, double d) {
        ArrayList arrayList = new ArrayList();
        double dCos = Math.cos(d);
        double dSin = Math.sin(d);
        MotionEvent motionEvent = (MotionEvent) list.get(0);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MotionEvent motionEvent2 = (MotionEvent) it.next();
            double x2 = motionEvent2.getX() - x;
            double y2 = motionEvent2.getY() - y;
            double d2 = dCos;
            arrayList.add(new Point((int) ((dSin * y2) + (dCos * x2) + ((double) x)), (int) ((y2 * d2) + ((-dSin) * x2) + ((double) y))));
            motionEvent = motionEvent;
            dCos = d2;
        }
        MotionEvent motionEvent3 = motionEvent;
        MotionEvent motionEvent4 = (MotionEvent) BaseKeyframeAnimation$KeyframesWrapperImpl$$ExternalSyntheticOutline0.m(1, list);
        Point point = (Point) arrayList.get(0);
        Point point2 = (Point) CascadingMenuPopup$$ExternalSyntheticOutline0.m(arrayList, 1);
        BrightLineFalsingManager.logDebug("Before: (" + motionEvent3.getX() + "," + motionEvent3.getY() + "), (" + motionEvent4.getX() + "," + motionEvent4.getY() + ")");
        BrightLineFalsingManager.logDebug("After: (" + point.x + "," + point.y + "), (" + point2.x + "," + point2.y + ")");
        return arrayList;
    }

    @Override // com.android.systemui.classifier.FalsingClassifier
    public final FalsingClassifier.Result calculateFalsingResult(int i) {
        List<Point> listRotateMotionEvents;
        float f;
        float f2;
        if (i == 10 || i == 18 || i == 21 || i == 11) {
            return FalsingClassifier.Result.passed(0.0d);
        }
        FalsingDataProvider falsingDataProvider = this.mDataProvider;
        List recentMotionEvents = falsingDataProvider.getRecentMotionEvents();
        float f3 = falsingDataProvider.mYdpi;
        float f4 = falsingDataProvider.mXdpi;
        if (recentMotionEvents.size() < 3) {
            return FalsingClassifier.Result.passed(0.0d);
        }
        if (falsingDataProvider.isHorizontal()) {
            double atan2LastPoint = getAtan2LastPoint();
            BrightLineFalsingManager.logDebug("Rotating to horizontal by: " + atan2LastPoint);
            listRotateMotionEvents = rotateMotionEvents(falsingDataProvider.getRecentMotionEvents(), atan2LastPoint);
        } else {
            double atan2LastPoint2 = 1.5707963267948966d - ((double) getAtan2LastPoint());
            BrightLineFalsingManager.logDebug("Rotating to vertical by: " + atan2LastPoint2);
            listRotateMotionEvents = rotateMotionEvents(falsingDataProvider.getRecentMotionEvents(), -atan2LastPoint2);
        }
        boolean z = true;
        float fAbs = Math.abs(((Point) listRotateMotionEvents.get(0)).x - ((Point) BaseKeyframeAnimation$KeyframesWrapperImpl$$ExternalSyntheticOutline0.m(1, listRotateMotionEvents)).x);
        float fAbs2 = Math.abs(((Point) listRotateMotionEvents.get(0)).y - ((Point) BaseKeyframeAnimation$KeyframesWrapperImpl$$ExternalSyntheticOutline0.m(1, listRotateMotionEvents)).y);
        BrightLineFalsingManager.logDebug("Actual: (" + fAbs + "," + fAbs2 + ")");
        float fAbs3 = 0.0f;
        float fAbs4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (Point point : listRotateMotionEvents) {
            if (z) {
                f5 = point.x;
                f6 = point.y;
                z = false;
            } else {
                fAbs3 += Math.abs(point.x - f5);
                fAbs4 += Math.abs(point.y - f6);
                f5 = point.x;
                f6 = point.y;
                boolean z2 = BrightLineFalsingManager.DEBUG;
            }
        }
        float f7 = fAbs3 - fAbs;
        float f8 = fAbs4 - fAbs2;
        float f9 = fAbs / f4;
        float f10 = fAbs2 / f3;
        float fSqrt = (float) Math.sqrt((f10 * f10) + (f9 * f9));
        if (fAbs > fAbs2) {
            f = this.mMaxXPrimaryDeviance * fSqrt * f4;
            f2 = this.mMaxYSecondaryDeviance;
        } else {
            f = this.mMaxXSecondaryDeviance * fSqrt * f4;
            f2 = this.mMaxYPrimaryDeviance;
        }
        float f11 = f2 * fSqrt * f3;
        this.mLastDevianceX = f7;
        this.mLastDevianceY = f8;
        this.mLastMaxXDeviance = f;
        this.mLastMaxYDeviance = f11;
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("Straightness Deviance: (", f7, ",", f8, ") vs (");
        sbM.append(f);
        sbM.append(",");
        sbM.append(f11);
        sbM.append(")");
        BrightLineFalsingManager.logDebug(sbM.toString());
        return (f7 > f || f8 > f11) ? falsed(0.5d, String.format(null, "{devianceX=%f, maxDevianceX=%s, devianceY=%s, maxDevianceY=%s}", Float.valueOf(this.mLastDevianceX), Float.valueOf(this.mLastMaxXDeviance), Float.valueOf(this.mLastDevianceY), Float.valueOf(this.mLastMaxYDeviance))) : FalsingClassifier.Result.passed(0.5d);
    }

    public final float getAtan2LastPoint() {
        FalsingDataProvider falsingDataProvider = this.mDataProvider;
        falsingDataProvider.recalculateData();
        MotionEvent motionEvent = falsingDataProvider.mFirstRecentMotionEvent;
        falsingDataProvider.recalculateData();
        MotionEvent motionEvent2 = falsingDataProvider.mLastMotionEvent;
        float x = motionEvent.getX();
        return (float) Math.atan2(motionEvent2.getY() - motionEvent.getY(), motionEvent2.getX() - x);
    }
}
