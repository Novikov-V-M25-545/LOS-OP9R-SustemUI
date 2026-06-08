package com.android.systemui.fragments;

import android.content.res.Configuration;
import android.os.Handler;
import android.util.ArrayMap;
import android.util.Log;
import android.view.View;
import com.android.systemui.Dumpable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentService implements Dumpable {
    public final AnonymousClass1 mConfigurationListener;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass9 mFragmentHostManagerFactory;
    public final ArrayMap mHosts = new ArrayMap();
    public final ArrayMap mInjectionMap = new ArrayMap();
    public final Handler mHandler = new Handler();

    /* JADX INFO: renamed from: com.android.systemui.fragments.FragmentService$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ FragmentService this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            for (FragmentHostState fragmentHostState : this.this$0.mHosts.values()) {
                Handler handler = fragmentHostState.this$0.mHandler;
                FragmentService$FragmentHostState$$ExternalSyntheticLambda0 fragmentService$FragmentHostState$$ExternalSyntheticLambda0 = new FragmentService$FragmentHostState$$ExternalSyntheticLambda0();
                fragmentService$FragmentHostState$$ExternalSyntheticLambda0.f$0 = fragmentHostState;
                fragmentService$FragmentHostState$$ExternalSyntheticLambda0.f$1 = configuration;
                VarHandle.storeStoreFence();
                handler.post(fragmentService$FragmentHostState$$ExternalSyntheticLambda0);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FragmentHostState {
        public FragmentHostManager mFragmentHostManager;
        public /* synthetic */ FragmentService this$0;
    }

    public FragmentService(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass9 anonymousClass9, ConfigurationController configurationController, DumpManager dumpManager) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass1;
        this.mFragmentHostManagerFactory = anonymousClass9;
        configurationController.addCallback(anonymousClass1);
        dumpManager.registerNormalDumpable(this);
    }

    public final void addFragmentInstantiationProvider(Class cls, Provider provider) {
        String name = cls.getName();
        if (!this.mInjectionMap.containsKey(name)) {
            this.mInjectionMap.put(name, provider);
            return;
        }
        Log.w("FragmentService", "Fragment " + name + " is already provided by different Dagger component; Not adding method");
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Dumping fragments:");
        Iterator it = this.mHosts.values().iterator();
        while (it.hasNext()) {
            ((FragmentHostState) it.next()).mFragmentHostManager.mFragments.getFragmentManager().dump("  ", null, printWriter, strArr);
        }
    }

    public final FragmentHostManager getFragmentHostManager(View view) {
        View rootView = view.getRootView();
        FragmentHostState fragmentHostState = (FragmentHostState) this.mHosts.get(rootView);
        if (fragmentHostState == null) {
            fragmentHostState = new FragmentHostState();
            fragmentHostState.this$0 = this;
            fragmentHostState.mFragmentHostManager = this.mFragmentHostManagerFactory.create(rootView);
            VarHandle.storeStoreFence();
            this.mHosts.put(rootView, fragmentHostState);
        }
        return fragmentHostState.mFragmentHostManager;
    }
}
