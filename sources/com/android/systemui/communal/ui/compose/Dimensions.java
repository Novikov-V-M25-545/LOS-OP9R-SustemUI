package com.android.systemui.communal.ui.compose;

import android.content.Context;
import android.content.res.Configuration;
import android.view.IWindowManager;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.communal.util.DensityUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Dimensions {
    public static final PaddingValuesImpl ButtonPadding;
    public static final float IconSize;
    public static final float SlideOffsetY;
    public Configuration config;
    public Context context;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        /* JADX INFO: renamed from: getItemSpacing-D9Ej5fM, reason: not valid java name */
        public static float m954getItemSpacingD9Ej5fM() {
            IWindowManager iWindowManager = DensityUtils.windowManagerService;
            return DensityUtils.Companion.m960getAdjustedDpu2uoSUM(32);
        }
    }

    static {
        float fM739constructorimpl = Dp.m739constructorimpl(0);
        IWindowManager iWindowManager = DensityUtils.windowManagerService;
        float fM960getAdjustedDpu2uoSUM = DensityUtils.Companion.m960getAdjustedDpu2uoSUM(24);
        ButtonPadding = new PaddingValuesImpl(fM960getAdjustedDpu2uoSUM, fM739constructorimpl, fM960getAdjustedDpu2uoSUM, fM739constructorimpl);
        IconSize = DensityUtils.Companion.m960getAdjustedDpu2uoSUM(40);
        SlideOffsetY = DensityUtils.Companion.m960getAdjustedDpu2uoSUM(30);
    }
}
