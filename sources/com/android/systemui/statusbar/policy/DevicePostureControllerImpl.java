package com.android.systemui.statusbar.policy;

import android.R;
import android.content.Context;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.devicestate.DeviceStateUtil;
import android.os.Trace;
import android.util.SparseIntArray;
import com.android.app.tracing.ListenersTracing$forEachTraced$1$1$1;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.JvmClassMappingKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DevicePostureControllerImpl implements DevicePostureController {
    public DeviceState mCurrentDeviceState;
    public final List mSupportedStates;
    public final List mListeners = new CopyOnWriteArrayList();
    public int mCurrentDevicePosture = 0;
    public final SparseIntArray mDeviceStateToPostureMap = new SparseIntArray();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.DevicePostureControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DeviceStateManager.DeviceStateCallback {
        public /* synthetic */ DevicePostureControllerImpl this$0;

        public final void onDeviceStateChanged(DeviceState deviceState) {
            this.this$0.mCurrentDeviceState = deviceState;
            Assert.isMainThread();
            int i = this.this$0.mDeviceStateToPostureMap.get(deviceState.getIdentifier(), 0);
            DevicePostureControllerImpl devicePostureControllerImpl = this.this$0;
            if (i != devicePostureControllerImpl.mCurrentDevicePosture || i == 1000) {
                devicePostureControllerImpl.mCurrentDevicePosture = i;
                List list = devicePostureControllerImpl.mListeners;
                DevicePostureControllerImpl$1$$ExternalSyntheticLambda0 devicePostureControllerImpl$1$$ExternalSyntheticLambda0 = new DevicePostureControllerImpl$1$$ExternalSyntheticLambda0();
                devicePostureControllerImpl$1$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                for (Object obj : (CopyOnWriteArrayList) list) {
                    String strConcat = Trace.isTagEnabled(4096L) ? "DevicePostureControllerImpl#".concat(((Class) new ListenersTracing$forEachTraced$1$1$1(obj, JvmClassMappingKt.class, "javaClass", "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;", 1).get()).getName()) : null;
                    boolean z = strConcat != null;
                    if (z) {
                        strConcat.getClass();
                        Trace.traceBegin(4096L, strConcat);
                    }
                    try {
                        devicePostureControllerImpl$1$$ExternalSyntheticLambda0.invoke(obj);
                        if (z) {
                            Trace.traceEnd(4096L);
                        }
                    } finally {
                    }
                }
            }
        }
    }

    public DevicePostureControllerImpl(Context context, DeviceStateManager deviceStateManager, Executor executor) {
        for (String str : context.getResources().getStringArray(R.array.config_displayShapeArray)) {
            String[] strArrSplit = str.split(":");
            if (strArrSplit.length == 2) {
                try {
                    this.mDeviceStateToPostureMap.put(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]));
                } catch (NumberFormatException unused) {
                }
            }
        }
        this.mSupportedStates = deviceStateManager.getSupportedDeviceStates();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        deviceStateManager.registerCallback(executor, anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        Assert.isMainThread();
        ((CopyOnWriteArrayList) this.mListeners).add((DevicePostureController.Callback) obj);
    }

    public final int getDevicePosture() {
        int i = this.mCurrentDevicePosture;
        return i == 1000 ? DeviceStateUtil.calculateBaseStateIdentifier(this.mCurrentDeviceState, this.mSupportedStates) : i;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        Assert.isMainThread();
        ((CopyOnWriteArrayList) this.mListeners).remove((DevicePostureController.Callback) obj);
    }
}
