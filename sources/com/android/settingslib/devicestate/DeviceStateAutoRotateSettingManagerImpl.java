package com.android.settingslib.devicestate;

import android.os.Handler;
import android.util.Dumpable;
import android.util.IndentingPrintWriter;
import android.util.SparseIntArray;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceStateAutoRotateSettingManagerImpl implements Dumpable {
    public SparseIntArray mDefaultDeviceStateAutoRotateSetting;
    public SparseIntArray mFallbackPostureMap;
    public Handler mMainHandler;
    public PostureDeviceStateConverter mPostureDeviceStateConverter;
    public AndroidSecureSettings mSecureSettings;
    public List mSettableDeviceState;
    public List mSettingListeners;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class DeviceStateAutoRotateSettingImpl implements Cloneable {
        public final SparseIntArray mDeviceStateAutoRotateSetting;

        public DeviceStateAutoRotateSettingImpl(SparseIntArray sparseIntArray) {
            this.mDeviceStateAutoRotateSetting = sparseIntArray.clone();
        }

        public final Object clone() {
            return DeviceStateAutoRotateSettingManagerImpl.this.new DeviceStateAutoRotateSettingImpl(this.mDeviceStateAutoRotateSetting.clone());
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof DeviceStateAutoRotateSettingImpl)) {
                return false;
            }
            SparseIntArray sparseIntArray = this.mDeviceStateAutoRotateSetting;
            SparseIntArray sparseIntArrayClone = ((DeviceStateAutoRotateSettingImpl) obj).mDeviceStateAutoRotateSetting.clone();
            if (sparseIntArray == sparseIntArrayClone) {
                return true;
            }
            if (sparseIntArray != null && sparseIntArrayClone != null && sparseIntArray.size() == sparseIntArrayClone.size()) {
                for (int i = 0; i < sparseIntArray.size(); i++) {
                    if (sparseIntArrayClone.keyAt(i) == sparseIntArray.keyAt(i) && sparseIntArrayClone.valueAt(i) == sparseIntArray.valueAt(i)) {
                    }
                }
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int iHash = 0;
            for (int i = 0; i < this.mDeviceStateAutoRotateSetting.size(); i++) {
                iHash = (iHash * 31) + Objects.hash(Integer.valueOf(this.mDeviceStateAutoRotateSetting.keyAt(i)), Integer.valueOf(this.mDeviceStateAutoRotateSetting.valueAt(i)));
            }
            return iHash;
        }

        public final void set(int i, int i2) {
            if (i2 == 0) {
                return;
            }
            if (!DeviceStateAutoRotateSettingManagerImpl.isValidDeviceStateAutoRotateSettingKey(i)) {
                throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Trying to set auto rotate value of invalid device posture: "));
            }
            if (i2 != 0 && i2 != 1 && i2 != 2) {
                throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i2, "Trying to set invalid auto rotate value: "));
            }
            if (DeviceStateAutoRotateSettingManagerImpl.getValueFromIntArray(i, this.mDeviceStateAutoRotateSetting) != 0) {
                this.mDeviceStateAutoRotateSetting.put(i, i2);
                return;
            }
            int i3 = DeviceStateAutoRotateSettingManagerImpl.this.mFallbackPostureMap.get(i);
            if (DeviceStateAutoRotateSettingManagerImpl.getValueFromIntArray(i3, this.mDeviceStateAutoRotateSetting) == 0) {
                throw new IllegalStateException(TextFieldBuffer$$ExternalSyntheticOutline0.m("Chained fallback map is not supported. Fallback posture for given ignored device posture is ignored.\nDevice posture: ", i, i3, ", fallback posture: "));
            }
            this.mDeviceStateAutoRotateSetting.put(i3, i2);
        }

        public final String toString() {
            return "DeviceStateAutoRotateSetting: " + this.mDeviceStateAutoRotateSetting;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PostureEntry extends Record {
        public final int autoRotateValue;
        public final Integer fallbackPosture;
        public final int posture;

        public PostureEntry(int i, int i2, Integer num) {
            this.posture = i;
            this.autoRotateValue = i2;
            this.fallbackPosture = num;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof PostureEntry)) {
                return false;
            }
            PostureEntry postureEntry = (PostureEntry) obj;
            return this.posture == postureEntry.posture && this.autoRotateValue == postureEntry.autoRotateValue && Objects.equals(this.fallbackPosture, postureEntry.fallbackPosture);
        }

        @Override // java.lang.Record
        public final int hashCode() {
            int i = this.posture;
            int i2 = this.autoRotateValue;
            return Objects.hashCode(this.fallbackPosture) + (((i * 31) + i2) * 31);
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {Integer.valueOf(this.posture), Integer.valueOf(this.autoRotateValue), this.fallbackPosture};
            String[] strArrSplit = "posture;autoRotateValue;fallbackPosture".length() == 0 ? new String[0] : "posture;autoRotateValue;fallbackPosture".split(";");
            StringBuilder sb = new StringBuilder();
            sb.append(PostureEntry.class.getSimpleName());
            sb.append("[");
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

    public static int getValueFromIntArray(int i, SparseIntArray sparseIntArray) {
        int iIndexOfKey = sparseIntArray.indexOfKey(i);
        if (iIndexOfKey >= 0) {
            return sparseIntArray.valueAt(iIndexOfKey);
        }
        throw new IllegalStateException("Key " + i + " not found in SparseIntArray=" + sparseIntArray);
    }

    public static boolean isValidDeviceStateAutoRotateSettingKey(int i) {
        return i == 0 || i == 1 || i == 2 || i == 3;
    }

    @Override // android.util.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("DeviceStateAutoRotateSettingManagerImpl");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("fallbackPostureMap: " + this.mFallbackPostureMap);
        indentingPrintWriter.println("settableDeviceState: " + this.mSettableDeviceState);
        indentingPrintWriter.decreaseIndent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0137 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015c  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManagerImpl$DeviceStateAutoRotateSettingImpl] */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManagerImpl$DeviceStateAutoRotateSettingImpl] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Integer getRotationLockSetting(int r18) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManagerImpl.getRotationLockSetting(int):java.lang.Integer");
    }
}
