package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureState;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.GestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EasterEggGestureRecognizer implements GestureRecognizer {
    public int circleCount;
    public float cumulativeAngle;
    public Function1 gestureStateChangedCallback;
    public Point last;
    public Float lastAngle;
    public List points;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Point {
        public final float x;
        public final float y;

        public Point(float f, float f2) {
            this.x = f;
            this.y = f2;
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        if (motionEvent.getClassification() == 3) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.cumulativeAngle = 0.0f;
                this.lastAngle = null;
                this.circleCount = 0;
                this.points.clear();
                this.last = new Point(motionEvent.getX(), motionEvent.getY());
                this.points.add(new Point(motionEvent.getX(), motionEvent.getY()));
                return;
            }
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return;
                    }
                    this.cumulativeAngle = 0.0f;
                    this.lastAngle = null;
                    this.circleCount = 0;
                    this.points.clear();
                    return;
                }
                Point point = new Point(motionEvent.getX(), motionEvent.getY());
                this.points.add(point);
                Point point2 = this.last;
                if (Math.sqrt(Math.pow(point2.y - r1, 2.0d) + Math.pow(point2.x - r3, 2.0d)) > 10.0d) {
                    Point point3 = this.last;
                    float fAtan2 = (float) Math.atan2(r1 - point3.y, r3 - point3.x);
                    Float f = this.lastAngle;
                    if (f == null) {
                        this.lastAngle = Float.valueOf(fAtan2);
                        return;
                    }
                    float fFloatValue = fAtan2 - f.floatValue();
                    float f2 = this.cumulativeAngle;
                    double d = fFloatValue;
                    if (d > 3.141592653589793d) {
                        fFloatValue -= 6.2831855f;
                    } else if (d < -3.141592653589793d) {
                        fFloatValue += 6.2831855f;
                    }
                    this.cumulativeAngle = f2 + fFloatValue;
                    this.lastAngle = Float.valueOf(fAtan2);
                    this.last = point;
                    if (this.cumulativeAngle >= 6.283185307179586d) {
                        this.cumulativeAngle = 0.0f;
                        this.circleCount++;
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.circleCount >= 3) {
                List<Point> list = this.points;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Float.valueOf(((Point) it.next()).x));
                }
                float fAverageOfFloat = (float) CollectionsKt.averageOfFloat(arrayList);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Float.valueOf(((Point) it2.next()).y));
                }
                float fAverageOfFloat2 = (float) CollectionsKt.averageOfFloat(arrayList2);
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (Point point4 : list) {
                    arrayList3.add(Double.valueOf(Math.sqrt(Math.pow(point4.y - fAverageOfFloat2, 2.0d) + Math.pow(point4.x - fAverageOfFloat, 2.0d))));
                }
                int size = arrayList3.size();
                double dDoubleValue = 0.0d;
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    dDoubleValue += ((Number) obj2).doubleValue();
                    i++;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                        throw null;
                    }
                }
                float f3 = (float) (i == 0 ? Double.NaN : dDoubleValue / ((double) i));
                Iterator it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Point point5 = (Point) it3.next();
                        if (Math.abs(Math.sqrt(Math.pow(point5.y - fAverageOfFloat2, 2.0d) + Math.pow(point5.x - fAverageOfFloat, 2.0d)) - ((double) f3)) > 0.7f * f3) {
                            break;
                        }
                    } else {
                        this.gestureStateChangedCallback.invoke(GestureState.Finished.INSTANCE);
                        break;
                    }
                }
            }
            this.cumulativeAngle = 0.0f;
            this.lastAngle = null;
            this.circleCount = 0;
            this.points.clear();
        }
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer
    public final void addGestureStateCallback(GestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0 gestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0) {
        this.gestureStateChangedCallback = gestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0;
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer
    public final void clearGestureStateCallback() {
        this.gestureStateChangedCallback = new BackGestureRecognizer$$ExternalSyntheticLambda0();
    }
}
