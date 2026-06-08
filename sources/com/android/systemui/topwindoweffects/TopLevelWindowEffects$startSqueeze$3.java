package com.android.systemui.topwindoweffects;

import com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticPlayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class TopLevelWindowEffects$startSqueeze$3 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ TopLevelWindowEffects this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopLevelWindowEffects$startSqueeze$3(TopLevelWindowEffects topLevelWindowEffects, Continuation continuation) {
        super(2, continuation);
        this.this$0 = topLevelWindowEffects;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TopLevelWindowEffects$startSqueeze$3 topLevelWindowEffects$startSqueeze$3 = new TopLevelWindowEffects$startSqueeze$3(this.this$0, continuation);
        topLevelWindowEffects$startSqueeze$3.Z$0 = ((Boolean) obj).booleanValue();
        return topLevelWindowEffects$startSqueeze$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        TopLevelWindowEffects$startSqueeze$3 topLevelWindowEffects$startSqueeze$3 = (TopLevelWindowEffects$startSqueeze$3) create(bool, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        topLevelWindowEffects$startSqueeze$3.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            TopLevelWindowEffects topLevelWindowEffects = this.this$0;
            topLevelWindowEffects.isAnimationInterruptible = false;
            SqueezeEffectHapticPlayer squeezeEffectHapticPlayer = (SqueezeEffectHapticPlayer) topLevelWindowEffects.hapticPlayer$delegate.getValue();
            if (squeezeEffectHapticPlayer != null) {
                squeezeEffectHapticPlayer.vibratorHelper.cancel();
                squeezeEffectHapticPlayer.vibrate(squeezeEffectHapticPlayer.lppIndicationEffect);
            }
        }
        return Unit.INSTANCE;
    }
}
