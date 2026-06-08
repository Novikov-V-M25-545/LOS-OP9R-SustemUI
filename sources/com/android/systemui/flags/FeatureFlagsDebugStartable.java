package com.android.systemui.flags;

import android.content.Intent;
import android.content.IntentFilter;
import android.provider.DeviceConfig;
import com.android.systemui.CoreStartable;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.broadcast.BroadcastSender$$ExternalSyntheticLambda1;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.InitializationChecker;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.concurrent.Executor;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FeatureFlagsDebugStartable implements CoreStartable {
    public final BroadcastSender broadcastSender;
    public final CommandRegistry commandRegistry;
    public final FeatureFlagsClassicDebug featureFlags;
    public final FlagCommand flagCommand;
    public final InitializationChecker initializationChecker;

    /* JADX INFO: renamed from: com.android.systemui.flags.FeatureFlagsDebugStartable$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Dumpable {
        public /* synthetic */ FeatureFlagsDebugStartable this$0;

        @Override // com.android.systemui.Dumpable
        public final void dump(PrintWriter printWriter, String[] strArr) {
            this.this$0.featureFlags.dump(printWriter, strArr);
        }
    }

    public FeatureFlagsDebugStartable(DumpManager dumpManager, CommandRegistry commandRegistry, FlagCommand flagCommand, FeatureFlagsClassicDebug featureFlagsClassicDebug, BroadcastSender broadcastSender, InitializationChecker initializationChecker) {
        this.commandRegistry = commandRegistry;
        this.flagCommand = flagCommand;
        this.featureFlags = featureFlagsClassicDebug;
        this.broadcastSender = broadcastSender;
        this.initializationChecker = initializationChecker;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        dumpManager.registerCriticalDumpable("SysUIFlags", anonymousClass1);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        FeatureFlagsClassicDebug featureFlagsClassicDebug = this.featureFlags;
        FlagManager flagManager = featureFlagsClassicDebug.mFlagManager;
        FeatureFlagsClassicDebug$$ExternalSyntheticLambda7 featureFlagsClassicDebug$$ExternalSyntheticLambda7 = new FeatureFlagsClassicDebug$$ExternalSyntheticLambda7(0);
        featureFlagsClassicDebug$$ExternalSyntheticLambda7.f$0 = featureFlagsClassicDebug;
        VarHandle.storeStoreFence();
        flagManager.onSettingsChangedAction = featureFlagsClassicDebug$$ExternalSyntheticLambda7;
        FeatureFlagsClassicDebug$$ExternalSyntheticLambda7 featureFlagsClassicDebug$$ExternalSyntheticLambda72 = new FeatureFlagsClassicDebug$$ExternalSyntheticLambda7(1);
        featureFlagsClassicDebug$$ExternalSyntheticLambda72.f$0 = featureFlagsClassicDebug;
        VarHandle.storeStoreFence();
        flagManager.clearCacheAction = featureFlagsClassicDebug$$ExternalSyntheticLambda72;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.android.systemui.action.SET_FLAG");
        intentFilter.addAction("com.android.systemui.action.GET_FLAGS");
        featureFlagsClassicDebug.mContext.registerReceiver(featureFlagsClassicDebug.mReceiver, intentFilter, null, null, 2);
        ((UserTrackerImpl) featureFlagsClassicDebug.mUserTracker).addCallback(featureFlagsClassicDebug.mUserChangedCallback, featureFlagsClassicDebug.mMainExecutor);
        ServerFlagReaderImpl serverFlagReaderImpl = featureFlagsClassicDebug.mServerFlagReader;
        Collection collectionValues = featureFlagsClassicDebug.mAllFlags.values();
        FeatureFlagsClassicDebug.AnonymousClass1 anonymousClass1 = featureFlagsClassicDebug.mOnPropertiesChanged;
        if (serverFlagReaderImpl.listeners.isEmpty()) {
            DeviceConfigProxy deviceConfigProxy = serverFlagReaderImpl.deviceConfig;
            Executor executor = serverFlagReaderImpl.executor;
            ServerFlagReaderImpl$onPropertiesChangedListener$1 serverFlagReaderImpl$onPropertiesChangedListener$1 = serverFlagReaderImpl.onPropertiesChangedListener;
            deviceConfigProxy.getClass();
            DeviceConfig.addOnPropertiesChangedListener("systemui", executor, serverFlagReaderImpl$onPropertiesChangedListener$1);
        }
        serverFlagReaderImpl.listeners.add(new Pair(anonymousClass1, collectionValues));
        FeatureFlagsDebugStartable$$ExternalSyntheticLambda0 featureFlagsDebugStartable$$ExternalSyntheticLambda0 = new FeatureFlagsDebugStartable$$ExternalSyntheticLambda0();
        featureFlagsDebugStartable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.commandRegistry.registerCommand("flag", featureFlagsDebugStartable$$ExternalSyntheticLambda0);
        if (this.initializationChecker.initializeComponents()) {
            Intent intent = new Intent("com.android.systemui.STARTED");
            BroadcastSender broadcastSender = this.broadcastSender;
            broadcastSender.getClass();
            String strValueOf = String.valueOf(intent);
            BroadcastSender$$ExternalSyntheticLambda1 broadcastSender$$ExternalSyntheticLambda1 = new BroadcastSender$$ExternalSyntheticLambda1(2);
            broadcastSender$$ExternalSyntheticLambda1.f$0 = broadcastSender;
            broadcastSender$$ExternalSyntheticLambda1.f$1 = intent;
            VarHandle.storeStoreFence();
            broadcastSender.sendInBackground(strValueOf, broadcastSender$$ExternalSyntheticLambda1);
        }
    }
}
