package com.android.systemui.flags;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.util.IndentingPrintWriter;
import android.util.Log;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.util.DumpUtilsKt;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlagDependencies implements CoreStartable {
    public List allDependencies;
    public FlagDependenciesNotifier handler;
    public List unmetDependencies;
    public List workingDependencies = new ArrayList();

    public FlagDependencies(FlagDependenciesNotifier flagDependenciesNotifier) {
        this.handler = flagDependenciesNotifier;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.allDependencies = emptyList;
        this.unmetDependencies = emptyList;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        List list = this.allDependencies;
        indentingPrintWriterAsIndenting.append("allDependencies").append((CharSequence) ": ").println(list.size());
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                indentingPrintWriterAsIndenting.println(it.next());
            }
            indentingPrintWriterAsIndenting.decreaseIndent();
            List list2 = this.unmetDependencies;
            indentingPrintWriterAsIndenting.append("unmetDependencies").append((CharSequence) ": ").println(list2.size());
            indentingPrintWriterAsIndenting.increaseIndent();
            try {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    indentingPrintWriterAsIndenting.println(it2.next());
                }
            } finally {
            }
        } finally {
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() throws IOException {
        FlagDependenciesNotifier flagDependenciesNotifier = this.handler;
        flagDependenciesNotifier.getClass();
        this.handler.getClass();
        List list = this.workingDependencies;
        FlagDependenciesBase$Dependency flagDependenciesBase$Dependency = new FlagDependenciesBase$Dependency();
        flagDependenciesBase$Dependency.alphaName = "com.android.server.notification.cross_app_polite_notifications";
        flagDependenciesBase$Dependency.alphaEnabled = true;
        flagDependenciesBase$Dependency.betaName = "com.android.server.notification.polite_notifications";
        flagDependenciesBase$Dependency.isMet = true;
        VarHandle.storeStoreFence();
        list.add(flagDependenciesBase$Dependency);
        List list2 = this.workingDependencies;
        FlagDependenciesBase$Dependency flagDependenciesBase$Dependency2 = new FlagDependenciesBase$Dependency();
        flagDependenciesBase$Dependency2.alphaName = "com.android.server.notification.vibrate_while_unlocked";
        flagDependenciesBase$Dependency2.alphaEnabled = false;
        flagDependenciesBase$Dependency2.betaName = "com.android.server.notification.polite_notifications";
        flagDependenciesBase$Dependency2.isMet = true;
        VarHandle.storeStoreFence();
        list2.add(flagDependenciesBase$Dependency2);
        List list3 = this.workingDependencies;
        FlagDependenciesBase$Dependency flagDependenciesBase$Dependency3 = new FlagDependenciesBase$Dependency();
        flagDependenciesBase$Dependency3.alphaName = "com.android.server.notification.notification_minimalism";
        flagDependenciesBase$Dependency3.alphaEnabled = true;
        flagDependenciesBase$Dependency3.betaName = "com.android.systemui.notification_avalanche_throttle_hun";
        flagDependenciesBase$Dependency3.isMet = true;
        VarHandle.storeStoreFence();
        list3.add(flagDependenciesBase$Dependency3);
        this.allDependencies = CollectionsKt.toList(this.workingDependencies);
        List list4 = this.workingDependencies;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list4) {
            if (!((FlagDependenciesBase$Dependency) obj).isMet) {
                arrayList.add(obj);
            }
        }
        this.unmetDependencies = arrayList;
        this.workingDependencies.clear();
        flagDependenciesNotifier.notifManager.cancel("FlagDependenciesNotifier", 0);
        if (this.unmetDependencies.isEmpty()) {
            return;
        }
        List list5 = this.unmetDependencies;
        String strM = SubMenuBuilder$$ExternalSyntheticOutline0.m(list5.size(), "Invalid flag dependencies: ");
        String strJoinToString$default = CollectionsKt.joinToString$default(list5, "\n", null, null, new FlagDependenciesNotifier$$ExternalSyntheticLambda0(), 30);
        Log.e("FlagDependencies", strM + ":\n" + strJoinToString$default);
        NotificationChannel notificationChannel = new NotificationChannel("FLAGS", "Flags", 3);
        Notification notificationBuild = new Notification.Builder(flagDependenciesNotifier.context, notificationChannel.getId()).setSmallIcon(R.drawable.stat_sys_battery_charge_anim3).setContentTitle(strM).setContentText(strJoinToString$default).setStyle(new Notification.BigTextStyle().bigText(strJoinToString$default)).setVisibility(1).build();
        flagDependenciesNotifier.notifManager.createNotificationChannel(notificationChannel);
        flagDependenciesNotifier.notifManager.notify("FlagDependenciesNotifier", 0, notificationBuild);
    }
}
