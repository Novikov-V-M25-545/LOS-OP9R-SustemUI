package com.android.systemui.qs.tiles.impl.wifi.domain.interactor;

import android.content.Context;
import android.text.Html;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.wm.shell.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class WifiTileDataInteractor$mobileDescriptionFlow$1$1$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WifiTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiTileDataInteractor$mobileDescriptionFlow$1$1$2(WifiTileDataInteractor wifiTileDataInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = wifiTileDataInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WifiTileDataInteractor$mobileDescriptionFlow$1$1$2 wifiTileDataInteractor$mobileDescriptionFlow$1$1$2 = new WifiTileDataInteractor$mobileDescriptionFlow$1$1$2(this.this$0, continuation);
        wifiTileDataInteractor$mobileDescriptionFlow$1$1$2.L$0 = obj;
        return wifiTileDataInteractor$mobileDescriptionFlow$1$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WifiTileDataInteractor$mobileDescriptionFlow$1$1$2) create((Triple) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        Triple triple = (Triple) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        NetworkNameModel networkNameModel = (NetworkNameModel) triple.component1();
        SignalIconModel signalIconModel = (SignalIconModel) triple.component2();
        CharSequence charSequence = (CharSequence) triple.component3();
        if (signalIconModel instanceof SignalIconModel.Cellular) {
            WifiTileDataInteractor wifiTileDataInteractor = this.this$0;
            String name = networkNameModel.getName();
            wifiTileDataInteractor.getClass();
            return charSequence == null ? name != null ? name : "" : name == null ? Html.fromHtml(charSequence.toString(), 0) : Html.fromHtml(wifiTileDataInteractor.context.getString(R.string.mobile_carrier_text_format, name, charSequence), 0);
        }
        if (!(signalIconModel instanceof SignalIconModel.Satellite)) {
            throw new NoWhenBranchMatchedException();
        }
        ContentDescription contentDescription = ((SignalIconModel.Satellite) signalIconModel).icon.contentDescription;
        if (contentDescription != null) {
            Context context = this.this$0.context;
            if (contentDescription instanceof ContentDescription.Loaded) {
                string = ((ContentDescription.Loaded) contentDescription).description;
            } else {
                if (!(contentDescription instanceof ContentDescription.Resource)) {
                    throw new NoWhenBranchMatchedException();
                }
                string = context.getString(((ContentDescription.Resource) contentDescription).res);
            }
        } else {
            string = null;
        }
        return (string == null || StringsKt.isBlank(string)) ? (CharSequence) this.this$0.notConnectedDescriptionFlow.$$delegate_0.getValue() : string;
    }
}
