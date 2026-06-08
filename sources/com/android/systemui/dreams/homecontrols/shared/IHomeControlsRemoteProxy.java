package com.android.systemui.dreams.homecontrols.shared;

import android.os.IInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface IHomeControlsRemoteProxy extends IInterface {
    void registerListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener);

    void unregisterListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener);
}
