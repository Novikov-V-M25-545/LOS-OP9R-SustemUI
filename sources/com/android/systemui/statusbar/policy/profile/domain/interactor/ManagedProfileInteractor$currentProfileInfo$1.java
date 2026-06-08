package com.android.systemui.statusbar.policy.profile.domain.interactor;

import com.android.systemui.statusbar.policy.profile.shared.model.ProfileInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ManagedProfileInteractor$currentProfileInfo$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ManagedProfileInteractor$currentProfileInfo$1 managedProfileInteractor$currentProfileInfo$1 = new ManagedProfileInteractor$currentProfileInfo$1(3, (Continuation) obj3);
        managedProfileInteractor$currentProfileInfo$1.L$0 = (ProfileInfo) obj;
        managedProfileInteractor$currentProfileInfo$1.Z$0 = zBooleanValue;
        return managedProfileInteractor$currentProfileInfo$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProfileInfo profileInfo = (ProfileInfo) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            return profileInfo;
        }
        return null;
    }
}
