package com.android.systemui.statusbar;

import android.util.IndentingPrintWriter;
import android.util.Pair;
import com.android.systemui.statusbar.notification.collection.RemoteInputEntryAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RemoteInputController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RemoteInputController f$0;
    public /* synthetic */ IndentingPrintWriter f$1;

    public /* synthetic */ RemoteInputController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                RemoteInputController remoteInputController = this.f$0;
                IndentingPrintWriter indentingPrintWriter = this.f$1;
                ArrayList arrayList = remoteInputController.mOpen;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    RemoteInputEntryAdapter remoteInputEntryAdapter = (RemoteInputEntryAdapter) ((WeakReference) ((Pair) obj).first).get();
                    indentingPrintWriter.println(remoteInputEntryAdapter == null ? "???" : remoteInputEntryAdapter.entry.key);
                }
                break;
            default:
                RemoteInputController remoteInputController2 = this.f$0;
                IndentingPrintWriter indentingPrintWriter2 = this.f$1;
                Iterator it = remoteInputController2.mSpinning.keySet().iterator();
                while (it.hasNext()) {
                    indentingPrintWriter2.println((String) it.next());
                }
                break;
        }
    }
}
