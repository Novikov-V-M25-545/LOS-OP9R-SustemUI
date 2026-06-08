package androidx.activity;

import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import androidx.core.view.SoftwareKeyboardControllerCompat;
import androidx.core.view.insets.ColorProtection;
import androidx.core.view.insets.ProtectionLayout;
import java.util.Arrays;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EdgeToEdgeApi35 extends EdgeToEdgeApi30 {
    @Override // androidx.activity.EdgeToEdgeApi29, androidx.activity.EdgeToEdgeApi26
    public void setUp(SystemBarStyle systemBarStyle, SystemBarStyle systemBarStyle2, Window window, View view, boolean z, boolean z2) {
        window.setDecorFitsSystemWindows(false);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if ((attributes.flags & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 || attributes.width != -2 || attributes.height != -2) {
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            systemBarStyle.getClass();
            systemBarStyle2.getClass();
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.addView(new ProtectionLayout(viewGroup.getContext(), Arrays.asList(new ColorProtection(2, 0), new ColorProtection(1, 0), new ColorProtection(4, 0), new ColorProtection(8, 0))));
        }
        systemBarStyle2.getClass();
        window.setNavigationBarContrastEnforced(true);
        new SoftwareKeyboardControllerCompat(view);
        WindowInsetsController insetsController = window.getInsetsController();
        insetsController.setSystemBarsAppearance(!z ? 8 : 0, 8);
        insetsController.setSystemBarsAppearance(z2 ? 0 : 16, 16);
    }
}
