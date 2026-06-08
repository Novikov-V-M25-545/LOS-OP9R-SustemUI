package com.android.systemui.media.dialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputAdapterBase$OngoingSessionStatus extends Record {
    public final boolean host;

    public MediaOutputAdapterBase$OngoingSessionStatus(boolean z) {
        this.host = z;
    }

    @Override // java.lang.Record
    public final boolean equals(Object obj) {
        return (obj instanceof MediaOutputAdapterBase$OngoingSessionStatus) && this.host == ((MediaOutputAdapterBase$OngoingSessionStatus) obj).host;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return Boolean.hashCode(this.host);
    }

    @Override // java.lang.Record
    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.host)};
        String[] strArrSplit = "host".length() == 0 ? new String[0] : "host".split(";");
        StringBuilder sb = new StringBuilder();
        sb.append(MediaOutputAdapterBase$OngoingSessionStatus.class.getSimpleName());
        sb.append("[");
        for (int i = 0; i < strArrSplit.length; i++) {
            sb.append(strArrSplit[i]);
            sb.append("=");
            sb.append(objArr[i]);
            if (i != strArrSplit.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
