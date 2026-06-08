package com.android.settingslib.devicestate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SettableDeviceState extends Record {
    public final int deviceState;
    public final boolean isSettable;

    public SettableDeviceState(int i, boolean z) {
        this.deviceState = i;
        this.isSettable = z;
    }

    @Override // java.lang.Record
    public final boolean equals(Object obj) {
        if (!(obj instanceof SettableDeviceState)) {
            return false;
        }
        SettableDeviceState settableDeviceState = (SettableDeviceState) obj;
        return this.isSettable == settableDeviceState.isSettable && this.deviceState == settableDeviceState.deviceState;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        boolean z = this.isSettable;
        return (Boolean.hashCode(z) * 31) + this.deviceState;
    }

    @Override // java.lang.Record
    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.deviceState), Boolean.valueOf(this.isSettable)};
        String[] strArrSplit = "deviceState;isSettable".length() == 0 ? new String[0] : "deviceState;isSettable".split(";");
        StringBuilder sb = new StringBuilder("SettableDeviceState[");
        for (int i = 0; i < strArrSplit.length; i++) {
            sb.append(strArrSplit[i]);
            sb.append("=");
            sb.append(objArr[i]);
            if (i != strArrSplit.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
