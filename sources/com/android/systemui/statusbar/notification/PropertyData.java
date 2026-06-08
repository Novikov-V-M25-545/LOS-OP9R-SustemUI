package com.android.systemui.statusbar.notification;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PropertyData {
    public SpringAnimation animator;
    public PhysicsPropertyAnimatorKt$startAnimation$startRunnable$1 delayRunnable;
    public PhysicsPropertyAnimatorKt$startAnimation$2 doubleOvershootAvoidingListener;
    public PhysicsPropertyAnimatorKt$$ExternalSyntheticLambda0 endedBeforeStartingCleanupHandler;
    public float finalValue;
    public float offset;
    public float startOffset;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PropertyData)) {
            return false;
        }
        PropertyData propertyData = (PropertyData) obj;
        return Float.compare(this.finalValue, propertyData.finalValue) == 0 && Float.compare(this.offset, propertyData.offset) == 0 && Intrinsics.areEqual(this.animator, propertyData.animator) && Intrinsics.areEqual(this.delayRunnable, propertyData.delayRunnable) && Intrinsics.areEqual(this.endedBeforeStartingCleanupHandler, propertyData.endedBeforeStartingCleanupHandler) && Float.compare(this.startOffset, propertyData.startOffset) == 0 && Intrinsics.areEqual(this.doubleOvershootAvoidingListener, propertyData.doubleOvershootAvoidingListener);
    }

    public final int hashCode() {
        int iM = FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.finalValue) * 31, this.offset, 31);
        SpringAnimation springAnimation = this.animator;
        int iHashCode = (iM + (springAnimation == null ? 0 : springAnimation.hashCode())) * 31;
        PhysicsPropertyAnimatorKt$startAnimation$startRunnable$1 physicsPropertyAnimatorKt$startAnimation$startRunnable$1 = this.delayRunnable;
        int iHashCode2 = (iHashCode + (physicsPropertyAnimatorKt$startAnimation$startRunnable$1 == null ? 0 : physicsPropertyAnimatorKt$startAnimation$startRunnable$1.hashCode())) * 31;
        PhysicsPropertyAnimatorKt$$ExternalSyntheticLambda0 physicsPropertyAnimatorKt$$ExternalSyntheticLambda0 = this.endedBeforeStartingCleanupHandler;
        int iM2 = FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m((iHashCode2 + (physicsPropertyAnimatorKt$$ExternalSyntheticLambda0 == null ? 0 : physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.hashCode())) * 31, this.startOffset, 31);
        PhysicsPropertyAnimatorKt$startAnimation$2 physicsPropertyAnimatorKt$startAnimation$2 = this.doubleOvershootAvoidingListener;
        return iM2 + (physicsPropertyAnimatorKt$startAnimation$2 != null ? physicsPropertyAnimatorKt$startAnimation$2.hashCode() : 0);
    }

    public final String toString() {
        float f = this.finalValue;
        float f2 = this.offset;
        SpringAnimation springAnimation = this.animator;
        PhysicsPropertyAnimatorKt$startAnimation$startRunnable$1 physicsPropertyAnimatorKt$startAnimation$startRunnable$1 = this.delayRunnable;
        PhysicsPropertyAnimatorKt$$ExternalSyntheticLambda0 physicsPropertyAnimatorKt$$ExternalSyntheticLambda0 = this.endedBeforeStartingCleanupHandler;
        float f3 = this.startOffset;
        PhysicsPropertyAnimatorKt$startAnimation$2 physicsPropertyAnimatorKt$startAnimation$2 = this.doubleOvershootAvoidingListener;
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("PropertyData(finalValue=", f, ", offset=", f2, ", animator=");
        sbM.append(springAnimation);
        sbM.append(", delayRunnable=");
        sbM.append(physicsPropertyAnimatorKt$startAnimation$startRunnable$1);
        sbM.append(", endedBeforeStartingCleanupHandler=");
        sbM.append(physicsPropertyAnimatorKt$$ExternalSyntheticLambda0);
        sbM.append(", startOffset=");
        sbM.append(f3);
        sbM.append(", doubleOvershootAvoidingListener=");
        sbM.append(physicsPropertyAnimatorKt$startAnimation$2);
        sbM.append(")");
        return sbM.toString();
    }
}
