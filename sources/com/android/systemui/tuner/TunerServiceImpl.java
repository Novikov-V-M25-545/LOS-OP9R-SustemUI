package com.android.systemui.tuner;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.UserInfo;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.os.UserManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import com.android.internal.util.ArrayUtils;
import com.android.systemui.DejankUtils;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.leak.LeakDetector;
import com.android.systemui.util.leak.TrackedCollections;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TunerServiceImpl extends TunerService {
    public static final String[] RESET_EXCEPTION_LIST = {"sysui_qs_tiles", "double_tap_to_wake", "doze_always_on", "qs_media_resumption"};
    public final ContentResolver mContentResolver;
    public final Context mContext;
    public int mCurrentUser;
    public UserTracker.Callback mCurrentUserTracker;
    public final DemoModeController mDemoModeController;
    public final LeakDetector mLeakDetector;
    public final HashSet mTunables;
    public final ComponentName mTunerComponent;
    public UserTracker mUserTracker;
    public final Observer mObserver = new Observer();
    public final ArrayMap mListeningUris = new ArrayMap();
    public final ConcurrentHashMap mTunableLookup = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.android.systemui.tuner.TunerServiceImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ TunerServiceImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            TunerServiceImpl tunerServiceImpl = this.this$0;
            tunerServiceImpl.mCurrentUser = i;
            for (String str : tunerServiceImpl.mTunableLookup.keySet()) {
                String stringForUser = Settings.Secure.getStringForUser(tunerServiceImpl.mContentResolver, str, tunerServiceImpl.mCurrentUser);
                Iterator it = ((Set) tunerServiceImpl.mTunableLookup.get(str)).iterator();
                while (it.hasNext()) {
                    ((TunerService.Tunable) it.next()).onTuningChanged(str, stringForUser);
                }
            }
            Observer observer = tunerServiceImpl.mObserver;
            if (tunerServiceImpl.mListeningUris.size() == 0) {
                return;
            }
            tunerServiceImpl.mContentResolver.unregisterContentObserver(observer);
            Iterator it2 = tunerServiceImpl.mListeningUris.keySet().iterator();
            while (it2.hasNext()) {
                tunerServiceImpl.mContentResolver.registerContentObserver((Uri) it2.next(), false, observer, tunerServiceImpl.mCurrentUser);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Observer extends ContentObserver {
        public Observer() {
            super(new Handler(Looper.getMainLooper()));
        }

        public final void onChange(boolean z, Collection collection, int i, int i2) {
            if (i2 == ((UserTrackerImpl) TunerServiceImpl.this.mUserTracker).getUserId()) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Uri uri = (Uri) it.next();
                    TunerServiceImpl tunerServiceImpl = TunerServiceImpl.this;
                    String str = (String) tunerServiceImpl.mListeningUris.get(uri);
                    Set set = (Set) tunerServiceImpl.mTunableLookup.get(str);
                    if (set != null) {
                        String stringForUser = Settings.Secure.getStringForUser(tunerServiceImpl.mContentResolver, str, tunerServiceImpl.mCurrentUser);
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            ((TunerService.Tunable) it2.next()).onTuningChanged(str, stringForUser);
                        }
                    }
                }
            }
        }
    }

    public TunerServiceImpl(Context context, Handler handler, LeakDetector leakDetector, DemoModeController demoModeController, UserTracker userTracker) {
        String stringForUser;
        this.mTunables = LeakDetector.ENABLED ? new HashSet() : null;
        this.mContext = context;
        this.mContentResolver = context.getContentResolver();
        this.mLeakDetector = leakDetector;
        this.mDemoModeController = demoModeController;
        this.mUserTracker = userTracker;
        this.mTunerComponent = new ComponentName(context, (Class<?>) TunerActivity.class);
        Iterator it = UserManager.get(context).getUsers().iterator();
        while (it.hasNext()) {
            int identifier = ((UserInfo) it.next()).getUserHandle().getIdentifier();
            this.mCurrentUser = identifier;
            if (Settings.Secure.getIntForUser(this.mContentResolver, "sysui_tuner_version", 0, identifier) != 4) {
                int intForUser = Settings.Secure.getIntForUser(this.mContentResolver, "sysui_tuner_version", 0, this.mCurrentUser);
                if (intForUser < 1 && (stringForUser = Settings.Secure.getStringForUser(this.mContentResolver, "icon_blacklist", this.mCurrentUser)) != null) {
                    ArraySet iconHideList = StatusBarIconController.getIconHideList(this.mContext, stringForUser);
                    iconHideList.add("rotate");
                    iconHideList.add("headset");
                    Settings.Secure.putStringForUser(this.mContentResolver, "icon_blacklist", TextUtils.join(",", iconHideList), this.mCurrentUser);
                }
                if (intForUser < 2) {
                    ((UserTrackerImpl) this.mUserTracker).getUserContext().getPackageManager().setComponentEnabledSetting(this.mTunerComponent, 2, 1);
                }
                if (intForUser < 4) {
                    int i = this.mCurrentUser;
                    TunerServiceImpl$$ExternalSyntheticLambda1 tunerServiceImpl$$ExternalSyntheticLambda1 = new TunerServiceImpl$$ExternalSyntheticLambda1();
                    tunerServiceImpl$$ExternalSyntheticLambda1.f$0 = this;
                    tunerServiceImpl$$ExternalSyntheticLambda1.f$1 = i;
                    VarHandle.storeStoreFence();
                    handler.postDelayed(tunerServiceImpl$$ExternalSyntheticLambda1, 5000L);
                }
                Settings.Secure.putIntForUser(this.mContentResolver, "sysui_tuner_version", 4, this.mCurrentUser);
            }
        }
        this.mCurrentUser = ((UserTrackerImpl) this.mUserTracker).getUserId();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCurrentUserTracker = anonymousClass1;
        ((UserTrackerImpl) this.mUserTracker).addCallback(anonymousClass1, new HandlerExecutor(handler));
    }

    @Override // com.android.systemui.tuner.TunerService
    public final void addTunable(TunerService.Tunable tunable, String... strArr) {
        for (String str : strArr) {
            if (!this.mTunableLookup.containsKey(str)) {
                this.mTunableLookup.put(str, new ArraySet());
            }
            ((Set) this.mTunableLookup.get(str)).add(tunable);
            if (LeakDetector.ENABLED) {
                this.mTunables.add(tunable);
                HashSet hashSet = this.mTunables;
                TrackedCollections trackedCollections = this.mLeakDetector.mTrackedCollections;
                if (trackedCollections != null) {
                    trackedCollections.track(hashSet, "TunerService.mTunables");
                }
            }
            Uri uriFor = Settings.Secure.getUriFor(str);
            if (!this.mListeningUris.containsKey(uriFor)) {
                this.mListeningUris.put(uriFor, str);
                this.mContentResolver.registerContentObserver(uriFor, false, this.mObserver, this.mCurrentUser);
            }
            TunerServiceImpl$$ExternalSyntheticLambda0 tunerServiceImpl$$ExternalSyntheticLambda0 = new TunerServiceImpl$$ExternalSyntheticLambda0();
            tunerServiceImpl$$ExternalSyntheticLambda0.f$0 = this;
            tunerServiceImpl$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            tunable.onTuningChanged(str, (String) DejankUtils.whitelistIpcs(tunerServiceImpl$$ExternalSyntheticLambda0));
        }
    }

    public final void clearAllFromUser(int i) {
        DemoModeController demoModeController = this.mDemoModeController;
        GlobalSettings globalSettings = demoModeController.globalSettings;
        Settings.Global.putString(((GlobalSettingsImpl) globalSettings).mContentResolver, "sysui_tuner_demo_on", String.valueOf(0));
        GlobalSettings globalSettings2 = demoModeController.globalSettings;
        Settings.Global.putString(((GlobalSettingsImpl) globalSettings2).mContentResolver, "sysui_demo_allowed", String.valueOf(0));
        for (String str : this.mTunableLookup.keySet()) {
            if (!ArrayUtils.contains(RESET_EXCEPTION_LIST, str)) {
                Settings.Secure.putStringForUser(this.mContentResolver, str, null, i);
            }
        }
    }

    @Override // com.android.systemui.tuner.TunerService
    public final void removeTunable(TunerService.Tunable tunable) {
        Iterator it = this.mTunableLookup.values().iterator();
        while (it.hasNext()) {
            ((Set) it.next()).remove(tunable);
        }
        if (LeakDetector.ENABLED) {
            this.mTunables.remove(tunable);
        }
    }
}
