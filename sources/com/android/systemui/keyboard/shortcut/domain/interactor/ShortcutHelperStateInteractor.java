package com.android.systemui.keyboard.shortcut.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository;
import com.android.systemui.model.SysUiState;
import com.android.systemui.settings.DisplayTracker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperStateInteractor {
    public final CoroutineScope backgroundScope;
    public final DisplayTracker displayTracker;
    public final ShortcutHelperStateRepository repository;
    public final ReadonlyStateFlow state;
    public final SysUiState sysUiState;

    public ShortcutHelperStateInteractor(DisplayTracker displayTracker, CoroutineScope coroutineScope, SysUiState sysUiState, ShortcutHelperStateRepository shortcutHelperStateRepository) {
        this.displayTracker = displayTracker;
        this.backgroundScope = coroutineScope;
        this.sysUiState = sysUiState;
        this.repository = shortcutHelperStateRepository;
        this.state = shortcutHelperStateRepository.state;
    }

    public final void onViewClosed() {
        this.repository.hide();
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new ShortcutHelperStateInteractor$setSysUiStateFlagEnabled$1(this, false, null), 7);
    }
}
