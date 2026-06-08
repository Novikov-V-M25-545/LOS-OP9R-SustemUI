package com.android.systemui.screencapture.record.smallscreen.ui;

import android.net.Uri;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingViewModel;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SmallScreenPostRecordingActivity$Content$2$1$2$3$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ PostRecordingViewModel $viewModel;
    int label;
    final /* synthetic */ SmallScreenPostRecordingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallScreenPostRecordingActivity$Content$2$1$2$3$1$1(SmallScreenPostRecordingActivity smallScreenPostRecordingActivity, PostRecordingViewModel postRecordingViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = smallScreenPostRecordingActivity;
        this.$viewModel = postRecordingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SmallScreenPostRecordingActivity$Content$2$1$2$3$1$1(this.this$0, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SmallScreenPostRecordingActivity$Content$2$1$2$3$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SmallScreenPostRecordingActivity smallScreenPostRecordingActivity = this.this$0;
            PostRecordingViewModel postRecordingViewModel = this.$viewModel;
            this.label = 1;
            int i2 = SmallScreenPostRecordingActivity.$r8$clinit;
            smallScreenPostRecordingActivity.getClass();
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            cancellableContinuationImpl.initCancellability();
            SystemUIDialogFactory systemUIDialogFactory = smallScreenPostRecordingActivity.systemUIDialogFactory;
            SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1 smallScreenPostRecordingActivity$confirmDeletion$2$dialog$1 = new SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1();
            smallScreenPostRecordingActivity$confirmDeletion$2$dialog$1.$continuation = cancellableContinuationImpl;
            smallScreenPostRecordingActivity$confirmDeletion$2$dialog$1.$viewModel = postRecordingViewModel;
            VarHandle.storeStoreFence();
            ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, smallScreenPostRecordingActivity, 0, null, null, ComposableLambdaKt.composableLambdaInstance(-522593030, true, smallScreenPostRecordingActivity$confirmDeletion$2$dialog$1), 30);
            componentSystemUIDialogCreate$default.show();
            SmallScreenPostRecordingActivity$confirmDeletion$2$1 smallScreenPostRecordingActivity$confirmDeletion$2$1 = new SmallScreenPostRecordingActivity$confirmDeletion$2$1();
            smallScreenPostRecordingActivity$confirmDeletion$2$1.$dialog = componentSystemUIDialogCreate$default;
            VarHandle.storeStoreFence();
            cancellableContinuationImpl.invokeOnCancellation(smallScreenPostRecordingActivity$confirmDeletion$2$1);
            obj = cancellableContinuationImpl.getResult();
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            PostRecordSnackbarDialogs postRecordSnackbarDialogs = this.this$0.postRecordSnackbarDialogs;
            Uri uri = this.$viewModel.videoUri;
            SnackbarVisualsWithIcon snackbarVisualsWithIcon = new SnackbarVisualsWithIcon(postRecordSnackbarDialogs.context.getString(R.string.screen_record_video_deleted), R.drawable.ic_screenshot_delete, 24, postRecordSnackbarDialogs.context.getString(R.string.screen_record_undo));
            PostRecordSnackbarDialogs$$ExternalSyntheticLambda0 postRecordSnackbarDialogs$$ExternalSyntheticLambda0 = new PostRecordSnackbarDialogs$$ExternalSyntheticLambda0();
            postRecordSnackbarDialogs$$ExternalSyntheticLambda0.f$0 = postRecordSnackbarDialogs;
            postRecordSnackbarDialogs$$ExternalSyntheticLambda0.f$1 = uri;
            VarHandle.storeStoreFence();
            PostRecordSnackbarDialogs$$ExternalSyntheticLambda1 postRecordSnackbarDialogs$$ExternalSyntheticLambda1 = new PostRecordSnackbarDialogs$$ExternalSyntheticLambda1(0);
            postRecordSnackbarDialogs$$ExternalSyntheticLambda1.f$0 = uri;
            VarHandle.storeStoreFence();
            postRecordSnackbarDialogs.showSnackbar(snackbarVisualsWithIcon, postRecordSnackbarDialogs$$ExternalSyntheticLambda0, postRecordSnackbarDialogs$$ExternalSyntheticLambda1);
            this.this$0.finish();
        }
        return Unit.INSTANCE;
    }
}
