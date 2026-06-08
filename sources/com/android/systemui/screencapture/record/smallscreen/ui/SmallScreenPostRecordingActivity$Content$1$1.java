package com.android.systemui.screencapture.record.smallscreen.ui;

import com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SmallScreenPostRecordingActivity$Content$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ SmallScreenPostRecordingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallScreenPostRecordingActivity$Content$1$1(SmallScreenPostRecordingActivity smallScreenPostRecordingActivity, Continuation continuation) {
        super(2, continuation);
        this.this$0 = smallScreenPostRecordingActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SmallScreenPostRecordingActivity$Content$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SmallScreenPostRecordingActivity$Content$1$1 smallScreenPostRecordingActivity$Content$1$1 = (SmallScreenPostRecordingActivity$Content$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        smallScreenPostRecordingActivity$Content$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SmallScreenPostRecordingActivity smallScreenPostRecordingActivity = this.this$0;
        int i = SmallScreenPostRecordingActivity.$r8$clinit;
        if (smallScreenPostRecordingActivity.getIntent().getBooleanExtra("should_show_video_saved", false)) {
            this.this$0.getIntent().putExtra("should_show_video_saved", false);
            PostRecordSnackbarDialogs postRecordSnackbarDialogs = this.this$0.postRecordSnackbarDialogs;
            postRecordSnackbarDialogs.showSnackbar(new SnackbarVisualsWithIcon(postRecordSnackbarDialogs.context.getString(R.string.screen_record_video_saved), R.drawable.ic_sync_saved_locally, 28, null), null, null);
        }
        return Unit.INSTANCE;
    }
}
