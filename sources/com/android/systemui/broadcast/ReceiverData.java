package com.android.systemui.broadcast;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.os.UserHandle;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ReceiverData {
    public Executor executor;
    public IntentFilter filter;
    public String permission;
    public BroadcastReceiver receiver;
    public UserHandle user;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReceiverData)) {
            return false;
        }
        ReceiverData receiverData = (ReceiverData) obj;
        return Intrinsics.areEqual(this.receiver, receiverData.receiver) && Intrinsics.areEqual(this.filter, receiverData.filter) && Intrinsics.areEqual(this.executor, receiverData.executor) && Intrinsics.areEqual(this.user, receiverData.user) && Intrinsics.areEqual(this.permission, receiverData.permission);
    }

    public final int hashCode() {
        int iHashCode = (this.user.hashCode() + ((this.executor.hashCode() + ((this.filter.hashCode() + (this.receiver.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.permission;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        BroadcastReceiver broadcastReceiver = this.receiver;
        IntentFilter intentFilter = this.filter;
        Executor executor = this.executor;
        UserHandle userHandle = this.user;
        String str = this.permission;
        StringBuilder sb = new StringBuilder("ReceiverData(receiver=");
        sb.append(broadcastReceiver);
        sb.append(", filter=");
        sb.append(intentFilter);
        sb.append(", executor=");
        sb.append(executor);
        sb.append(", user=");
        sb.append(userHandle);
        sb.append(", permission=");
        return MediaType$$ExternalSyntheticOutline0.m(sb, str, ")");
    }
}
