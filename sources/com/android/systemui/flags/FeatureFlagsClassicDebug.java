package com.android.systemui.flags;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.SystemProperties;
import android.util.Log;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FeatureFlagsClassicDebug implements FeatureFlags {
    public final Map mAllFlags;
    public Context mContext;
    public final FlagManager mFlagManager;
    public final GlobalSettings mGlobalSettings;
    public final Executor mMainExecutor;
    public final AnonymousClass1 mOnPropertiesChanged;
    public final AnonymousClass3 mReceiver;
    public final Resources mResources;
    public final ConditionalRestarter mRestarter;
    public final ServerFlagReaderImpl mServerFlagReader;
    public final SystemPropertiesHelper mSystemProperties;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final Map mBooleanFlagCache = new ConcurrentHashMap();
    public final Map mStringFlagCache = new ConcurrentHashMap();
    public final Map mIntFlagCache = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.android.systemui.flags.FeatureFlagsClassicDebug$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ FeatureFlagsClassicDebug this$0;
    }

    /* JADX INFO: renamed from: com.android.systemui.flags.FeatureFlagsClassicDebug$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ FeatureFlagsClassicDebug this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            FeatureFlagsClassicDebug featureFlagsClassicDebug = this.this$0;
            featureFlagsClassicDebug.mContext.unregisterReceiver(featureFlagsClassicDebug.mReceiver);
            featureFlagsClassicDebug.mContext = context;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.android.systemui.action.SET_FLAG");
            intentFilter.addAction("com.android.systemui.action.GET_FLAGS");
            featureFlagsClassicDebug.mContext.registerReceiver(featureFlagsClassicDebug.mReceiver, intentFilter, null, null, 2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.android.systemui.flags.FeatureFlagsClassicDebug$3] */
    public FeatureFlagsClassicDebug(FlagManager flagManager, Context context, GlobalSettings globalSettings, SystemPropertiesHelper systemPropertiesHelper, Resources resources, ServerFlagReaderImpl serverFlagReaderImpl, Map map, ConditionalRestarter conditionalRestarter, UserTracker userTracker, Executor executor) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnPropertiesChanged = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass2;
        this.mReceiver = new BroadcastReceiver() { // from class: com.android.systemui.flags.FeatureFlagsClassicDebug.3
            /* JADX WARN: Removed duplicated region for block: B:63:0x012a A[PHI: r8
  0x012a: PHI (r8v13 boolean) = (r8v7 boolean), (r8v9 boolean), (r8v15 boolean) binds: [B:80:0x0173, B:71:0x014e, B:61:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:86:0x0199  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x01a7  */
            @Override // android.content.BroadcastReceiver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onReceive(android.content.Context r14, android.content.Intent r15) {
                /*
                    Method dump skipped, instruction units count: 463
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flags.FeatureFlagsClassicDebug.AnonymousClass3.onReceive(android.content.Context, android.content.Intent):void");
            }
        };
        this.mFlagManager = flagManager;
        this.mContext = ((UserTrackerImpl) userTracker).createCurrentUserContext(context);
        this.mGlobalSettings = globalSettings;
        this.mResources = resources;
        this.mSystemProperties = systemPropertiesHelper;
        this.mServerFlagReader = serverFlagReaderImpl;
        this.mAllFlags = map;
        this.mRestarter = conditionalRestarter;
        this.mUserTracker = userTracker;
        this.mMainExecutor = executor;
    }

    @Override // android.util.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("can override: true");
        printWriter.println("teamfood: false");
        printWriter.println("booleans: " + this.mBooleanFlagCache.size());
        printWriter.println("example_flag: false");
        printWriter.println("example_shared_flag: false");
        TreeMap treeMap = new TreeMap(this.mBooleanFlagCache);
        FeatureFlagsClassicDebug$$ExternalSyntheticLambda2 featureFlagsClassicDebug$$ExternalSyntheticLambda2 = new FeatureFlagsClassicDebug$$ExternalSyntheticLambda2(0);
        featureFlagsClassicDebug$$ExternalSyntheticLambda2.f$0 = printWriter;
        VarHandle.storeStoreFence();
        treeMap.forEach(featureFlagsClassicDebug$$ExternalSyntheticLambda2);
        printWriter.println("Strings: " + this.mStringFlagCache.size());
        TreeMap treeMap2 = new TreeMap(this.mStringFlagCache);
        FeatureFlagsClassicDebug$$ExternalSyntheticLambda2 featureFlagsClassicDebug$$ExternalSyntheticLambda22 = new FeatureFlagsClassicDebug$$ExternalSyntheticLambda2(1);
        featureFlagsClassicDebug$$ExternalSyntheticLambda22.f$0 = printWriter;
        VarHandle.storeStoreFence();
        treeMap2.forEach(featureFlagsClassicDebug$$ExternalSyntheticLambda22);
        printWriter.println("Integers: " + this.mIntFlagCache.size());
        TreeMap treeMap3 = new TreeMap(this.mIntFlagCache);
        FeatureFlagsClassicDebug$$ExternalSyntheticLambda2 featureFlagsClassicDebug$$ExternalSyntheticLambda23 = new FeatureFlagsClassicDebug$$ExternalSyntheticLambda2(2);
        featureFlagsClassicDebug$$ExternalSyntheticLambda23.f$0 = printWriter;
        VarHandle.storeStoreFence();
        treeMap3.forEach(featureFlagsClassicDebug$$ExternalSyntheticLambda23);
    }

    public final void eraseFlag(Flag flag) {
        if (flag instanceof SysPropBooleanFlag) {
            SystemPropertiesHelper systemPropertiesHelper = this.mSystemProperties;
            String str = ((SysPropBooleanFlag) flag).name;
            systemPropertiesHelper.getClass();
            SystemProperties.set(str, "");
            FeatureFlagsClassicDebug$$ExternalSyntheticLambda5 featureFlagsClassicDebug$$ExternalSyntheticLambda5 = new FeatureFlagsClassicDebug$$ExternalSyntheticLambda5(0);
            featureFlagsClassicDebug$$ExternalSyntheticLambda5.f$0 = this;
            featureFlagsClassicDebug$$ExternalSyntheticLambda5.f$1 = flag;
            VarHandle.storeStoreFence();
            this.mFlagManager.dispatchListenersAndMaybeRestart(featureFlagsClassicDebug$$ExternalSyntheticLambda5);
            return;
        }
        String name = flag.getName();
        eraseInternal(name);
        this.mBooleanFlagCache.remove(name);
        this.mStringFlagCache.remove(name);
        FeatureFlagsClassicDebug$$ExternalSyntheticLambda5 featureFlagsClassicDebug$$ExternalSyntheticLambda52 = new FeatureFlagsClassicDebug$$ExternalSyntheticLambda5(1);
        featureFlagsClassicDebug$$ExternalSyntheticLambda52.f$0 = this;
        featureFlagsClassicDebug$$ExternalSyntheticLambda52.f$1 = name;
        VarHandle.storeStoreFence();
        this.mFlagManager.dispatchListenersAndMaybeRestart(featureFlagsClassicDebug$$ExternalSyntheticLambda52);
    }

    public final void eraseInternal(String str) {
        GlobalSettings globalSettings = this.mGlobalSettings;
        this.mFlagManager.getClass();
        ((GlobalSettingsImpl) globalSettings).putString("systemui/flags/" + str, "");
        Log.i("SysUIFlags", "Erase name " + str);
    }

    public final boolean isEnabled(ResourceBooleanFlag resourceBooleanFlag) {
        String str = resourceBooleanFlag.name;
        Boolean boolValueOf = (Boolean) this.mBooleanFlagCache.get(str);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(readBooleanFlagInternal(resourceBooleanFlag, this.mResources.getBoolean(resourceBooleanFlag.resourceId)));
            this.mBooleanFlagCache.put(str, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }

    public final boolean isEnabledInternal(BooleanFlag booleanFlag) {
        String name = booleanFlag.getName();
        Boolean boolValueOf = (Boolean) this.mBooleanFlagCache.get(name);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(readBooleanFlagInternal(booleanFlag, booleanFlag.f23default));
            this.mBooleanFlagCache.put(name, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean readBooleanFlagInternal(com.android.systemui.flags.Flag r6, boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = r6.getName()
            com.android.systemui.flags.BooleanFlagSerializer r1 = com.android.systemui.flags.BooleanFlagSerializer.INSTANCE
            com.android.systemui.flags.FlagManager r2 = r5.mFlagManager     // Catch: java.lang.Exception -> Ld
            java.lang.Object r0 = r2.readFlagValue(r0, r1)     // Catch: java.lang.Exception -> Ld
            goto L11
        Ld:
            r5.eraseInternal(r0)
            r0 = 0
        L11:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            com.android.systemui.flags.ServerFlagReaderImpl r1 = r5.mServerFlagReader
            java.lang.String r2 = r6.getNamespace()
            java.lang.String r3 = r6.getName()
            r1.getClass()
            boolean r4 = kotlin.text.StringsKt.isBlank(r2)
            if (r4 != 0) goto L38
            boolean r4 = kotlin.text.StringsKt.isBlank(r3)
            if (r4 != 0) goto L38
            com.android.systemui.util.DeviceConfigProxy r1 = r1.deviceConfig
            r1.getClass()
            java.lang.String r1 = android.provider.DeviceConfig.getProperty(r2, r3)
            if (r1 == 0) goto L38
            goto L43
        L38:
            if (r7 != 0) goto L43
            if (r0 != 0) goto L43
            boolean r1 = r6.getTeamfood()
            if (r1 == 0) goto L43
            goto L6b
        L43:
            if (r0 != 0) goto L6d
            com.android.systemui.flags.ServerFlagReaderImpl r5 = r5.mServerFlagReader
            java.lang.String r0 = r6.getNamespace()
            java.lang.String r6 = r6.getName()
            r5.getClass()
            boolean r1 = kotlin.text.StringsKt.isBlank(r0)
            if (r1 != 0) goto L6b
            boolean r1 = kotlin.text.StringsKt.isBlank(r6)
            if (r1 != 0) goto L6b
            com.android.systemui.util.DeviceConfigProxy r5 = r5.deviceConfig
            r5.getClass()
            boolean r5 = android.provider.DeviceConfig.getBoolean(r0, r6, r7)
            if (r5 == 0) goto L6b
            r5 = 1
            return r5
        L6b:
            r5 = 0
            return r5
        L6d:
            boolean r5 = r0.booleanValue()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flags.FeatureFlagsClassicDebug.readBooleanFlagInternal(com.android.systemui.flags.Flag, boolean):boolean");
    }

    public final void restartSystemUI(String str, boolean z) {
        if (z) {
            Log.i("SysUIFlags", "SystemUI Restart Suppressed");
        } else {
            this.mRestarter.restartSystemUI(str);
        }
    }

    public final void setBooleanFlagInternal(Flag flag, boolean z) {
        if (flag instanceof BooleanFlag) {
            setFlagValue(flag.getName(), Boolean.valueOf(z), BooleanFlagSerializer.INSTANCE);
            return;
        }
        if (flag instanceof ResourceBooleanFlag) {
            setFlagValue(((ResourceBooleanFlag) flag).name, Boolean.valueOf(z), BooleanFlagSerializer.INSTANCE);
            return;
        }
        if (!(flag instanceof SysPropBooleanFlag)) {
            throw new IllegalArgumentException("Unknown flag type");
        }
        SystemPropertiesHelper systemPropertiesHelper = this.mSystemProperties;
        String str = ((SysPropBooleanFlag) flag).name;
        systemPropertiesHelper.getClass();
        SystemProperties.set(str, z ? "1" : "0");
        FeatureFlagsClassicDebug$$ExternalSyntheticLambda0 featureFlagsClassicDebug$$ExternalSyntheticLambda0 = new FeatureFlagsClassicDebug$$ExternalSyntheticLambda0();
        featureFlagsClassicDebug$$ExternalSyntheticLambda0.f$0 = this;
        featureFlagsClassicDebug$$ExternalSyntheticLambda0.f$1 = flag;
        featureFlagsClassicDebug$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        this.mFlagManager.dispatchListenersAndMaybeRestart(featureFlagsClassicDebug$$ExternalSyntheticLambda0);
    }

    public final void setFlagValue(String str, Object obj, FlagSerializer flagSerializer) {
        Object flagValue;
        Objects.requireNonNull(obj, "Cannot set a null value");
        String string = null;
        try {
            flagValue = this.mFlagManager.readFlagValue(str, flagSerializer);
        } catch (Exception unused) {
            eraseInternal(str);
            flagValue = null;
        }
        if (Objects.equals(flagValue, obj)) {
            Log.i("SysUIFlags", "Flag \"" + str + "\" is already " + obj);
            return;
        }
        flagSerializer.getClass();
        try {
            JSONObject jSONObjectPut = new JSONObject().put("type", flagSerializer.type);
            Function3 function3 = flagSerializer.setter;
            jSONObjectPut.getClass();
            function3.invoke(jSONObjectPut, "value", obj);
            string = jSONObjectPut.toString();
        } catch (JSONException e) {
            Log.w("FlagSerializer", "write error", e);
        }
        if (string == null) {
            Log.w("SysUIFlags", "Failed to set flag " + str + " to " + obj);
        } else {
            GlobalSettings globalSettings = this.mGlobalSettings;
            this.mFlagManager.getClass();
            ((GlobalSettingsImpl) globalSettings).putString("systemui/flags/" + str, string);
        }
        Log.i("SysUIFlags", "Set flag \"" + str + "\" to " + obj);
        this.mBooleanFlagCache.remove(str);
        this.mStringFlagCache.remove(str);
        FlagManager flagManager = this.mFlagManager;
        FeatureFlagsClassicDebug$$ExternalSyntheticLambda1 featureFlagsClassicDebug$$ExternalSyntheticLambda1 = new FeatureFlagsClassicDebug$$ExternalSyntheticLambda1();
        featureFlagsClassicDebug$$ExternalSyntheticLambda1.f$0 = this;
        featureFlagsClassicDebug$$ExternalSyntheticLambda1.f$1 = str;
        featureFlagsClassicDebug$$ExternalSyntheticLambda1.f$2 = obj;
        VarHandle.storeStoreFence();
        flagManager.dispatchListenersAndMaybeRestart(featureFlagsClassicDebug$$ExternalSyntheticLambda1);
    }

    public final boolean isEnabled(SysPropBooleanFlag sysPropBooleanFlag) {
        String str = sysPropBooleanFlag.name;
        Boolean boolValueOf = (Boolean) this.mBooleanFlagCache.get(str);
        if (boolValueOf == null) {
            SystemPropertiesHelper systemPropertiesHelper = this.mSystemProperties;
            String str2 = sysPropBooleanFlag.name;
            boolean booleanFlagInternal = readBooleanFlagInternal(sysPropBooleanFlag, sysPropBooleanFlag.f26default);
            systemPropertiesHelper.getClass();
            boolValueOf = Boolean.valueOf(readBooleanFlagInternal(sysPropBooleanFlag, SystemProperties.getBoolean(str2, booleanFlagInternal)));
            this.mBooleanFlagCache.put(str, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }
}
