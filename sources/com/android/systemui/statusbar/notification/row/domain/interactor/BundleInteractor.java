package com.android.systemui.statusbar.notification.row.domain.interactor;

import android.content.Context;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import com.android.systemui.statusbar.notification.row.icon.AppIconProvider;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleInteractor {
    public final AppIconProvider appIconProvider;
    public final CoroutineDispatcher backgroundDispatcher;
    public CoroutineScope composeScope;
    public final Context context;
    public final Flow previewIcons;
    public final BundleRepository repository;
    public final SystemClock systemClock;

    public BundleInteractor(BundleRepository bundleRepository, AppIconProvider appIconProvider, Context context, CoroutineDispatcher coroutineDispatcher, SystemClock systemClock) {
        this.repository = bundleRepository;
        this.appIconProvider = appIconProvider;
        this.context = context;
        this.backgroundDispatcher = coroutineDispatcher;
        this.systemClock = systemClock;
        StateFlowImpl stateFlowImpl = bundleRepository.appDataList;
        BundleInteractor$$ExternalSyntheticLambda0 bundleInteractor$$ExternalSyntheticLambda0 = new BundleInteractor$$ExternalSyntheticLambda0();
        bundleInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.previewIcons = LatestConflatedKt.mapLatestConflated(FlowKt.flowCombine(stateFlowImpl, SnapshotStateKt.snapshotFlow(bundleInteractor$$ExternalSyntheticLambda0), new BundleInteractor$previewIcons$2(this, null)), new BundleInteractor$previewIcons$3(this, null));
    }
}
