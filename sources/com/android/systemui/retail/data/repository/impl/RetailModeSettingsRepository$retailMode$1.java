package com.android.systemui.retail.data.repository.impl;

import android.database.ContentObserver;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import java.lang.invoke.VarHandle;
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
/* JADX INFO: loaded from: classes2.dex */
final class RetailModeSettingsRepository$retailMode$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ GlobalSettings $globalSettings;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetailModeSettingsRepository$retailMode$1(GlobalSettings globalSettings, Continuation continuation) {
        super(2, continuation);
        this.$globalSettings = globalSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RetailModeSettingsRepository$retailMode$1 retailModeSettingsRepository$retailMode$1 = new RetailModeSettingsRepository$retailMode$1(this.$globalSettings, continuation);
        retailModeSettingsRepository$retailMode$1.L$0 = obj;
        return retailModeSettingsRepository$retailMode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RetailModeSettingsRepository$retailMode$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.database.ContentObserver, com.android.systemui.retail.data.repository.impl.RetailModeSettingsRepository$retailMode$1$observer$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ?? r6 = new ContentObserver() { // from class: com.android.systemui.retail.data.repository.impl.RetailModeSettingsRepository$retailMode$1$observer$1
                {
                    super(null);
                }

                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(Unit.INSTANCE);
                }
            };
            GlobalSettingsImpl globalSettingsImpl = (GlobalSettingsImpl) this.$globalSettings;
            globalSettingsImpl.registerContentObserverSync(globalSettingsImpl.getUriFor("device_demo_mode"), r6);
            GlobalSettings globalSettings = this.$globalSettings;
            RetailModeSettingsRepository$retailMode$1$$ExternalSyntheticLambda0 retailModeSettingsRepository$retailMode$1$$ExternalSyntheticLambda0 = new RetailModeSettingsRepository$retailMode$1$$ExternalSyntheticLambda0();
            retailModeSettingsRepository$retailMode$1$$ExternalSyntheticLambda0.f$0 = globalSettings;
            retailModeSettingsRepository$retailMode$1$$ExternalSyntheticLambda0.f$1 = r6;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, retailModeSettingsRepository$retailMode$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
