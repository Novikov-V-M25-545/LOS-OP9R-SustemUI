package com.android.systemui.qs.tiles.impl.screenrecord.domain.interactor;

import android.util.Log;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import com.android.systemui.screenrecord.data.repository.ScreenRecordRepositoryImpl;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordTileUserActionInteractor implements QSTileUserActionInteractor {
    public ActivityStarter activityStarter;
    public CoroutineContext backgroundContext;
    public DialogTransitionAnimator dialogTransitionAnimator;
    public KeyguardDismissUtil keyguardDismissUtil;
    public KeyguardInteractor keyguardInteractor;
    public CoroutineContext mainContext;
    public MediaProjectionMetricsLogger mediaProjectionMetricsLogger;
    public PanelInteractor panelInteractor;
    public ScreenCaptureUiInteractor screenCaptureUiInteractor;
    public ScreenRecordRepositoryImpl screenRecordRepository;
    public ScreenRecordUxController screenRecordUxController;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) throws Throwable {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            ScreenRecordModel screenRecordModel = (ScreenRecordModel) qSTileInput.data;
            if (screenRecordModel instanceof ScreenRecordModel.Starting) {
                Log.d("ScreenRecordTileUserActionInteractor", "Cancelling countdown");
                Object objWithContext = BuildersKt.withContext(this.backgroundContext, new ScreenRecordTileUserActionInteractor$handleInput$2$2(this, null), continuation);
                if (objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objWithContext;
                }
            } else if (screenRecordModel instanceof ScreenRecordModel.Recording) {
                Object objStopRecording = this.screenRecordRepository.stopRecording(5, (SuspendLambda) continuation);
                if (objStopRecording == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objStopRecording;
                }
            } else {
                if (!(screenRecordModel instanceof ScreenRecordModel.DoingNothing)) {
                    throw new NoWhenBranchMatchedException();
                }
                Object objWithContext2 = BuildersKt.withContext(this.mainContext, new ScreenRecordTileUserActionInteractor$handleInput$2$3(this, qSTileInput, null), continuation);
                if (objWithContext2 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objWithContext2;
                }
            }
        } else if (!(qSTileUserAction instanceof QSTileUserAction.LongClick) && !(qSTileUserAction instanceof QSTileUserAction.ToggleClick)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
