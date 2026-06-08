package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PathKeyframe extends Keyframe {
    public Path path;
    public Keyframe pointKeyFrame;

    public final void createPath() {
        Object obj;
        Object obj2 = this.startValue;
        Object obj3 = this.endValue;
        boolean z = (obj3 == null || obj2 == null || !((PointF) obj2).equals(((PointF) obj3).x, ((PointF) obj3).y)) ? false : true;
        if (obj2 == null || (obj = this.endValue) == null || z) {
            return;
        }
        PointF pointF = (PointF) obj2;
        PointF pointF2 = (PointF) obj;
        Keyframe keyframe = this.pointKeyFrame;
        PointF pointF3 = keyframe.pathCp1;
        PointF pointF4 = keyframe.pathCp2;
        Utils.AnonymousClass1 anonymousClass1 = Utils.threadLocalPathMeasure;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f = pointF3.x + pointF.x;
            float f2 = pointF.y + pointF3.y;
            float f3 = pointF2.x;
            float f4 = f3 + pointF4.x;
            float f5 = pointF2.y;
            path.cubicTo(f, f2, f4, f5 + pointF4.y, f3, f5);
        }
        this.path = path;
    }
}
