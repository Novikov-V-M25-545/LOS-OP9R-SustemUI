package com.android.systemui.keyboard.shortcut.data.repository;

import android.hardware.input.InputManager;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperInputDeviceRepository {
    public ReadonlyStateFlow activeInputDevice;
    public CoroutineContext bgCoroutineContext;
    public InputManager inputManager;
}
