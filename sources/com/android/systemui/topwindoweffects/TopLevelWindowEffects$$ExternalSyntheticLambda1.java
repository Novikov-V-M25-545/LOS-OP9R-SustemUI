package com.android.systemui.topwindoweffects;

import androidx.core.animation.PathInterpolator;
import com.android.app.animation.InterpolatorsAndroidX;
import com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticPlayer;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TopLevelWindowEffects$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ TopLevelWindowEffects f$0;
    public /* synthetic */ long f$1;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TopLevelWindowEffects topLevelWindowEffects = this.f$0;
        long j = this.f$1;
        SqueezeEffectHapticPlayer squeezeEffectHapticPlayer = (SqueezeEffectHapticPlayer) topLevelWindowEffects.hapticPlayer$delegate.getValue();
        if (squeezeEffectHapticPlayer != null) {
            squeezeEffectHapticPlayer.startZoomOutEffect((int) (j * 0.53d));
        }
        PathInterpolator pathInterpolator = InterpolatorsAndroidX.EMPHASIZED;
        TopLevelWindowEffects$$ExternalSyntheticLambda2 topLevelWindowEffects$$ExternalSyntheticLambda2 = new TopLevelWindowEffects$$ExternalSyntheticLambda2(1);
        topLevelWindowEffects$$ExternalSyntheticLambda2.f$0 = topLevelWindowEffects;
        VarHandle.storeStoreFence();
        topLevelWindowEffects.animateSqueezeProgressTo(0.0f, j, pathInterpolator, topLevelWindowEffects$$ExternalSyntheticLambda2);
        return Unit.INSTANCE;
    }
}
