package com.android.keyguard.dagger;

import android.app.UserSwitchObserver;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.os.Vibrator;
import android.view.LayoutInflater;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogcatOnlyMessageBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMessageBuffers;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMetadata;
import com.android.systemui.shared.clocks.ClockRegistry;
import com.android.systemui.shared.clocks.ClockRegistry$pluginListener$1;
import com.android.systemui.shared.clocks.DefaultClockProvider;
import com.android.systemui.shared.clocks.DefaultClockProvider$$ExternalSyntheticLambda0;
import com.android.systemui.util.ThreadAssert;
import com.android.wm.shell.R;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ClockRegistryModule_GetClockRegistryFactory implements Provider {
    /* JADX WARN: Type inference failed for: r4v10, types: [com.android.systemui.shared.clocks.ClockRegistry$userSwitchObserver$1] */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.android.systemui.shared.clocks.ClockRegistry$settingObserver$1] */
    public static ClockRegistry getClockRegistry(Context context, PluginManager pluginManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, Resources resources, LayoutInflater layoutInflater, ClockMessageBuffers clockMessageBuffers, Vibrator vibrator) {
        DefaultClockProvider$$ExternalSyntheticLambda0 defaultClockProvider$$ExternalSyntheticLambda0 = new DefaultClockProvider$$ExternalSyntheticLambda0(1);
        DefaultClockProvider defaultClockProvider = new DefaultClockProvider();
        defaultClockProvider.layoutInflater = layoutInflater;
        defaultClockProvider.resources = resources;
        defaultClockProvider.vibrator = vibrator;
        defaultClockProvider.timeKeeperFactory = defaultClockProvider$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        String string = context.getString(R.string.lockscreen_clock_id_fallback);
        ThreadAssert threadAssert = new ThreadAssert();
        final ClockRegistry clockRegistry = new ClockRegistry();
        clockRegistry.context = context;
        clockRegistry.pluginManager = pluginManager;
        clockRegistry.scope = coroutineScope;
        clockRegistry.mainDispatcher = coroutineDispatcher;
        clockRegistry.bgDispatcher = coroutineDispatcher2;
        clockRegistry.fallbackClockId = string;
        clockRegistry.clockBuffers = clockMessageBuffers;
        clockRegistry.f57assert = threadAssert;
        String strM = TextUndoManager$$ExternalSyntheticOutline0.m(Reflection.getOrCreateKotlinClass(ClockRegistry.class).getSimpleName(), " (System)");
        clockRegistry.TAG = strM;
        MessageBuffer infraMessageBuffer = clockMessageBuffers.getInfraMessageBuffer();
        if (infraMessageBuffer == null) {
            infraMessageBuffer = new LogcatOnlyMessageBuffer(LogLevel.DEBUG);
        }
        clockRegistry.logger = new Logger(infraMessageBuffer, strM);
        clockRegistry.replacementMap = new ConcurrentHashMap();
        clockRegistry.availableClocks = new ConcurrentHashMap();
        clockRegistry.clockChangeListeners = new ArrayList();
        clockRegistry.settingObserver = new ContentObserver() { // from class: com.android.systemui.shared.clocks.ClockRegistry$settingObserver$1
            {
                super(null);
            }

            public final void onChange(boolean z, Collection collection, int i, int i2) {
                ClockRegistry clockRegistry2 = clockRegistry;
                BuildersKt.launch$default(clockRegistry2.scope, clockRegistry2.bgDispatcher, null, new ClockRegistry$settingObserver$1$onChange$1(clockRegistry2, null), 2);
            }
        };
        ClockRegistry$pluginListener$1 clockRegistry$pluginListener$1 = new ClockRegistry$pluginListener$1();
        clockRegistry$pluginListener$1.this$0 = clockRegistry;
        VarHandle.storeStoreFence();
        clockRegistry.pluginListener = clockRegistry$pluginListener$1;
        clockRegistry.userSwitchObserver = new UserSwitchObserver() { // from class: com.android.systemui.shared.clocks.ClockRegistry$userSwitchObserver$1
            public final void onUserSwitchComplete(int i) {
                ClockRegistry clockRegistry2 = clockRegistry;
                BuildersKt.launch$default(clockRegistry2.scope, clockRegistry2.bgDispatcher, null, new ClockRegistry$userSwitchObserver$1$onUserSwitchComplete$1(clockRegistry2, null), 2);
            }
        };
        clockRegistry.isClockChanged = new AtomicBoolean(false);
        clockRegistry.isClockListChanged = new AtomicBoolean(false);
        defaultClockProvider.messageBuffers = clockMessageBuffers;
        for (ClockMetadata clockMetadata : defaultClockProvider.getClocks()) {
            clockRegistry.availableClocks.put(clockMetadata.getClockId(), new ClockRegistry.ClockInfo(clockMetadata, defaultClockProvider, null));
            String replacementTarget = clockMetadata.getReplacementTarget();
            if (replacementTarget != null) {
                clockRegistry.replacementMap.put(clockMetadata.getClockId(), replacementTarget);
            }
        }
        if (clockRegistry.availableClocks.containsKey("DEFAULT")) {
            clockRegistry.isQueued = new AtomicBoolean(false);
            VarHandle.storeStoreFence();
            clockRegistry.registerListeners();
            return clockRegistry;
        }
        throw new IllegalArgumentException(defaultClockProvider + " did not register clock at DEFAULT");
    }
}
