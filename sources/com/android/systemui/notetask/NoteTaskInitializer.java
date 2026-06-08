package com.android.systemui.notetask;

import android.app.role.RoleManager;
import android.hardware.input.InputManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.settings.UserTracker;
import java.util.Optional;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskInitializer {
    public Executor backgroundExecutor;
    public NoteTaskInitializer$callbacks$1 callbacks;
    public NoteTaskController controller;
    public InputManager inputManager;
    public boolean isEnabled;
    public KeyguardUpdateMonitor keyguardUpdateMonitor;
    public Optional optionalBubbles;
    public RoleManager roleManager;
    public UserTracker userTracker;
}
