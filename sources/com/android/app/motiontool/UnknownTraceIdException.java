package com.android.app.motiontool;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UnknownTraceIdException extends Exception {
    private final int traceId;

    public UnknownTraceIdException(int i) {
        this.traceId = i;
    }

    public final int getTraceId() {
        return this.traceId;
    }
}
