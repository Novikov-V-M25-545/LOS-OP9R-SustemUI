package com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class ScreenRecordChipViewModel$createDelegate$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenRecordChipViewModel screenRecordChipViewModel = (ScreenRecordChipViewModel) this.receiver;
        LogBuffer logBuffer = screenRecordChipViewModel.logger;
        logBuffer.commit(logBuffer.obtain(ScreenRecordChipViewModel.TAG, LogLevel.INFO, new ScreenRecordChipViewModel$$ExternalSyntheticLambda0(), null));
        screenRecordChipViewModel.chipTransitionHelper.onActivityStoppedFromDialog();
        screenRecordChipViewModel.shareToAppChipViewModel.chipTransitionHelper.onActivityStoppedFromDialog();
        screenRecordChipViewModel.interactor.stopRecording();
        return Unit.INSTANCE;
    }
}
