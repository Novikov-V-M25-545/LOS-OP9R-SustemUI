package com.android.systemui.biometrics.data.repository;

import android.content.Context;
import android.graphics.Point;
import android.hardware.camera2.CameraManager;
import android.hardware.face.FaceManager;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.display.data.repository.DisplayStateRepository;
import com.android.systemui.keyguard.shared.model.DevicePosture;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FacePropertyRepositoryImpl {
    public final Context applicationContext;
    public final CoroutineDispatcher backgroundDispatcher;
    public final ReadonlyStateFlow cameraInfo;
    public final List cameraInfoList;
    public final CameraManager cameraManager;
    public String currentPhysicalCameraId;
    public final ReadonlyStateFlow defaultSensorLocation;
    public final FaceManager faceManager;
    public final ReadonlyStateFlow sensorInfo;
    public final ReadonlyStateFlow sensorLocation;
    public final List supportedPostures;

    public FacePropertyRepositoryImpl(Context context, Executor executor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, FaceManager faceManager, CameraManager cameraManager, DisplayStateRepository displayStateRepository, ConfigurationRepository configurationRepository) {
        List listSingletonList;
        this.applicationContext = context;
        this.backgroundDispatcher = coroutineDispatcher;
        this.faceManager = faceManager;
        this.cameraManager = cameraManager;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.onEach(FlowConflatedKt.conflatedCallbackFlow(new FacePropertyRepositoryImpl$sensorInfo$1(this, null)), new FacePropertyRepositoryImpl$sensorInfo$2(2, null)), coroutineScope, SharingStarted.Companion.Eagerly, null);
        this.sensorInfo = readonlyStateFlowStateIn;
        ArrayList arrayList = new ArrayList();
        CameraInfo cameraInfoLoadCameraInfo = loadCameraInfo(R.string.config_protectedCameraId, R.string.config_protectedPhysicalCameraId, R.array.config_face_auth_props);
        if (cameraInfoLoadCameraInfo != null) {
            arrayList.add(cameraInfoLoadCameraInfo);
        }
        CameraInfo cameraInfoLoadCameraInfo2 = loadCameraInfo(R.string.config_protectedInnerCameraId, R.string.config_protectedInnerPhysicalCameraId, R.array.config_inner_face_auth_props);
        if (cameraInfoLoadCameraInfo2 != null) {
            arrayList.add(cameraInfoLoadCameraInfo2);
        }
        this.cameraInfoList = arrayList;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new FacePropertyRepositoryImpl$cameraInfo$1(this, executor, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), !arrayList.isEmpty() ? (CameraInfo) arrayList.get(0) : null);
        this.cameraInfo = readonlyStateFlowStateIn2;
        int integer = context.getResources().getInteger(R.integer.config_face_auth_supported_posture);
        if (integer == 0) {
            listSingletonList = DevicePosture.$ENTRIES;
        } else {
            DevicePosture.Companion.getClass();
            listSingletonList = Collections.singletonList(DevicePosture.Companion.toPosture(integer));
        }
        this.supportedPostures = listSingletonList;
        FacePropertyRepositoryImpl$special$$inlined$map$1 facePropertyRepositoryImpl$special$$inlined$map$1 = new FacePropertyRepositoryImpl$special$$inlined$map$1();
        facePropertyRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        VarHandle.storeStoreFence();
        this.defaultSensorLocation = FlowKt.stateIn(facePropertyRepositoryImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.sensorLocation = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn, new FacePropertyRepositoryImpl$special$$inlined$flatMapLatest$1(null, this, displayStateRepository, configurationRepository)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
    }

    public final CameraInfo loadCameraInfo(int i, int i2, int i3) {
        String string = this.applicationContext.getString(i);
        if (string.length() == 0) {
            return null;
        }
        String string2 = this.applicationContext.getString(i2);
        int[] intArray = this.applicationContext.getResources().getIntArray(i3);
        Point point = intArray.length >= 2 ? new Point(intArray[0], intArray[1]) : null;
        CameraInfo cameraInfo = new CameraInfo();
        cameraInfo.cameraId = string;
        cameraInfo.cameraPhysicalId = string2;
        cameraInfo.cameraLocation = point;
        VarHandle.storeStoreFence();
        return cameraInfo;
    }
}
