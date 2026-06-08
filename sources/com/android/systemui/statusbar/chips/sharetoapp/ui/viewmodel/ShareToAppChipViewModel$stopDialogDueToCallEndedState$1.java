package com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel;

import com.android.systemui.statusbar.chips.mediaprojection.domain.model.MediaProjectionStopDialogModel;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ShareToAppChipViewModel$stopDialogDueToCallEndedState$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShareToAppChipViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareToAppChipViewModel$stopDialogDueToCallEndedState$1(ShareToAppChipViewModel shareToAppChipViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = shareToAppChipViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShareToAppChipViewModel$stopDialogDueToCallEndedState$1 shareToAppChipViewModel$stopDialogDueToCallEndedState$1 = new ShareToAppChipViewModel$stopDialogDueToCallEndedState$1(this.this$0, (Continuation) obj3);
        shareToAppChipViewModel$stopDialogDueToCallEndedState$1.L$0 = (ProjectionChipModel) obj2;
        return shareToAppChipViewModel$stopDialogDueToCallEndedState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProjectionChipModel projectionChipModel = (ProjectionChipModel) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z = projectionChipModel instanceof ProjectionChipModel.NotProjecting;
        MediaProjectionStopDialogModel.Hidden hidden = MediaProjectionStopDialogModel.Hidden.INSTANCE;
        if (z) {
            return hidden;
        }
        if (!(projectionChipModel instanceof ProjectionChipModel.Projecting)) {
            throw new NoWhenBranchMatchedException();
        }
        ProjectionChipModel.Projecting projecting = (ProjectionChipModel.Projecting) projectionChipModel;
        int iOrdinal = projecting.receiver.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return hidden;
            }
            throw new NoWhenBranchMatchedException();
        }
        int iOrdinal2 = projecting.contentType.ordinal();
        if (iOrdinal2 == 0) {
            ShareToAppChipViewModel shareToAppChipViewModel = this.this$0;
            return new MediaProjectionStopDialogModel.Shown(shareToAppChipViewModel.createShareScreenToAppDialogDelegate(shareToAppChipViewModel.context, projecting), new ShareToAppChipViewModel$createShareScreenToAppStopDialog$1(0, shareToAppChipViewModel, ShareToAppChipViewModel.class, "onStopDialogDismissed", "onStopDialogDismissed()V", 0));
        }
        if (iOrdinal2 != 1) {
            throw new NoWhenBranchMatchedException();
        }
        ShareToAppChipViewModel shareToAppChipViewModel2 = this.this$0;
        return new MediaProjectionStopDialogModel.Shown(shareToAppChipViewModel2.createGenericShareToAppDialogDelegate(shareToAppChipViewModel2.context, projecting), new ShareToAppChipViewModel$createGenericShareScreenToAppStopDialog$1(0, shareToAppChipViewModel2, ShareToAppChipViewModel.class, "onStopDialogDismissed", "onStopDialogDismissed()V", 0));
    }
}
