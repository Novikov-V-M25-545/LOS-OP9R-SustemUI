package lineageos.hardware;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ServiceManager;
import android.util.ArrayMap;
import android.util.Log;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import lineageos.hardware.ILineageHardwareService;
import vendor.lineage.livedisplay.IReadingEnhancement;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LineageHardwareManager {
    public static final int FEATURE_ADAPTIVE_BACKLIGHT = 1;
    public static final int FEATURE_COLOR_BALANCE = 131072;
    public static final int FEATURE_COLOR_ENHANCEMENT = 2;
    public static final int FEATURE_DISPLAY_COLOR_CALIBRATION = 4;
    public static final int FEATURE_DISPLAY_MODES = 8192;
    public static final int FEATURE_HIGH_TOUCH_POLLING_RATE = 8;
    public static final int FEATURE_HIGH_TOUCH_SENSITIVITY = 16;
    public static final int FEATURE_KEY_DISABLE = 32;
    public static final int FEATURE_KEY_SWAP = 64;
    public static final int FEATURE_PICTURE_ADJUSTMENT = 262144;
    public static final int FEATURE_TOUCHSCREEN_GESTURES = 524288;
    public static final int FEATURE_VIBRATOR = 1024;
    public static LineageHardwareManager sLineageHardwareManagerInstance;
    public static ILineageHardwareService sService;
    public HashMap mAIDLMap;
    public Context mContext;
    public ArrayMap mDisplayModeMappings;
    public static final int FEATURE_ANTI_FLICKER = 2097152;
    public static final int FEATURE_AUTO_CONTRAST = 4096;
    public static final int FEATURE_SUNLIGHT_ENHANCEMENT = 256;
    public static final int FEATURE_TOUCH_HOVERING = 2048;
    public static final int FEATURE_READING_ENHANCEMENT = 16384;
    public static final List BOOLEAN_FEATURES = Arrays.asList(1, Integer.valueOf(FEATURE_ANTI_FLICKER), Integer.valueOf(FEATURE_AUTO_CONTRAST), 2, 8, 16, 32, 64, Integer.valueOf(FEATURE_SUNLIGHT_ENHANCEMENT), Integer.valueOf(FEATURE_TOUCH_HOVERING), Integer.valueOf(FEATURE_READING_ENHANCEMENT));

    public static boolean checkService() {
        ILineageHardwareService service = getService();
        sService = service;
        if (service != null) {
            return true;
        }
        Log.w("LineageHardwareManager", "not connected to LineageHardwareManagerService");
        return false;
    }

    public static ILineageHardwareService getService() {
        ILineageHardwareService iLineageHardwareService;
        ILineageHardwareService iLineageHardwareService2 = sService;
        if (iLineageHardwareService2 != null) {
            return iLineageHardwareService2;
        }
        IBinder service = ServiceManager.getService("lineagehardware");
        if (service == null) {
            return null;
        }
        int i = ILineageHardwareService.Stub.$r8$clinit;
        IInterface iInterfaceQueryLocalInterface = service.queryLocalInterface("lineageos.hardware.ILineageHardwareService");
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ILineageHardwareService)) {
            ILineageHardwareService.Stub.Proxy proxy = new ILineageHardwareService.Stub.Proxy();
            proxy.mRemote = service;
            iLineageHardwareService = proxy;
        } else {
            iLineageHardwareService = (ILineageHardwareService) iInterfaceQueryLocalInterface;
        }
        sService = iLineageHardwareService;
        return iLineageHardwareService;
    }

    public final boolean isSupportedAIDL() {
        Integer numValueOf = Integer.valueOf(FEATURE_READING_ENHANCEMENT);
        if (!this.mAIDLMap.containsKey(numValueOf)) {
            this.mAIDLMap.put(numValueOf, ServiceManager.waitForDeclaredService(IReadingEnhancement.DESCRIPTOR + "/default"));
        }
        return this.mAIDLMap.get(numValueOf) != null;
    }
}
