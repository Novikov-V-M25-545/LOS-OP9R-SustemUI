package com.android.systemui.camera.data.repository;

import android.os.UserHandle;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CameraAutoRotateRepositoryImpl {
    public CoroutineScope applicationScope;
    public CoroutineContext bgCoroutineContext;
    public SecureSettings secureSettings;
    public Map userMap;

    public final StateFlow isCameraAutoRotateSettingEnabled(UserHandle userHandle) {
        Map map = this.userMap;
        Integer numValueOf = Integer.valueOf(userHandle.getIdentifier());
        Object objStateIn = map.get(numValueOf);
        if (objStateIn == null) {
            Flow flowObserverFlow = SettingsProxyExt.observerFlow(this.secureSettings, userHandle.getIdentifier(), "camera_autorotate");
            CameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1 cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1 = new CameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1();
            cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowObserverFlow;
            cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1.this$0 = this;
            cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1.$userHandle$inlined = userHandle;
            VarHandle.storeStoreFence();
            objStateIn = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$lambda$1$$inlined$map$1, new CameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$1$2(this, userHandle, null)), this.bgCoroutineContext), this.applicationScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
            map.put(numValueOf, objStateIn);
        }
        return (StateFlow) objStateIn;
    }
}
