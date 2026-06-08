package com.android.systemui.plugins.keyguard.ui.clocks;

import android.view.View;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ClockFaceController {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void updateTheme(ClockFaceController clockFaceController, Function1 function1) {
            ThemeConfig themeConfig = (ThemeConfig) function1.invoke(clockFaceController.getTheme());
            if (!Intrinsics.areEqual(clockFaceController.getTheme(), themeConfig) || themeConfig.getSeedColor() == null) {
                clockFaceController.getEvents().onThemeChanged(themeConfig);
                clockFaceController.setTheme(themeConfig);
            }
        }
    }

    ClockAnimations getAnimations();

    ClockFaceConfig getConfig();

    ClockFaceEvents getEvents();

    ClockFaceLayout getLayout();

    ThemeConfig getTheme();

    View getView();

    void setTheme(ThemeConfig themeConfig);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultImpls {
        @Deprecated
        public static /* synthetic */ void getView$annotations() {
        }
    }
}
