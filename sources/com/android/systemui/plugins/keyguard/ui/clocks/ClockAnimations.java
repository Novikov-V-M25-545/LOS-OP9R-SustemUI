package com.android.systemui.plugins.keyguard.ui.clocks;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ClockAnimations {
    void charge();

    void doze(float f);

    void enter();

    void fold(float f);

    void onFidgetTap(float f, float f2);

    void onFontAxesChanged(ClockAxisStyle clockAxisStyle);

    void onPickerCarouselSwiping(float f);

    void onPositionAnimated(ClockPositionAnimationArgs clockPositionAnimationArgs);
}
