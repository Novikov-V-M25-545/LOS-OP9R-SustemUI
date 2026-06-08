package com.android.systemui.keyboard.shortcut.data.repository;

import android.hardware.input.InputManager;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppLaunchDataRepository {
    public final InputManager inputManager;
    public final ShortcutCategoriesUtils shortcutCategoriesUtils;
    public final ReadonlyStateFlow shortcutCommandToAppLaunchDataMap;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShortcutCommandKey {
        public final List keys;

        public ShortcutCommandKey(ShortcutCommand shortcutCommand) {
            this.keys = CollectionsKt.sortedWith(shortcutCommand.keys, new AppLaunchDataRepository$ShortcutCommandKey$special$$inlined$sortedBy$1());
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ShortcutCommandKey) && Intrinsics.areEqual(this.keys, ((ShortcutCommandKey) obj).keys);
        }

        public final int hashCode() {
            return this.keys.hashCode();
        }

        public final String toString() {
            return "ShortcutCommandKey(keys=" + this.keys + ")";
        }
    }

    public AppLaunchDataRepository(InputManager inputManager, CoroutineScope coroutineScope, ShortcutCategoriesUtils shortcutCategoriesUtils, ShortcutHelperInputDeviceRepository shortcutHelperInputDeviceRepository) {
        this.inputManager = inputManager;
        this.shortcutCategoriesUtils = shortcutCategoriesUtils;
        ReadonlyStateFlow readonlyStateFlow = shortcutHelperInputDeviceRepository.activeInputDevice;
        AppLaunchDataRepository$special$$inlined$map$1 appLaunchDataRepository$special$$inlined$map$1 = new AppLaunchDataRepository$special$$inlined$map$1();
        appLaunchDataRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        appLaunchDataRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.shortcutCommandToAppLaunchDataMap = FlowKt.stateIn(appLaunchDataRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.Eagerly, MapsKt.emptyMap());
    }
}
