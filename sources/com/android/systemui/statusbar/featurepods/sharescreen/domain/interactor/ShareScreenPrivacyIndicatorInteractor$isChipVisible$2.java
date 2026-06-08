package com.android.systemui.statusbar.featurepods.sharescreen.domain.interactor;

import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ShareScreenPrivacyIndicatorInteractor$isChipVisible$2 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ShareScreenPrivacyIndicatorInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareScreenPrivacyIndicatorInteractor$isChipVisible$2(ShareScreenPrivacyIndicatorInteractor shareScreenPrivacyIndicatorInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = shareScreenPrivacyIndicatorInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ShareScreenPrivacyIndicatorInteractor$isChipVisible$2 shareScreenPrivacyIndicatorInteractor$isChipVisible$2 = new ShareScreenPrivacyIndicatorInteractor$isChipVisible$2(this.this$0, (Continuation) obj3);
        shareScreenPrivacyIndicatorInteractor$isChipVisible$2.Z$0 = zBooleanValue;
        return shareScreenPrivacyIndicatorInteractor$isChipVisible$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(this.this$0.resources.getBoolean(R.bool.config_largeScreenPrivacyIndicator) && z);
    }
}
