package com.android.systemui.communal.util;

import android.view.IWindowManager;
import android.view.WindowManagerGlobal;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DensityUtils {
    public static final IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        /* JADX INFO: renamed from: getAdjustedDp-u2uoSUM, reason: not valid java name */
        public static float m960getAdjustedDpu2uoSUM(int i) {
            return Dp.m739constructorimpl((DensityUtils.windowManagerService != null ? r0.getInitialDisplayDensity(0) / r0.getBaseDisplayDensity(0) : 1.0f) * Dp.m739constructorimpl(i));
        }
    }
}
