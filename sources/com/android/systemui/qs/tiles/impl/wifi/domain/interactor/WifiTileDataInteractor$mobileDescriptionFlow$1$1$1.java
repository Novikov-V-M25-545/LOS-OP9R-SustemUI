package com.android.systemui.qs.tiles.impl.wifi.domain.interactor;

import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class WifiTileDataInteractor$mobileDescriptionFlow$1$1$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        WifiTileDataInteractor$mobileDescriptionFlow$1$1$1 wifiTileDataInteractor$mobileDescriptionFlow$1$1$1 = new WifiTileDataInteractor$mobileDescriptionFlow$1$1$1(4, (Continuation) obj4);
        wifiTileDataInteractor$mobileDescriptionFlow$1$1$1.L$0 = (NetworkNameModel) obj;
        wifiTileDataInteractor$mobileDescriptionFlow$1$1$1.L$1 = (SignalIconModel) obj2;
        wifiTileDataInteractor$mobileDescriptionFlow$1$1$1.L$2 = (CharSequence) obj3;
        return wifiTileDataInteractor$mobileDescriptionFlow$1$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NetworkNameModel networkNameModel = (NetworkNameModel) this.L$0;
        SignalIconModel signalIconModel = (SignalIconModel) this.L$1;
        CharSequence charSequence = (CharSequence) this.L$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return new Triple(networkNameModel, signalIconModel, charSequence);
    }
}
