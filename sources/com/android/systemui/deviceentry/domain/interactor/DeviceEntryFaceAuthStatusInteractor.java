package com.android.systemui.deviceentry.domain.interactor;

import android.content.res.Resources;
import com.android.systemui.biometrics.FaceHelpMessageDebouncer;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl;
import com.android.wm.shell.R;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryFaceAuthStatusInteractor {
    public final ReadonlyStateFlow authenticationStatus;
    public final Set faceAcquiredInfoIgnoreList;
    public final FaceHelpMessageDebouncer faceHelpMessageDebouncer = new FaceHelpMessageDebouncer(0.0f, 4, 200, 200);

    public DeviceEntryFaceAuthStatusInteractor(DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl, Resources resources, CoroutineScope coroutineScope) {
        this.faceAcquiredInfoIgnoreList = (Set) Arrays.stream(resources.getIntArray(R.array.config_face_acquire_device_entry_ignorelist)).boxed().collect(Collectors.toSet());
        this.authenticationStatus = FlowKt.stateIn(FlowKt.flow(new DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1(FlowKt.filterNotNull(deviceEntryFaceAuthRepositoryImpl._authenticationStatus), null, this)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
    }
}
