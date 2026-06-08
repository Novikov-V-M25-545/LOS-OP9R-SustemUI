package com.android.systemui.keyboard.stickykeys.data.repository;

import android.hardware.input.InputManager;
import com.android.systemui.keyboard.stickykeys.StickyKeysLogger;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StickyKeysRepositoryImpl implements StickyKeysRepository {
    public final InputManager inputManager;
    public final Flow settingEnabled;
    public final Flow stickyKeys;
    public final StickyKeysLogger stickyKeysLogger;

    public StickyKeysRepositoryImpl(InputManager inputManager, CoroutineDispatcher coroutineDispatcher, UserAwareSecureSettingsRepository userAwareSecureSettingsRepository, StickyKeysLogger stickyKeysLogger) {
        this.inputManager = inputManager;
        this.stickyKeysLogger = stickyKeysLogger;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new StickyKeysRepositoryImpl$stickyKeys$1(this, null));
        StickyKeysRepositoryImpl$special$$inlined$map$1 stickyKeysRepositoryImpl$special$$inlined$map$1 = new StickyKeysRepositoryImpl$special$$inlined$map$1();
        stickyKeysRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        stickyKeysRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stickyKeys = FlowKt.flowOn(FlowKt.onEach(stickyKeysRepositoryImpl$special$$inlined$map$1, new StickyKeysRepositoryImpl$stickyKeys$3(this, null)), coroutineDispatcher);
        this.settingEnabled = FlowKt.flowOn(FlowKt.onEach(userAwareSecureSettingsRepository.boolSetting("accessibility_sticky_keys", false), new StickyKeysRepositoryImpl$settingEnabled$1(this, null)), coroutineDispatcher);
    }
}
