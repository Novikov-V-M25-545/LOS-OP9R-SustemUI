package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.internal.BuildScopeImpl$coalescingEvents$1$1;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MobileConnectionRepositoryKairosImpl$callbackEvents$1$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ MobileInputLogger $logger;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MobileConnectionRepositoryKairosImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryKairosImpl$callbackEvents$1$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1 $callback;
        int label;
        final /* synthetic */ MobileConnectionRepositoryKairosImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl, MobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1 mobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1, Continuation continuation) {
            super(2, continuation);
            this.this$0 = mobileConnectionRepositoryKairosImpl;
            this.$callback = mobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl = this.this$0;
            mobileConnectionRepositoryKairosImpl.telephonyManager.registerTelephonyCallback(ExecutorsKt.asExecutor(mobileConnectionRepositoryKairosImpl.bgDispatcher), this.$callback);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileConnectionRepositoryKairosImpl$callbackEvents$1$2(MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl, MobileInputLogger mobileInputLogger, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mobileConnectionRepositoryKairosImpl;
        this.$logger = mobileInputLogger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MobileConnectionRepositoryKairosImpl$callbackEvents$1$2 mobileConnectionRepositoryKairosImpl$callbackEvents$1$2 = new MobileConnectionRepositoryKairosImpl$callbackEvents$1$2(this.this$0, this.$logger, continuation);
        mobileConnectionRepositoryKairosImpl$callbackEvents$1$2.L$0 = obj;
        return mobileConnectionRepositoryKairosImpl$callbackEvents$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((MobileConnectionRepositoryKairosImpl$callbackEvents$1$2) create((BuildScopeImpl$coalescingEvents$1$1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1 mobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1;
        BuildScopeImpl$coalescingEvents$1$1 buildScopeImpl$coalescingEvents$1$1 = (BuildScopeImpl$coalescingEvents$1$1) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1 mobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$12 = new MobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1(this.$logger, this.this$0, buildScopeImpl$coalescingEvents$1$1);
            MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl = this.this$0;
            CoroutineDispatcher coroutineDispatcher = mobileConnectionRepositoryKairosImpl.bgDispatcher;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(mobileConnectionRepositoryKairosImpl, mobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$12, null);
            this.L$0 = null;
            this.L$1 = mobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$12;
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1 = mobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$12;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            mobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1 = (MobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl2 = this.this$0;
        MobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0(1);
        mobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryKairosImpl2;
        mobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0.f$1 = mobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1;
        VarHandle.storeStoreFence();
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        BuildScopeKt.awaitClose(mobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0, this);
        return coroutineSingletons;
    }
}
