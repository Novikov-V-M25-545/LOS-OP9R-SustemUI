package com.android.systemui.camera.data.repository;

import android.hardware.SensorPrivacyManager;
import android.os.UserHandle;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CameraSensorPrivacyRepositoryImpl implements CameraSensorPrivacyRepository {
    public final CoroutineContext bgCoroutineContext;
    public final SensorPrivacyManager privacyManager;
    public final CoroutineScope scope;
    public final Map userMap = new LinkedHashMap();

    public CameraSensorPrivacyRepositoryImpl(CoroutineContext coroutineContext, CoroutineScope coroutineScope, SensorPrivacyManager sensorPrivacyManager) {
        this.bgCoroutineContext = coroutineContext;
        this.scope = coroutineScope;
        this.privacyManager = sensorPrivacyManager;
    }

    public final StateFlow isEnabled(UserHandle userHandle) {
        Map map = this.userMap;
        Integer numValueOf = Integer.valueOf(userHandle.getIdentifier());
        Object objStateIn = map.get(numValueOf);
        if (objStateIn == null) {
            SensorPrivacyManager sensorPrivacyManager = this.privacyManager;
            objStateIn = FlowKt.stateIn(FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new CameraSensorPrivacyRepositoryKt$isEnabled$1(sensorPrivacyManager, userHandle, null)), new CameraSensorPrivacyRepositoryKt$isEnabled$2(sensorPrivacyManager, null))), this.bgCoroutineContext), this.scope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
            map.put(numValueOf, objStateIn);
        }
        return (StateFlow) objStateIn;
    }
}
