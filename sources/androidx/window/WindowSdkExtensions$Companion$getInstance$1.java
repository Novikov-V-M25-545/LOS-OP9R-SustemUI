package androidx.window;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowSdkExtensions$Companion$getInstance$1 {
    public int extensionVersion;

    public final void requireExtensionVersion$window_release(int i) {
        int i2 = this.extensionVersion;
        if (i2 < i) {
            throw new UnsupportedOperationException(TextFieldBuffer$$ExternalSyntheticOutline0.m("This API requires extension version ", i, i2, ", but the device is on "));
        }
    }
}
