package androidx.dynamicanimation.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlingAnimation extends DynamicAnimation {
    public final DragForce mFlingForce;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DragForce {
        public float mFriction;
        public DynamicAnimation.MassState mMassState;
        public float mVelocityThreshold;
    }

    public FlingAnimation(Object obj, FloatPropertyCompat floatPropertyCompat) {
        super(obj, floatPropertyCompat);
        DragForce dragForce = new DragForce();
        dragForce.mFriction = -4.2f;
        dragForce.mMassState = new DynamicAnimation.MassState();
        VarHandle.storeStoreFence();
        this.mFlingForce = dragForce;
        dragForce.mVelocityThreshold = this.mMinVisibleChange * 0.75f * 62.5f;
    }

    public final void setFriction(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Friction must be positive");
        }
        this.mFlingForce.mFriction = f * (-4.2f);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public final void setValueThreshold(float f) {
        this.mFlingForce.mVelocityThreshold = f * 62.5f;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public final boolean updateValueAndVelocity(long j) {
        float f = this.mValue;
        float f2 = this.mVelocity;
        DragForce dragForce = this.mFlingForce;
        DynamicAnimation.MassState massState = dragForce.mMassState;
        float fExp = (float) (Math.exp((j / 1000.0f) * dragForce.mFriction) * ((double) f2));
        massState.mVelocity = fExp;
        massState.mValue = ((fExp - f2) / dragForce.mFriction) + f;
        if (Math.abs(fExp) < dragForce.mVelocityThreshold) {
            massState.mVelocity = 0.0f;
        }
        float f3 = massState.mValue;
        this.mValue = f3;
        float f4 = massState.mVelocity;
        this.mVelocity = f4;
        float f5 = this.mMinValue;
        if (f3 < f5) {
            this.mValue = f5;
            return true;
        }
        float f6 = this.mMaxValue;
        if (f3 <= f6) {
            return f3 >= f6 || f3 <= f5 || Math.abs(f4) < dragForce.mVelocityThreshold;
        }
        this.mValue = f6;
        return true;
    }
}
