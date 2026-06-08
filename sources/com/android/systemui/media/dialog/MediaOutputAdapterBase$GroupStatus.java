package com.android.systemui.media.dialog;

import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputAdapterBase$GroupStatus extends Record {
    public final Boolean deselectable;
    public final Boolean selected;

    public MediaOutputAdapterBase$GroupStatus(Boolean bool, Boolean bool2) {
        this.selected = bool;
        this.deselectable = bool2;
    }

    @Override // java.lang.Record
    public final boolean equals(Object obj) {
        if (!(obj instanceof MediaOutputAdapterBase$GroupStatus)) {
            return false;
        }
        MediaOutputAdapterBase$GroupStatus mediaOutputAdapterBase$GroupStatus = (MediaOutputAdapterBase$GroupStatus) obj;
        return Objects.equals(this.selected, mediaOutputAdapterBase$GroupStatus.selected) && Objects.equals(this.deselectable, mediaOutputAdapterBase$GroupStatus.deselectable);
    }

    @Override // java.lang.Record
    public final int hashCode() {
        Boolean bool = this.selected;
        Boolean bool2 = this.deselectable;
        return Objects.hashCode(bool2) + (Objects.hashCode(bool) * 31);
    }

    @Override // java.lang.Record
    public final String toString() {
        Object[] objArr = {this.selected, this.deselectable};
        String[] strArrSplit = "selected;deselectable".length() == 0 ? new String[0] : "selected;deselectable".split(";");
        StringBuilder sb = new StringBuilder();
        sb.append(MediaOutputAdapterBase$GroupStatus.class.getSimpleName());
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
