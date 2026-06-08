package com.android.systemui.communal.domain.interactor;

import android.content.pm.UserInfo;
import com.android.systemui.settings.UserTrackerImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CommunalSettingsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1(CommunalSettingsInteractor communalSettingsInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalSettingsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1 communalSettingsInteractor$workProfileUserInfoCallbackFlow$1 = new CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1(this.this$0, continuation);
        communalSettingsInteractor$workProfileUserInfoCallbackFlow$1.L$0 = obj;
        return communalSettingsInteractor$workProfileUserInfoCallbackFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1 communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1 = new CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1();
            communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            CommunalSettingsInteractor communalSettingsInteractor = this.this$0;
            ((UserTrackerImpl) communalSettingsInteractor.userTracker).addCallback(communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1, communalSettingsInteractor.bgExecutor);
            Iterator it = ((UserTrackerImpl) this.this$0.userTracker).getUserProfiles().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((UserInfo) next).isManagedProfile()) {
                    break;
                }
            }
            ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(next);
            CommunalSettingsInteractor communalSettingsInteractor2 = this.this$0;
            CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0 communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0 = new CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0();
            communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0.f$0 = communalSettingsInteractor2;
            communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0.f$1 = communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, communalSettingsInteractor$workProfileUserInfoCallbackFlow$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
