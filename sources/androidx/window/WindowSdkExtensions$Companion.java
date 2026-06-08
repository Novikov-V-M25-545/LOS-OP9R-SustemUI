package androidx.window;

import androidx.window.core.ExtensionsUtil;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class WindowSdkExtensions$Companion {
    public static WindowSdkExtensions$Companion$getInstance$1 getInstance() {
        WindowSdkExtensions$Companion$getInstance$1 windowSdkExtensions$Companion$getInstance$1 = new WindowSdkExtensions$Companion$getInstance$1();
        windowSdkExtensions$Companion$getInstance$1.extensionVersion = ExtensionsUtil.getSafeVendorApiLevel();
        VarHandle.storeStoreFence();
        return windowSdkExtensions$Companion$getInstance$1;
    }
}
