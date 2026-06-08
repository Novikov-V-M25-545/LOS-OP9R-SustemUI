package androidx.activity;

import android.graphics.Color;
import android.view.View;
import androidx.activity.SystemBarStyle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class EdgeToEdge {
    public static EdgeToEdgeApi35 Impl;
    public static final int DefaultLightScrim = Color.argb(230, 255, 255, 255);
    public static final int DefaultDarkScrim = Color.argb(128, 27, 27, 27);

    public static void enable$default(ComponentActivity componentActivity) {
        SystemBarStyle systemBarStyleAuto$default = SystemBarStyle.Companion.auto$default(0, 0);
        SystemBarStyle systemBarStyleAuto$default2 = SystemBarStyle.Companion.auto$default(DefaultLightScrim, DefaultDarkScrim);
        View decorView = componentActivity.getWindow().getDecorView();
        boolean zBooleanValue = ((Boolean) systemBarStyleAuto$default.detectDarkMode.invoke(decorView.getResources())).booleanValue();
        boolean zBooleanValue2 = ((Boolean) systemBarStyleAuto$default2.detectDarkMode.invoke(decorView.getResources())).booleanValue();
        EdgeToEdgeApi35 edgeToEdgeApi35 = Impl;
        if (edgeToEdgeApi35 == null) {
            edgeToEdgeApi35 = new EdgeToEdgeApi35();
            Impl = edgeToEdgeApi35;
        }
        EdgeToEdgeApi35 edgeToEdgeApi352 = edgeToEdgeApi35;
        edgeToEdgeApi352.setUp(systemBarStyleAuto$default, systemBarStyleAuto$default2, componentActivity.getWindow(), decorView, zBooleanValue, zBooleanValue2);
        edgeToEdgeApi352.adjustLayoutInDisplayCutoutMode(componentActivity.getWindow());
    }
}
