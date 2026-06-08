package com.android.systemui.flags;

import android.provider.DeviceConfig;
import android.util.Log;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ServerFlagReaderImpl$onPropertiesChangedListener$1 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ ServerFlagReaderImpl this$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        if (this.this$0.isTestHarness) {
            Log.w("ServerFlagReader", "Ignore server flag changes in Test Harness mode.");
            return;
        }
        if (Intrinsics.areEqual(properties.getNamespace(), "systemui")) {
            for (Pair pair : this.this$0.listeners) {
                FeatureFlagsClassicDebug.AnonymousClass1 anonymousClass1 = (FeatureFlagsClassicDebug.AnonymousClass1) pair.component1();
                Collection<Flag> collection = (Collection) pair.component2();
                Iterator it = properties.getKeyset().iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        for (Flag flag : collection) {
                            if (Intrinsics.areEqual(str, flag.getName())) {
                                String string = properties.getString(str, (String) null);
                                FeatureFlagsClassicDebug featureFlagsClassicDebug = anonymousClass1.this$0;
                                i = 0;
                                int i = 0;
                                if (featureFlagsClassicDebug.mBooleanFlagCache.containsKey(flag.getName())) {
                                    if (((Boolean) featureFlagsClassicDebug.mBooleanFlagCache.get(flag.getName())).booleanValue() != (string != null ? Boolean.parseBoolean(string) : false)) {
                                        featureFlagsClassicDebug.mRestarter.restartSystemUI("Server flag change: " + flag.getNamespace() + "." + flag.getName());
                                    }
                                } else if (featureFlagsClassicDebug.mStringFlagCache.containsKey(flag.getName())) {
                                    if (!((String) featureFlagsClassicDebug.mStringFlagCache.get(flag.getName())).equals(string)) {
                                        featureFlagsClassicDebug.mRestarter.restartSystemUI("Server flag change: " + flag.getNamespace() + "." + flag.getName());
                                    }
                                } else if (featureFlagsClassicDebug.mIntFlagCache.containsKey(flag.getName())) {
                                    if (string != null) {
                                        try {
                                            i = Integer.parseInt(string);
                                        } catch (NumberFormatException unused) {
                                        }
                                    }
                                    if (((Integer) featureFlagsClassicDebug.mIntFlagCache.get(flag.getName())).intValue() != i) {
                                        featureFlagsClassicDebug.mRestarter.restartSystemUI("Server flag change: " + flag.getNamespace() + "." + flag.getName());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
