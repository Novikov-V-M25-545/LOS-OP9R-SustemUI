package com.android.systemui.statusbar.data.repository;

import android.view.WindowInsets;
import com.android.internal.statusbar.LetterboxDetails;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarModePerDisplayRepositoryImpl$commandQueueCallback$1 implements CommandQueue.Callbacks {
    public /* synthetic */ int $thisDisplayId;
    public /* synthetic */ StatusBarModePerDisplayRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void abortTransient(int i, int i2) {
        if (i != this.$thisDisplayId || (WindowInsets.Type.statusBars() & i2) == 0) {
            return;
        }
        StateFlowImpl stateFlowImpl = this.this$0._isTransientShown;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onSystemBarAttributesChanged(int i, int i2, AppearanceRegion[] appearanceRegionArr, boolean z, int i3, int i4, String str, LetterboxDetails[] letterboxDetailsArr) {
        if (i != this.$thisDisplayId) {
            return;
        }
        StateFlowImpl stateFlowImpl = this.this$0._originalStatusBarAttributes;
        List list = ArraysKt.toList(appearanceRegionArr);
        List list2 = ArraysKt.toList(letterboxDetailsArr);
        StatusBarModePerDisplayRepositoryImpl.StatusBarAttributes statusBarAttributes = new StatusBarModePerDisplayRepositoryImpl.StatusBarAttributes();
        statusBarAttributes.appearance = i2;
        statusBarAttributes.appearanceRegions = list;
        statusBarAttributes.navbarColorManagedByIme = z;
        statusBarAttributes.requestedVisibleTypes = i4;
        statusBarAttributes.letterboxDetails = list2;
        VarHandle.storeStoreFence();
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, statusBarAttributes);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showTransient(int i, int i2, boolean z) {
        if (i != this.$thisDisplayId || (WindowInsets.Type.statusBars() & i2) == 0) {
            return;
        }
        StateFlowImpl stateFlowImpl = this.this$0._isTransientShown;
        Boolean bool = Boolean.TRUE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }
}
