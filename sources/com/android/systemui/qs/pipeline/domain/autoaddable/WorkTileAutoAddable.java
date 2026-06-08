package com.android.systemui.qs.pipeline.domain.autoaddable;

import android.os.UserHandle;
import com.android.systemui.qs.pipeline.data.restoreprocessors.WorkTileRestoreProcessor;
import com.android.systemui.qs.pipeline.data.restoreprocessors.WorkTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1;
import com.android.systemui.qs.pipeline.data.restoreprocessors.WorkTileRestoreProcessor$removeTrackingForUser$$inlined$map$1;
import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WorkTileAutoAddable implements AutoAddable {
    public final AutoAddTracking.Always autoAddTracking;
    public final String description;
    public final TileSpec spec = TileSpec.Companion.create("work");
    public final UserTracker userTracker;
    public final WorkTileRestoreProcessor workTileRestoreProcessor;

    public WorkTileAutoAddable(UserTracker userTracker, WorkTileRestoreProcessor workTileRestoreProcessor) {
        this.userTracker = userTracker;
        this.workTileRestoreProcessor = workTileRestoreProcessor;
        AutoAddTracking.Always always = AutoAddTracking.Always.INSTANCE;
        this.autoAddTracking = always;
        this.description = "WorkTileAutoAddable (" + always + ")";
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final Flow autoAddSignal(int i) {
        UserHandle userHandleOf = UserHandle.of(i);
        SharedFlowImpl sharedFlowImpl = this.workTileRestoreProcessor._removeTrackingForUser;
        WorkTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1 workTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1 = new WorkTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1();
        workTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1.$this_unsafeTransform$inlined = sharedFlowImpl;
        workTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1.$userHandle$inlined = userHandleOf;
        VarHandle.storeStoreFence();
        WorkTileRestoreProcessor$removeTrackingForUser$$inlined$map$1 workTileRestoreProcessor$removeTrackingForUser$$inlined$map$1 = new WorkTileRestoreProcessor$removeTrackingForUser$$inlined$map$1();
        workTileRestoreProcessor$removeTrackingForUser$$inlined$map$1.$this_unsafeTransform$inlined = workTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1;
        VarHandle.storeStoreFence();
        WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1 workTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1 = new WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1();
        workTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = workTileRestoreProcessor$removeTrackingForUser$$inlined$map$1;
        workTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.this$0 = this;
        workTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.$userId$inlined = i;
        VarHandle.storeStoreFence();
        return FlowKt.merge(workTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1, FlowConflatedKt.conflatedCallbackFlow(new WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1(this, i, null)));
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final AutoAddTracking getAutoAddTracking() {
        return this.autoAddTracking;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final String getDescription() {
        return this.description;
    }
}
