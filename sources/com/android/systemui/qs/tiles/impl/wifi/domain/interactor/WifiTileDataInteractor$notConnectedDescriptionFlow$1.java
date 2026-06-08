package com.android.systemui.qs.tiles.impl.wifi.domain.interactor;

import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class WifiTileDataInteractor$notConnectedDescriptionFlow$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ WifiTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiTileDataInteractor$notConnectedDescriptionFlow$1(WifiTileDataInteractor wifiTileDataInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = wifiTileDataInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        WifiTileDataInteractor$notConnectedDescriptionFlow$1 wifiTileDataInteractor$notConnectedDescriptionFlow$1 = new WifiTileDataInteractor$notConnectedDescriptionFlow$1(this.this$0, (Continuation) obj3);
        wifiTileDataInteractor$notConnectedDescriptionFlow$1.Z$0 = zBooleanValue;
        wifiTileDataInteractor$notConnectedDescriptionFlow$1.Z$1 = zBooleanValue2;
        return wifiTileDataInteractor$notConnectedDescriptionFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return z2 ? this.this$0.context.getString(R.string.status_bar_airplane) : z ? this.this$0.context.getString(R.string.quick_settings_networks_available) : this.this$0.context.getString(R.string.quick_settings_networks_unavailable);
    }
}
