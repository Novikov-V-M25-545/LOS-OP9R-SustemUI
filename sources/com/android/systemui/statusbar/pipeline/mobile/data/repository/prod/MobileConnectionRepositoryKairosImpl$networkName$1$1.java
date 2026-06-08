package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.internal.BuildScopeImpl$coalescingEvents$1$1;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModelKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MobileConnectionRepositoryKairosImpl$networkName$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NetworkNameModel $defaultNetworkName;
    final /* synthetic */ MobileInputLogger $logger;
    final /* synthetic */ String $networkNameSeparator;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MobileConnectionRepositoryKairosImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileConnectionRepositoryKairosImpl$networkName$1$1(MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl, MobileInputLogger mobileInputLogger, String str, NetworkNameModel networkNameModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mobileConnectionRepositoryKairosImpl;
        this.$logger = mobileInputLogger;
        this.$networkNameSeparator = str;
        this.$defaultNetworkName = networkNameModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MobileConnectionRepositoryKairosImpl$networkName$1$1 mobileConnectionRepositoryKairosImpl$networkName$1$1 = new MobileConnectionRepositoryKairosImpl$networkName$1$1(this.this$0, this.$logger, this.$networkNameSeparator, this.$defaultNetworkName, continuation);
        mobileConnectionRepositoryKairosImpl$networkName$1$1.L$0 = obj;
        return mobileConnectionRepositoryKairosImpl$networkName$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((MobileConnectionRepositoryKairosImpl$networkName$1$1) create((BuildScopeImpl$coalescingEvents$1$1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final BuildScopeImpl$coalescingEvents$1$1 buildScopeImpl$coalescingEvents$1$1 = (BuildScopeImpl$coalescingEvents$1$1) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
        }
        ResultKt.throwOnFailure(obj);
        final MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl = this.this$0;
        final MobileInputLogger mobileInputLogger = this.$logger;
        final String str = this.$networkNameSeparator;
        final NetworkNameModel networkNameModel = this.$defaultNetworkName;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryKairosImpl$networkName$1$1$receiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if (intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1) == mobileConnectionRepositoryKairosImpl.subId) {
                    mobileInputLogger.logServiceProvidersUpdatedBroadcast(intent);
                    BuildScopeImpl$coalescingEvents$1$1 buildScopeImpl$coalescingEvents$1$12 = buildScopeImpl$coalescingEvents$1$1;
                    Object networkNameModel2 = NetworkNameModelKt.toNetworkNameModel(intent, str);
                    if (networkNameModel2 == null) {
                        networkNameModel2 = networkNameModel;
                    }
                    buildScopeImpl$coalescingEvents$1$12.emit(networkNameModel2);
                }
            }
        };
        this.this$0.context.registerReceiver(broadcastReceiver, new IntentFilter("android.telephony.action.SERVICE_PROVIDERS_UPDATED"));
        MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl2 = this.this$0;
        MobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0(0);
        mobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryKairosImpl2;
        mobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0.f$1 = broadcastReceiver;
        VarHandle.storeStoreFence();
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        BuildScopeKt.awaitClose(mobileConnectionRepositoryKairosImpl$networkName$1$1$$ExternalSyntheticLambda0, this);
        return coroutineSingletons;
    }
}
