package com.android.systemui.kairos.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivationResult {
    public final NodeConnection connection;
    public final boolean needsEval;

    public ActivationResult(NodeConnection nodeConnection, boolean z) {
        this.connection = nodeConnection;
        this.needsEval = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivationResult)) {
            return false;
        }
        ActivationResult activationResult = (ActivationResult) obj;
        return Intrinsics.areEqual(this.connection, activationResult.connection) && this.needsEval == activationResult.needsEval;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.needsEval) + (this.connection.hashCode() * 31);
    }

    public final String toString() {
        return "ActivationResult(connection=" + this.connection + ", needsEval=" + this.needsEval + ")";
    }
}
