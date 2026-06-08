package com.android.systemui.qs.tiles.impl.wifi.domain.interactor;

import android.content.Intent;
import com.android.systemui.animation.Expandable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class WifiTileUserActionInteractor$handleLongClick$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Expandable $expandable;
    int label;
    final /* synthetic */ WifiTileUserActionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiTileUserActionInteractor$handleLongClick$2(WifiTileUserActionInteractor wifiTileUserActionInteractor, Expandable expandable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = wifiTileUserActionInteractor;
        this.$expandable = expandable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WifiTileUserActionInteractor$handleLongClick$2(this.this$0, this.$expandable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        WifiTileUserActionInteractor$handleLongClick$2 wifiTileUserActionInteractor$handleLongClick$2 = (WifiTileUserActionInteractor$handleLongClick$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        wifiTileUserActionInteractor$handleLongClick$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.qsTileIntentUserActionHandler.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.WIFI_SETTINGS"), 0, null != null ? this.$expandable.activityTransitionController(32, null, null, true) : null);
        return Unit.INSTANCE;
    }
}
