package com.android.systemui.statusbar.notification;

import android.util.Property;
import android.view.View;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhysicsPropertyAnimatorKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ AnimationProperties f$0;
    public /* synthetic */ PhysicsProperty f$1;
    public /* synthetic */ PropertyData f$2;
    public /* synthetic */ DynamicAnimation.OnAnimationEndListener f$3;
    public /* synthetic */ Property f$4;
    public /* synthetic */ View f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnimationProperties animationProperties = this.f$0;
        PhysicsProperty physicsProperty = this.f$1;
        PropertyData propertyData = this.f$2;
        DynamicAnimation.OnAnimationEndListener onAnimationEndListener = this.f$3;
        Property property = this.f$4;
        View view = this.f$5;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DynamicAnimation.OnAnimationEndListener animationEndListener = animationProperties != null ? animationProperties.getAnimationEndListener(physicsProperty.property) : null;
        if (animationEndListener != null) {
            animationEndListener.onAnimationEnd(propertyData.animator, zBooleanValue, 0.0f, 0.0f);
        }
        if (onAnimationEndListener != null) {
            onAnimationEndListener.onAnimationEnd(propertyData.animator, zBooleanValue, 0.0f, 0.0f);
        }
        propertyData.animator = null;
        propertyData.doubleOvershootAvoidingListener = null;
        propertyData.offset = 0.0f;
        property.set(view, Float.valueOf(propertyData.finalValue));
        propertyData.endedBeforeStartingCleanupHandler = null;
        return Unit.INSTANCE;
    }
}
