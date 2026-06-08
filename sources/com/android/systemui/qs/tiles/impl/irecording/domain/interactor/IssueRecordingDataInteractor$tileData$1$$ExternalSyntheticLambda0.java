package com.android.systemui.qs.tiles.impl.irecording.domain.interactor;

import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class IssueRecordingDataInteractor$tileData$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ IssueRecordingDataInteractor f$0;
    public /* synthetic */ IssueRecordingDataInteractor$tileData$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IssueRecordingDataInteractor issueRecordingDataInteractor = this.f$0;
        IssueRecordingDataInteractor$tileData$1$listener$1 issueRecordingDataInteractor$tileData$1$listener$1 = this.f$1;
        IssueRecordingState issueRecordingState = issueRecordingDataInteractor.state;
        issueRecordingState.listeners.remove(issueRecordingDataInteractor$tileData$1$listener$1);
        if (issueRecordingState.listeners.isEmpty()) {
            issueRecordingState.resolver.unregisterContentObserver(issueRecordingState.onRecordingChangeListener);
        }
        return Unit.INSTANCE;
    }
}
