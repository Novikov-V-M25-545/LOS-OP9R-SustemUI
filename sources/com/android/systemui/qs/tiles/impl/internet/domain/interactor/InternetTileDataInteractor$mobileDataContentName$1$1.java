package com.android.systemui.qs.tiles.impl.internet.domain.interactor;

import android.content.Context;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class InternetTileDataInteractor$mobileDataContentName$1$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ MobileIconInteractor $it;
    final /* synthetic */ MobileContextProvider $mobileContextProvider;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ InternetTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternetTileDataInteractor$mobileDataContentName$1$1(MobileContextProvider mobileContextProvider, MobileIconInteractor mobileIconInteractor, InternetTileDataInteractor internetTileDataInteractor, Continuation continuation) {
        super(3, continuation);
        this.$mobileContextProvider = mobileContextProvider;
        this.$it = mobileIconInteractor;
        this.this$0 = internetTileDataInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        InternetTileDataInteractor$mobileDataContentName$1$1 internetTileDataInteractor$mobileDataContentName$1$1 = new InternetTileDataInteractor$mobileDataContentName$1$1(this.$mobileContextProvider, this.$it, this.this$0, (Continuation) obj3);
        internetTileDataInteractor$mobileDataContentName$1$1.Z$0 = zBooleanValue;
        internetTileDataInteractor$mobileDataContentName$1$1.L$0 = (NetworkTypeIconModel) obj2;
        return internetTileDataInteractor$mobileDataContentName$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        NetworkTypeIconModel networkTypeIconModel = (NetworkTypeIconModel) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Context mobileContextForSub = this.$mobileContextProvider.getMobileContextForSub(this.$it.getSubscriptionId(), this.this$0.context);
        InternetTileDataInteractor internetTileDataInteractor = this.this$0;
        int contentDescription = networkTypeIconModel.getContentDescription();
        internetTileDataInteractor.getClass();
        String string = contentDescription != 0 ? mobileContextForSub.getString(contentDescription) : null;
        if (!z) {
            return string;
        }
        String string2 = mobileContextForSub.getString(R.string.data_connection_roaming);
        return string != null ? mobileContextForSub.getString(R.string.mobile_data_text_format, string2, string) : string2;
    }
}
