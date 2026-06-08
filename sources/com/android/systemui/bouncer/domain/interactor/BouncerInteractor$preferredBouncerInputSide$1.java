package com.android.systemui.bouncer.domain.interactor;

import com.android.systemui.authentication.shared.model.BouncerInputSide;
import com.android.systemui.bouncer.data.repository.BouncerRepository;
import com.android.systemui.flags.Flags;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BouncerInteractor$preferredBouncerInputSide$1 extends SuspendLambda implements Function3 {
    int label;
    final /* synthetic */ BouncerInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BouncerInteractor$preferredBouncerInputSide$1(BouncerInteractor bouncerInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = bouncerInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new BouncerInteractor$preferredBouncerInputSide$1(this.this$0, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int i = this.this$0.repository.globalSettings.getInt(-1, "one_handed_keyguard_side");
        BouncerInputSide bouncerInputSide = i != 0 ? i != 1 ? null : BouncerInputSide.RIGHT : BouncerInputSide.LEFT;
        if (bouncerInputSide != null) {
            return bouncerInputSide;
        }
        BouncerRepository bouncerRepository = this.this$0.repository;
        if (bouncerRepository.applicationContext.getResources().getBoolean(R.bool.config_enableBouncerUserSwitcher) && bouncerRepository.flags.isEnabled(Flags.FULL_SCREEN_USER_SWITCHER)) {
            return BouncerInputSide.RIGHT;
        }
        if (this.this$0.repository.applicationContext.getResources().getBoolean(R.bool.can_use_one_handed_bouncer)) {
            return BouncerInputSide.LEFT;
        }
        return null;
    }
}
