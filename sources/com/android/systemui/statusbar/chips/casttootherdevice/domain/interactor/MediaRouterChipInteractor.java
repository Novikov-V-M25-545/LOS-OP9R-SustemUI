package com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.mediarouter.data.repository.MediaRouterRepositoryImpl;
import com.android.systemui.statusbar.chips.casttootherdevice.domain.model.MediaRouterCastModel;
import java.lang.invoke.VarHandle;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaRouterChipInteractor {
    public static final String TAG = StringsKt.padEnd$default(20, "MediaRouter");
    public final ReadonlyStateFlow activeCastDevice;
    public final LogBuffer logger;
    public final ReadonlyStateFlow mediaRouterCastingState;
    public final MediaRouterRepositoryImpl mediaRouterRepository;

    public MediaRouterChipInteractor(CoroutineScope coroutineScope, MediaRouterRepositoryImpl mediaRouterRepositoryImpl, LogBuffer logBuffer) {
        this.mediaRouterRepository = mediaRouterRepositoryImpl;
        this.logger = logBuffer;
        ReadonlyStateFlow readonlyStateFlow = mediaRouterRepositoryImpl.castDevices;
        MediaRouterChipInteractor$special$$inlined$map$1 mediaRouterChipInteractor$special$$inlined$map$1 = new MediaRouterChipInteractor$special$$inlined$map$1();
        mediaRouterChipInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(mediaRouterChipInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.activeCastDevice = readonlyStateFlowStateIn;
        MediaRouterChipInteractor$special$$inlined$map$2 mediaRouterChipInteractor$special$$inlined$map$2 = new MediaRouterChipInteractor$special$$inlined$map$2();
        mediaRouterChipInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        mediaRouterChipInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mediaRouterCastingState = FlowKt.stateIn(mediaRouterChipInteractor$special$$inlined$map$2, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), MediaRouterCastModel.DoingNothing.INSTANCE);
    }
}
