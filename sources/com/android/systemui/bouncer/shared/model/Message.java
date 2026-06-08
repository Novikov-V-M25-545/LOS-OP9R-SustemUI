package com.android.systemui.bouncer.shared.model;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Message {
    public Map formatterArgs;
    public final String message;
    public final Integer messageResId;

    public Message(String str, Integer num, int i) {
        str = (i & 1) != 0 ? null : str;
        num = (i & 2) != 0 ? null : num;
        this.message = str;
        this.messageResId = num;
        this.formatterArgs = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Message)) {
            return false;
        }
        Message message = (Message) obj;
        return Intrinsics.areEqual(this.message, message.message) && Intrinsics.areEqual(this.messageResId, message.messageResId) && Intrinsics.areEqual(this.formatterArgs, message.formatterArgs);
    }

    public final int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.messageResId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 961;
        Map map = this.formatterArgs;
        return Boolean.hashCode(false) + ((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31);
    }

    public final String toString() {
        return "Message(message=" + this.message + ", messageResId=" + this.messageResId + ", colorState=null, formatterArgs=" + this.formatterArgs + ", animate=false)";
    }
}
