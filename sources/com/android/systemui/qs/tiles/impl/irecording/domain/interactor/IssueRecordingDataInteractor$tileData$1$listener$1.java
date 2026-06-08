package com.android.systemui.qs.tiles.impl.irecording.domain.interactor;

import com.android.systemui.qs.tiles.impl.irecording.data.model.IssueRecordingModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IssueRecordingDataInteractor$tileData$1$listener$1 implements Runnable {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ IssueRecordingDataInteractor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        boolean z = this.this$0.state.isRecording;
        IssueRecordingModel issueRecordingModel = new IssueRecordingModel();
        issueRecordingModel.isRecording = z;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(issueRecordingModel);
    }
}
