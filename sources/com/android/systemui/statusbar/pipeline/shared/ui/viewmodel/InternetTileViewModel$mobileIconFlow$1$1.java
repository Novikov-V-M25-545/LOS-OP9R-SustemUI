package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import android.content.Context;
import android.text.Html;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.SignalIcon;
import com.android.wm.shell.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class InternetTileViewModel$mobileIconFlow$1$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ InternetTileViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternetTileViewModel$mobileIconFlow$1$1(InternetTileViewModel internetTileViewModel, Continuation continuation) {
        super(4, continuation);
        this.this$0 = internetTileViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        InternetTileViewModel$mobileIconFlow$1$1 internetTileViewModel$mobileIconFlow$1$1 = new InternetTileViewModel$mobileIconFlow$1$1(this.this$0, (Continuation) obj4);
        internetTileViewModel$mobileIconFlow$1$1.L$0 = (NetworkNameModel) obj;
        internetTileViewModel$mobileIconFlow$1$1.L$1 = (SignalIconModel) obj2;
        internetTileViewModel$mobileIconFlow$1$1.L$2 = (CharSequence) obj3;
        return internetTileViewModel$mobileIconFlow$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        NetworkNameModel networkNameModel = (NetworkNameModel) this.L$0;
        SignalIconModel signalIconModel = (SignalIconModel) this.L$1;
        CharSequence charSequence = (CharSequence) this.L$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (signalIconModel instanceof SignalIconModel.Cellular) {
            InternetTileViewModel internetTileViewModel = this.this$0;
            CharSequence name = networkNameModel.getName();
            InternetTileModel.Inactive inactive = InternetTileViewModel.NOT_CONNECTED_NETWORKS_UNAVAILABLE;
            internetTileViewModel.getClass();
            if (charSequence != null) {
                name = name == null ? Html.fromHtml(charSequence.toString(), 0) : Html.fromHtml(internetTileViewModel.context.getString(R.string.mobile_carrier_text_format, name, charSequence), 0);
            } else if (name == null) {
                name = "";
            }
            CharSequence charSequence2 = name;
            return new InternetTileModel.Active(charSequence2, null, null, new SignalIcon(((SignalIconModel.Cellular) signalIconModel).toSignalDrawableState()), new ContentDescription.Loaded(charSequence2.toString()), new ContentDescription.Loaded(this.this$0.internetLabel), 6);
        }
        if (!(signalIconModel instanceof SignalIconModel.Satellite)) {
            throw new NoWhenBranchMatchedException();
        }
        Icon.Resource resource = ((SignalIconModel.Satellite) signalIconModel).icon;
        ContentDescription contentDescription = resource.contentDescription;
        Context context = this.this$0.context;
        if (contentDescription == null) {
            string = null;
        } else if (contentDescription instanceof ContentDescription.Loaded) {
            string = ((ContentDescription.Loaded) contentDescription).description;
        } else {
            if (!(contentDescription instanceof ContentDescription.Resource)) {
                throw new NoWhenBranchMatchedException();
            }
            string = context.getString(((ContentDescription.Resource) contentDescription).res);
        }
        String str = string;
        return new InternetTileModel.Active(str, null, Integer.valueOf(resource.resId), null, new ContentDescription.Loaded(str), new ContentDescription.Loaded(this.this$0.internetLabel), 10);
    }
}
