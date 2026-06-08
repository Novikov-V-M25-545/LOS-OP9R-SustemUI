package com.android.systemui.recordissue;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import com.android.systemui.settings.UserContextProvider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TraceurConnection extends UserAwareConnection {
    public Looper bgLooper;
    public List onBound;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Provider {
        public final Looper bgLooper;
        public final UserContextProvider userContextProvider;

        public Provider(UserContextProvider userContextProvider, Looper looper) {
            this.userContextProvider = userContextProvider;
            this.bgLooper = looper;
        }

        public final TraceurConnection create() {
            Looper looper = this.bgLooper;
            TraceurConnection traceurConnection = new TraceurConnection(this.userContextProvider, new Intent().setClassName("com.android.traceur", "com.android.traceur.BindableTraceService"));
            traceurConnection.bgLooper = looper;
            traceurConnection.onBound = new CopyOnWriteArrayList(new ArrayList());
            VarHandle.storeStoreFence();
            return traceurConnection;
        }
    }

    public static Object sendMessage$default(TraceurConnection traceurConnection, int i, Bundle bundle, Messenger messenger, int i2) {
        if ((i2 & 2) != 0) {
            bundle = new Bundle();
        }
        if ((i2 & 4) != 0) {
            messenger = null;
        }
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            Messenger messenger2 = traceurConnection.binder;
            if (messenger2 != null) {
                messenger2.send(messageObtain);
                return Unit.INSTANCE;
            }
            List list = traceurConnection.onBound;
            TraceurConnection$sendMessage$1 traceurConnection$sendMessage$1 = new TraceurConnection$sendMessage$1();
            traceurConnection$sendMessage$1.this$0 = traceurConnection;
            traceurConnection$sendMessage$1.$msg = messageObtain;
            VarHandle.storeStoreFence();
            return Boolean.valueOf(((CopyOnWriteArrayList) list).add(traceurConnection$sendMessage$1));
        } catch (Exception e) {
            return Integer.valueOf(Log.e("TraceurConnection", "failed to notify Traceur", e));
        }
    }

    @Override // com.android.systemui.recordissue.UserAwareConnection, android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        super.onServiceConnected(componentName, iBinder);
        Iterator it = this.onBound.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((CopyOnWriteArrayList) this.onBound).clear();
    }
}
