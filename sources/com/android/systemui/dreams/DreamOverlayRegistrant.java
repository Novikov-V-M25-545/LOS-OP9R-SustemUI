package com.android.systemui.dreams;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.service.dreams.IDreamManager;
import android.util.Log;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.shared.condition.Monitor;
import com.android.systemui.util.condition.ConditionalCoreStartable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamOverlayRegistrant extends ConditionalCoreStartable {
    public static final boolean DEBUG = Log.isLoggable("DreamOverlayRegistrant", 3);
    public final Context context;
    public boolean currentRegisteredState;
    public final IDreamManager dreamManager;
    public final DreamLogger logger;
    public final ComponentName overlayServiceComponent;
    public final PackageManager packageManager;
    public final DreamOverlayRegistrant$receiver$1 receiver;

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.dreams.DreamOverlayRegistrant$receiver$1] */
    public DreamOverlayRegistrant(Context context, ComponentName componentName, Monitor monitor, PackageManager packageManager, IDreamManager iDreamManager, LogBuffer logBuffer) {
        super(monitor);
        this.context = context;
        this.overlayServiceComponent = componentName;
        this.packageManager = packageManager;
        this.dreamManager = iDreamManager;
        this.logger = new DreamLogger(logBuffer, "DreamOverlayRegistrant");
        this.receiver = new BroadcastReceiver() { // from class: com.android.systemui.dreams.DreamOverlayRegistrant$receiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (DreamOverlayRegistrant.DEBUG) {
                    Log.d("DreamOverlayRegistrant", "package changed receiver - onReceive");
                }
                this.this$0.registerOverlayService();
            }
        };
    }

    @Override // com.android.systemui.util.condition.ConditionalCoreStartable
    public final void onStart() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
        intentFilter.addDataSchemeSpecificPart(this.overlayServiceComponent.getPackageName(), 0);
        this.context.registerReceiver(this.receiver, intentFilter);
        registerOverlayService();
        if (this.packageManager.getServiceInfo(this.overlayServiceComponent, 640).enabled) {
            return;
        }
        if (this.packageManager.hasSystemFeature("android.hardware.type.automotive") || this.packageManager.hasSystemFeature("android.software.leanback") || this.packageManager.hasSystemFeature("android.software.leanback_only")) {
            if (DEBUG) {
                Log.d("DreamOverlayRegistrant", "unsupported platform");
            }
        } else {
            if (this.packageManager.getComponentEnabledSetting(this.overlayServiceComponent) != 0) {
                return;
            }
            this.packageManager.setComponentEnabledSetting(this.overlayServiceComponent, 1, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void registerOverlayService() {
        /*
            r7 = this;
            java.lang.String r0 = "DreamOverlayRegistrant"
            java.lang.String r1 = "registering dream overlay service:"
            java.lang.String r2 = "trying to find component:"
            r3 = 0
            android.content.ComponentName r4 = r7.overlayServiceComponent     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            r5.<init>(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            r5.append(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            java.lang.String r2 = r5.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            android.util.Log.d(r0, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            android.content.pm.PackageManager r2 = r7.packageManager     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            android.content.ComponentName r4 = r7.overlayServiceComponent     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            int r2 = r2.getComponentEnabledSetting(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            r4 = 2
            if (r2 != r4) goto L26
            goto L47
        L26:
            android.content.pm.PackageManager r2 = r7.packageManager     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            android.content.ComponentName r4 = r7.overlayServiceComponent     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            r5 = 640(0x280, float:8.97E-43)
            android.content.pm.ServiceInfo r2 = r2.getServiceInfo(r4, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            boolean r2 = r2.enabled     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            r4 = 1
            if (r2 == 0) goto L37
        L35:
            r3 = r4
            goto L47
        L37:
            android.content.pm.PackageManager r2 = r7.packageManager     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            android.content.ComponentName r5 = r7.overlayServiceComponent     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            int r2 = r2.getComponentEnabledSetting(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            if (r2 != r4) goto L47
            goto L35
        L42:
            java.lang.String r2 = "could not find dream overlay service"
            android.util.Log.e(r0, r2)
        L47:
            boolean r2 = r7.currentRegisteredState
            if (r2 != r3) goto L4c
            goto Laf
        L4c:
            r7.currentRegisteredState = r3
            boolean r2 = com.android.systemui.dreams.DreamOverlayRegistrant.DEBUG     // Catch: android.os.RemoteException -> L63
            if (r2 == 0) goto L6a
            if (r3 == 0) goto L65
            android.content.ComponentName r2 = r7.overlayServiceComponent     // Catch: android.os.RemoteException -> L63
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: android.os.RemoteException -> L63
            r3.<init>(r1)     // Catch: android.os.RemoteException -> L63
            r3.append(r2)     // Catch: android.os.RemoteException -> L63
            java.lang.String r1 = r3.toString()     // Catch: android.os.RemoteException -> L63
            goto L67
        L63:
            r7 = move-exception
            goto L9e
        L65:
            java.lang.String r1 = "clearing dream overlay service"
        L67:
            android.util.Log.d(r0, r1)     // Catch: android.os.RemoteException -> L63
        L6a:
            android.service.dreams.IDreamManager r1 = r7.dreamManager     // Catch: android.os.RemoteException -> L63
            boolean r2 = r7.currentRegisteredState     // Catch: android.os.RemoteException -> L63
            r3 = 0
            if (r2 == 0) goto L74
            android.content.ComponentName r2 = r7.overlayServiceComponent     // Catch: android.os.RemoteException -> L63
            goto L75
        L74:
            r2 = r3
        L75:
            r1.registerDreamOverlayService(r2)     // Catch: android.os.RemoteException -> L63
            com.android.systemui.dreams.DreamLogger r1 = r7.logger     // Catch: android.os.RemoteException -> L63
            boolean r7 = r7.currentRegisteredState     // Catch: android.os.RemoteException -> L63
            r1.getClass()     // Catch: android.os.RemoteException -> L63
            com.android.systemui.dreams.DreamLogger$$ExternalSyntheticLambda0 r2 = new com.android.systemui.dreams.DreamLogger$$ExternalSyntheticLambda0     // Catch: android.os.RemoteException -> L63
            r4 = 4
            r2.<init>(r4)     // Catch: android.os.RemoteException -> L63
            com.android.systemui.log.core.LogLevel r4 = com.android.systemui.log.core.LogLevel.DEBUG     // Catch: android.os.RemoteException -> L63
            com.android.systemui.log.core.MessageBuffer r5 = r1.getBuffer()     // Catch: android.os.RemoteException -> L63
            java.lang.String r6 = r1.getTag()     // Catch: android.os.RemoteException -> L63
            com.android.systemui.log.core.LogMessage r2 = r5.obtain(r6, r4, r2, r3)     // Catch: android.os.RemoteException -> L63
            r2.setBool1(r7)     // Catch: android.os.RemoteException -> L63
            com.android.systemui.log.core.MessageBuffer r7 = r1.getBuffer()     // Catch: android.os.RemoteException -> L63
            r7.commit(r2)     // Catch: android.os.RemoteException -> L63
            goto Laf
        L9e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "could not register dream overlay service:"
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            android.util.Log.e(r0, r7)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dreams.DreamOverlayRegistrant.registerOverlayService():void");
    }
}
