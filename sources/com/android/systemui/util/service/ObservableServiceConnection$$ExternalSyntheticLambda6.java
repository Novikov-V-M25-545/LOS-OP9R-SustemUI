package com.android.systemui.util.service;

import android.util.IndentingPrintWriter;
import com.android.systemui.util.DumpUtilsKt;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ObservableServiceConnection$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ObservableServiceConnection f$0;
    public /* synthetic */ IndentingPrintWriter f$1;

    public /* synthetic */ ObservableServiceConnection$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ObservableServiceConnection observableServiceConnection = this.f$0;
                IndentingPrintWriter indentingPrintWriter = this.f$1;
                indentingPrintWriter.println("mServiceIntent: " + observableServiceConnection.mServiceIntent);
                indentingPrintWriter.println("mLastDisconnectReason: " + observableServiceConnection.mLastDisconnectReason.orElse(-1));
                indentingPrintWriter.println("Callbacks:");
                ObservableServiceConnection$$ExternalSyntheticLambda6 observableServiceConnection$$ExternalSyntheticLambda6 = new ObservableServiceConnection$$ExternalSyntheticLambda6(1);
                observableServiceConnection$$ExternalSyntheticLambda6.f$0 = observableServiceConnection;
                observableServiceConnection$$ExternalSyntheticLambda6.f$1 = indentingPrintWriter;
                VarHandle.storeStoreFence();
                DumpUtilsKt.withIncreasedIndent(indentingPrintWriter, observableServiceConnection$$ExternalSyntheticLambda6);
                break;
            default:
                ObservableServiceConnection observableServiceConnection2 = this.f$0;
                IndentingPrintWriter indentingPrintWriter2 = this.f$1;
                ArrayList arrayList = observableServiceConnection2.mCallbacks;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    indentingPrintWriter2.println(((WeakReference) obj).get());
                }
                break;
        }
    }
}
