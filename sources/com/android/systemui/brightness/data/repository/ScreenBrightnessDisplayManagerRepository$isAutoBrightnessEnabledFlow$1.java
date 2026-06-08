package com.android.systemui.brightness.data.repository;

import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import com.android.systemui.util.settings.SystemSettingsImpl;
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
/* JADX INFO: loaded from: classes.dex */
final class ScreenBrightnessDisplayManagerRepository$isAutoBrightnessEnabledFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ScreenBrightnessDisplayManagerRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenBrightnessDisplayManagerRepository$isAutoBrightnessEnabledFlow$1(ScreenBrightnessDisplayManagerRepository screenBrightnessDisplayManagerRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenBrightnessDisplayManagerRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenBrightnessDisplayManagerRepository$isAutoBrightnessEnabledFlow$1 screenBrightnessDisplayManagerRepository$isAutoBrightnessEnabledFlow$1 = new ScreenBrightnessDisplayManagerRepository$isAutoBrightnessEnabledFlow$1(this.this$0, continuation);
        screenBrightnessDisplayManagerRepository$isAutoBrightnessEnabledFlow$1.L$0 = obj;
        return screenBrightnessDisplayManagerRepository$isAutoBrightnessEnabledFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenBrightnessDisplayManagerRepository$isAutoBrightnessEnabledFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Uri uriFor = Settings.System.getUriFor("screen_brightness_mode");
            final ScreenBrightnessDisplayManagerRepository screenBrightnessDisplayManagerRepository = this.this$0;
            ContentObserver contentObserver = new ContentObserver() { // from class: com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$isAutoBrightnessEnabledFlow$1$observer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null);
                }

                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(Boolean.valueOf(screenBrightnessDisplayManagerRepository.isAutoBrightnessEnabled()));
                }
            };
            SystemSettingsImpl systemSettingsImpl = this.this$0.systemSettings;
            uriFor.getClass();
            systemSettingsImpl.registerContentObserverAsync(uriFor, false, contentObserver);
            ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
            producerCoroutine.mo2676trySendJP2dKIU(Boolean.valueOf(this.this$0.isAutoBrightnessEnabled()));
            ScreenBrightnessDisplayManagerRepository screenBrightnessDisplayManagerRepository2 = this.this$0;
            ScreenBrightnessDisplayManagerRepository$brightnessInfo$1$$ExternalSyntheticLambda0 screenBrightnessDisplayManagerRepository$brightnessInfo$1$$ExternalSyntheticLambda0 = new ScreenBrightnessDisplayManagerRepository$brightnessInfo$1$$ExternalSyntheticLambda0(i2);
            screenBrightnessDisplayManagerRepository$brightnessInfo$1$$ExternalSyntheticLambda0.f$0 = screenBrightnessDisplayManagerRepository2;
            screenBrightnessDisplayManagerRepository$brightnessInfo$1$$ExternalSyntheticLambda0.f$1 = contentObserver;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerCoroutine, screenBrightnessDisplayManagerRepository$brightnessInfo$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
