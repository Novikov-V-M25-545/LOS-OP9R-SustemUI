package com.android.systemui.qs.tiles.impl.internet.domain.interactor;

import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileIconModel;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternetTileDataInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ InternetTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternetTileDataInteractor$special$$inlined$flatMapLatest$1(InternetTileDataInteractor internetTileDataInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = internetTileDataInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InternetTileDataInteractor$special$$inlined$flatMapLatest$1 internetTileDataInteractor$special$$inlined$flatMapLatest$1 = new InternetTileDataInteractor$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        internetTileDataInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        internetTileDataInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return internetTileDataInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        String str;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj2;
            WifiIcon wifiIconFromModel = WifiIcon.Companion.fromModel(wifiNetworkModel, this.this$0.context, true);
            if ((wifiNetworkModel instanceof WifiNetworkModel.Active) && (wifiIconFromModel instanceof WifiIcon.Visible)) {
                InternetTileModel.Inactive inactive = InternetTileDataInteractor.NOT_CONNECTED_NETWORKS_UNAVAILABLE;
                String strSubstring = ((WifiNetworkModel.Active) wifiNetworkModel).ssid;
                if (strSubstring == null) {
                    str = null;
                } else {
                    Character chValueOf = strSubstring.length() == 0 ? null : Character.valueOf(strSubstring.charAt(0));
                    if (chValueOf != null && chValueOf.charValue() == '\"') {
                        Character chValueOf2 = strSubstring.length() == 0 ? null : Character.valueOf(strSubstring.charAt(strSubstring.length() - 1));
                        if (chValueOf2 != null && chValueOf2.charValue() == '\"') {
                            strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                        }
                    }
                    str = strSubstring;
                }
                WifiIcon.Visible visible = (WifiIcon.Visible) wifiIconFromModel;
                flowFlowOf = FlowKt.flowOf(new InternetTileModel.Active(str, null, new InternetTileIconModel.ResourceId(visible.icon.resId), visible.contentDescription, new ContentDescription.Loaded(AbstractResolvableFuture$$ExternalSyntheticOutline0.m(this.this$0.internetLabel, ",", str)), 2));
            } else {
                flowFlowOf = this.this$0.notConnectedFlow;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutineSingletons) {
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
