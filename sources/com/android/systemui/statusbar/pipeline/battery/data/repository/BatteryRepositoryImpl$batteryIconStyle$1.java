package com.android.systemui.statusbar.pipeline.battery.data.repository;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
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
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class BatteryRepositoryImpl$batteryIconStyle$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryRepositoryImpl$batteryIconStyle$1(Context context, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BatteryRepositoryImpl$batteryIconStyle$1 batteryRepositoryImpl$batteryIconStyle$1 = new BatteryRepositoryImpl$batteryIconStyle$1(this.$context, continuation);
        batteryRepositoryImpl$batteryIconStyle$1.L$0 = obj;
        return batteryRepositoryImpl$batteryIconStyle$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BatteryRepositoryImpl$batteryIconStyle$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ContentResolver contentResolver = this.$context.getContentResolver();
            Uri uriFor = Settings.NameValueTable.getUriFor(LineageSettings.System.CONTENT_URI, "status_bar_battery_style");
            final Handler handler = new Handler(Looper.getMainLooper());
            ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepositoryImpl$batteryIconStyle$1$observer$1
                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(Integer.valueOf(LineageSettings.System.getIntForUser(contentResolver, "status_bar_battery_style", 0, -2)));
                }
            };
            contentResolver.registerContentObserver(uriFor, false, contentObserver, -1);
            ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
            producerCoroutine.mo2676trySendJP2dKIU(new Integer(LineageSettings.System.getIntForUser(contentResolver, "status_bar_battery_style", 0, -2)));
            BatteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0 batteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0 = new BatteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0(i2);
            batteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0.f$0 = contentResolver;
            batteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0.f$1 = contentObserver;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerCoroutine, batteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
