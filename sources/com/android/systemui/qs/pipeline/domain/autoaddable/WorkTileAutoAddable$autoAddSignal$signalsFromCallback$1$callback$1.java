package com.android.systemui.qs.pipeline.domain.autoaddable;

import com.android.systemui.settings.UserTracker;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1 implements UserTracker.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ int $userId;
    public /* synthetic */ WorkTileAutoAddable this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onProfilesChanged(List list) {
        WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1.invokeSuspend$maybeSend(this.$$this$conflatedCallbackFlow, this.this$0, this.$userId, list);
    }
}
