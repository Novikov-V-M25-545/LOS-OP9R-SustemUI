package com.android.systemui.inputdevice.data.repository;

import android.hardware.input.InputManager;
import android.os.Handler;
import android.util.Log;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.Pair;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InputDeviceRepository {
    public final Handler backgroundHandler;
    public final ReadonlySharedFlow deviceChange;
    public final InputManager inputManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeviceAdded implements DeviceChange {
        public int deviceId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DeviceAdded) && this.deviceId == ((DeviceAdded) obj).deviceId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.deviceId);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.deviceId, "DeviceAdded(deviceId=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface DeviceChange {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeviceRemoved implements DeviceChange {
        public int deviceId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DeviceRemoved) && this.deviceId == ((DeviceRemoved) obj).deviceId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.deviceId);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.deviceId, "DeviceRemoved(deviceId=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FreshStart implements DeviceChange {
        public static final FreshStart INSTANCE = new FreshStart();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FreshStart);
        }

        public final int hashCode() {
            return -375358235;
        }

        public final String toString() {
            return "FreshStart";
        }
    }

    public InputDeviceRepository(Handler handler, CoroutineScope coroutineScope, InputManager inputManager) {
        this.backgroundHandler = handler;
        this.inputManager = inputManager;
        this.deviceChange = FlowKt.shareIn(FlowConflatedKt.conflatedCallbackFlow(new InputDeviceRepository$deviceChange$1(this, null)), coroutineScope, SharingStarted.Companion.Lazily, 1);
    }

    public static final void access$sendWithLogging(InputDeviceRepository inputDeviceRepository, SendChannel sendChannel, Pair pair) {
        inputDeviceRepository.getClass();
        Object objMo2676trySendJP2dKIU = sendChannel.mo2676trySendJP2dKIU(pair);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("InputDeviceRepository", "Failed to send updated state - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
