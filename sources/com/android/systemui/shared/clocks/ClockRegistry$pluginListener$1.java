package com.android.systemui.shared.clocks;

import android.content.Context;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginLifecycleManager;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMessageBuffers;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMetadata;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProviderPlugin;
import com.android.systemui.shared.clocks.ClockRegistry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ClockRegistry$pluginListener$1 implements PluginListener {
    public /* synthetic */ ClockRegistry this$0;

    @Override // com.android.systemui.plugins.PluginListener
    public final MessageBuffer getLogBuffer() {
        return this.this$0.logger.getBuffer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.android.systemui.shared.clocks.ClockRegistry$ClockInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3 */
    @Override // com.android.systemui.plugins.PluginListener
    public final boolean onPluginAttached(PluginLifecycleManager pluginLifecycleManager) {
        String string;
        ClockRegistry clockRegistry = this.this$0;
        Logger logger = clockRegistry.logger;
        List<ClockMetadata> list = (List) ClockRegistryKt.KNOWN_PLUGINS.get(pluginLifecycleManager.getPackageName());
        if (list == null) {
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, new ClockRegistry$$ExternalSyntheticLambda1(10), null);
            logMessageObtain.setStr1(pluginLifecycleManager.getPackageName());
            logger.getBuffer().commit(logMessageObtain);
            return true;
        }
        LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new ClockRegistry$$ExternalSyntheticLambda1(11), null);
        logMessageObtain2.setStr1(pluginLifecycleManager.getPackageName());
        logger.getBuffer().commit(logMessageObtain2);
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        boolean z = false;
        for (ClockMetadata clockMetadata : list) {
            String clockId = clockMetadata.getClockId();
            ConcurrentHashMap concurrentHashMap = clockRegistry.availableClocks;
            ?? clockInfo = new ClockRegistry.ClockInfo(clockMetadata, null, pluginLifecycleManager);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(clockId, clockInfo);
            if (objPutIfAbsent == null) {
                ref$BooleanRef.element = true;
                ClockRegistry.access$onConnected(clockRegistry, clockInfo);
            }
            if (objPutIfAbsent != null) {
                clockInfo = objPutIfAbsent;
            }
            ClockRegistry.ClockInfo clockInfo2 = (ClockRegistry.ClockInfo) clockInfo;
            PluginLifecycleManager pluginLifecycleManager2 = clockInfo2.manager;
            if (pluginLifecycleManager.equals(pluginLifecycleManager2)) {
                z = z || Intrinsics.areEqual(clockRegistry.getCurrentClockId(), clockMetadata.getClockId());
                clockInfo2.provider = null;
            } else {
                LogMessage logMessageObtain3 = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new ClockRegistry$$ExternalSyntheticLambda1(12), null);
                logMessageObtain3.setStr1(clockId);
                if (pluginLifecycleManager2 == null || (string = pluginLifecycleManager2.toString()) == null) {
                    ClockProvider clockProvider = clockInfo2.provider;
                    string = clockProvider != null ? clockProvider.toString() : null;
                }
                logMessageObtain3.setStr2(string);
                logMessageObtain3.setStr3(pluginLifecycleManager.toString());
                logger.getBuffer().commit(logMessageObtain3);
            }
        }
        if (ref$BooleanRef.element) {
            ClockRegistry.access$triggerOnAvailableClocksChanged(clockRegistry);
        }
        clockRegistry.verifyLoadedProviders();
        return z;
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginDetached(PluginLifecycleManager pluginLifecycleManager) {
        int i;
        ArrayList arrayList = new ArrayList();
        ClockRegistry clockRegistry = this.this$0;
        Iterator it = clockRegistry.availableClocks.entrySet().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (Intrinsics.areEqual(((ClockRegistry.ClockInfo) entry.getValue()).manager, pluginLifecycleManager)) {
                arrayList.add(entry.getValue());
                i = 1;
            }
            if (i == 1) {
                it.remove();
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ClockRegistry.ClockInfo clockInfo = (ClockRegistry.ClockInfo) obj;
            boolean zAreEqual = Intrinsics.areEqual(clockRegistry.getCurrentClockId(), clockInfo.metadata.getClockId());
            Logger logger = clockRegistry.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), zAreEqual ? LogLevel.INFO : LogLevel.DEBUG, new ClockRegistry$$ExternalSyntheticLambda1(3), null);
            logMessageObtain.setStr1(clockInfo.metadata.getClockId());
            logMessageObtain.setStr2(String.valueOf(clockInfo.manager));
            logMessageObtain.setBool1(zAreEqual);
            logger.getBuffer().commit(logMessageObtain);
        }
        if (arrayList.size() > 0) {
            ClockRegistry.access$triggerOnAvailableClocksChanged(clockRegistry);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.android.systemui.shared.clocks.ClockRegistry$ClockInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginLoaded(Plugin plugin, Context context, PluginLifecycleManager pluginLifecycleManager) {
        String string;
        ClockProviderPlugin clockProviderPlugin = (ClockProviderPlugin) plugin;
        ClockRegistry clockRegistry = this.this$0;
        ClockMessageBuffers clockMessageBuffers = clockRegistry.clockBuffers;
        Logger logger = clockRegistry.logger;
        clockProviderPlugin.initialize(clockMessageBuffers);
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        for (ClockMetadata clockMetadata : clockProviderPlugin.getClocks()) {
            String clockId = clockMetadata.getClockId();
            ConcurrentHashMap concurrentHashMap = clockRegistry.availableClocks;
            ?? clockInfo = new ClockRegistry.ClockInfo(clockMetadata, clockProviderPlugin, pluginLifecycleManager);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(clockId, clockInfo);
            if (objPutIfAbsent == null) {
                ref$BooleanRef.element = true;
                ClockRegistry.access$onConnected(clockRegistry, clockInfo);
            }
            if (objPutIfAbsent != null) {
                clockInfo = objPutIfAbsent;
            }
            ClockRegistry.ClockInfo clockInfo2 = (ClockRegistry.ClockInfo) clockInfo;
            ClockMetadata clockMetadata2 = clockInfo2.metadata;
            PluginLifecycleManager pluginLifecycleManager2 = clockInfo2.manager;
            String string2 = null;
            if (Intrinsics.areEqual(pluginLifecycleManager, pluginLifecycleManager2)) {
                String replacementTarget = clockMetadata.getReplacementTarget();
                if (replacementTarget != null) {
                    clockRegistry.replacementMap.put(clockId, replacementTarget);
                }
                clockInfo2.provider = clockProviderPlugin;
                boolean zAreEqual = Intrinsics.areEqual(clockRegistry.getCurrentClockId(), clockMetadata2.getClockId());
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), zAreEqual ? LogLevel.INFO : LogLevel.DEBUG, new ClockRegistry$$ExternalSyntheticLambda1(6), null);
                logMessageObtain.setStr1(clockMetadata2.getClockId());
                logMessageObtain.setStr2(String.valueOf(pluginLifecycleManager2));
                logMessageObtain.setBool1(zAreEqual);
                logger.getBuffer().commit(logMessageObtain);
                if (zAreEqual) {
                    clockRegistry.triggerOnCurrentClockChanged();
                }
            } else {
                LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new ClockRegistry$$ExternalSyntheticLambda1(9), null);
                logMessageObtain2.setStr1(clockId);
                if (pluginLifecycleManager2 == null || (string = pluginLifecycleManager2.toString()) == null) {
                    ClockProvider clockProvider = clockInfo2.provider;
                    if (clockProvider != null) {
                        string2 = clockProvider.toString();
                    }
                } else {
                    string2 = string;
                }
                logMessageObtain2.setStr2(string2);
                logMessageObtain2.setStr3(pluginLifecycleManager.toString());
                logger.getBuffer().commit(logMessageObtain2);
                pluginLifecycleManager.unloadPlugin();
            }
        }
        if (ref$BooleanRef.element) {
            ClockRegistry.access$triggerOnAvailableClocksChanged(clockRegistry);
        }
        clockRegistry.verifyLoadedProviders();
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginUnloaded(Plugin plugin, PluginLifecycleManager pluginLifecycleManager) {
        ClockProvider clockProvider;
        PluginLifecycleManager pluginLifecycleManager2;
        String string;
        ClockRegistry clockRegistry = this.this$0;
        Iterator it = ((ClockProviderPlugin) plugin).getClocks().iterator();
        while (it.hasNext()) {
            String clockId = ((ClockMetadata) it.next()).getClockId();
            ConcurrentHashMap concurrentHashMap = clockRegistry.availableClocks;
            Logger logger = clockRegistry.logger;
            ClockRegistry.ClockInfo clockInfo = (ClockRegistry.ClockInfo) concurrentHashMap.get(clockId);
            String string2 = null;
            if (Intrinsics.areEqual(clockInfo != null ? clockInfo.manager : null, pluginLifecycleManager)) {
                clockInfo.provider = null;
                ClockMetadata clockMetadata = clockInfo.metadata;
                boolean zAreEqual = Intrinsics.areEqual(clockRegistry.getCurrentClockId(), clockMetadata.getClockId());
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), zAreEqual ? LogLevel.WARNING : LogLevel.DEBUG, new ClockRegistry$$ExternalSyntheticLambda1(4), null);
                logMessageObtain.setStr1(clockMetadata.getClockId());
                logMessageObtain.setStr2(String.valueOf(clockInfo.manager));
                logMessageObtain.setBool1(zAreEqual);
                logger.getBuffer().commit(logMessageObtain);
                if (zAreEqual) {
                    clockRegistry.triggerOnCurrentClockChanged();
                }
            } else {
                LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new ClockRegistry$$ExternalSyntheticLambda1(8), null);
                logMessageObtain2.setStr1(clockId);
                if (clockInfo != null && (pluginLifecycleManager2 = clockInfo.manager) != null && (string = pluginLifecycleManager2.toString()) != null) {
                    string2 = string;
                } else if (clockInfo != null && (clockProvider = clockInfo.provider) != null) {
                    string2 = clockProvider.toString();
                }
                logMessageObtain2.setStr2(string2);
                logMessageObtain2.setStr3(pluginLifecycleManager.toString());
                logger.getBuffer().commit(logMessageObtain2);
            }
        }
        clockRegistry.verifyLoadedProviders();
    }
}
