package com.android.systemui.controls;

import android.content.ComponentName;
import android.graphics.drawable.Icon;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ControlInterface {
    ComponentName getComponent();

    String getControlId();

    Icon getCustomIcon();

    int getDeviceType();

    boolean getFavorite();

    default boolean getRemoved() {
        return false;
    }

    CharSequence getSubtitle();

    CharSequence getTitle();
}
