package com.android.systemui.statusbar.connectivity.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.telephony.SubscriptionInfo;
import android.view.ContextThemeWrapper;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.connectivity.NetworkControllerImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileContextProvider implements Dumpable, DemoMode {
    public static final Companion Companion = null;
    public Integer demoMcc;
    public Integer demoMnc;
    public final DemoModeController demoModeController;
    public final Map subscriptions = new LinkedHashMap();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    public MobileContextProvider(NetworkControllerImpl networkControllerImpl, DumpManager dumpManager, DemoModeController demoModeController) {
        this.demoModeController = demoModeController;
        MobileContextProvider$signalCallback$1 mobileContextProvider$signalCallback$1 = new MobileContextProvider$signalCallback$1();
        mobileContextProvider$signalCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        networkControllerImpl.addCallback(mobileContextProvider$signalCallback$1);
        dumpManager.registerDumpable(this);
        demoModeController.addCallback((DemoMode) this);
    }

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        return Collections.singletonList("network");
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(Bundle bundle, String str) {
        String string = bundle.getString("mccmnc");
        if (string == null) {
            return;
        }
        if (string.length() == 5 || string.length() == 6) {
            this.demoMcc = Integer.valueOf(Integer.parseInt(string.subSequence(0, 3).toString()));
            this.demoMnc = Integer.valueOf(Integer.parseInt(string.subSequence(3, string.length()).toString()));
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Subscriptions below will be inflated with a configuration context with MCC/MNC overrides");
        for (Map.Entry entry : this.subscriptions.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            SubscriptionInfo subscriptionInfo = (SubscriptionInfo) entry.getValue();
            int mcc = subscriptionInfo.getMcc();
            int mnc = subscriptionInfo.getMnc();
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(iIntValue, mcc, "  Subscription with subId(", ") with MCC/MNC(", "/");
            sbM.append(mnc);
            sbM.append(")");
            printWriter.println(sbM.toString());
        }
        Object obj = this.demoMcc;
        if (obj == null) {
            obj = "(none)";
        }
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  MCC override: ", obj, printWriter);
        Integer num = this.demoMnc;
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  MNC override: ", num != null ? num : "(none)", printWriter);
    }

    public final Context getMobileContextForSub(int i, Context context) {
        if (this.demoModeController.isInDemoMode) {
            Integer num = this.demoMcc;
            int iIntValue = num != null ? num.intValue() : 0;
            Integer num2 = this.demoMnc;
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            Configuration configuration = new Configuration();
            configuration.mcc = iIntValue;
            configuration.mnc = iIntValue2;
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, context.getTheme());
            contextThemeWrapper.applyOverrideConfiguration(configuration);
            return contextThemeWrapper;
        }
        SubscriptionInfo subscriptionInfo = (SubscriptionInfo) this.subscriptions.get(Integer.valueOf(i));
        if (subscriptionInfo == null) {
            return context;
        }
        int mcc = subscriptionInfo.getMcc();
        int mnc = subscriptionInfo.getMnc();
        Configuration configuration2 = new Configuration();
        configuration2.mcc = mcc;
        configuration2.mnc = mnc;
        ContextThemeWrapper contextThemeWrapper2 = new ContextThemeWrapper(context, context.getTheme());
        contextThemeWrapper2.applyOverrideConfiguration(configuration2);
        return contextThemeWrapper2;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        this.demoMcc = null;
        this.demoMnc = null;
    }
}
