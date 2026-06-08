package com.android.systemui.unfold.domain.interactor;

import com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface DisplaySwitchState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Corrupted implements DisplaySwitchState {
        public DeviceStateRepository$DeviceState newDeviceState;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Corrupted) && this.newDeviceState == ((Corrupted) obj).newDeviceState;
        }

        @Override // com.android.systemui.unfold.domain.interactor.DisplaySwitchState
        public final DeviceStateRepository$DeviceState getNewDeviceState() {
            return this.newDeviceState;
        }

        public final int hashCode() {
            return this.newDeviceState.hashCode();
        }

        public final String toString() {
            return "Corrupted(newDeviceState=" + this.newDeviceState + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Idle implements DisplaySwitchState {
        public final DeviceStateRepository$DeviceState newDeviceState;
        public final boolean timedOut;

        public Idle(DeviceStateRepository$DeviceState deviceStateRepository$DeviceState, boolean z) {
            this.newDeviceState = deviceStateRepository$DeviceState;
            this.timedOut = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Idle)) {
                return false;
            }
            Idle idle = (Idle) obj;
            return this.newDeviceState == idle.newDeviceState && this.timedOut == idle.timedOut;
        }

        @Override // com.android.systemui.unfold.domain.interactor.DisplaySwitchState
        public final DeviceStateRepository$DeviceState getNewDeviceState() {
            return this.newDeviceState;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.timedOut) + (this.newDeviceState.hashCode() * 31);
        }

        public final String toString() {
            return "Idle(newDeviceState=" + this.newDeviceState + ", timedOut=" + this.timedOut + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Switching implements DisplaySwitchState {
        public DeviceStateRepository$DeviceState newDeviceState;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Switching) && this.newDeviceState == ((Switching) obj).newDeviceState;
        }

        @Override // com.android.systemui.unfold.domain.interactor.DisplaySwitchState
        public final DeviceStateRepository$DeviceState getNewDeviceState() {
            return this.newDeviceState;
        }

        public final int hashCode() {
            return this.newDeviceState.hashCode();
        }

        public final String toString() {
            return "Switching(newDeviceState=" + this.newDeviceState + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Unknown implements DisplaySwitchState {
        public static final Unknown INSTANCE = new Unknown();
        public static final DeviceStateRepository$DeviceState newDeviceState = DeviceStateRepository$DeviceState.UNKNOWN;

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        @Override // com.android.systemui.unfold.domain.interactor.DisplaySwitchState
        public final DeviceStateRepository$DeviceState getNewDeviceState() {
            return newDeviceState;
        }

        public final int hashCode() {
            return 1214830871;
        }

        public final String toString() {
            return "Unknown";
        }
    }

    DeviceStateRepository$DeviceState getNewDeviceState();
}
