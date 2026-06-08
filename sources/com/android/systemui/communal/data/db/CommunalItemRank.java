package com.android.systemui.communal.data.db;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalItemRank {
    public final int rank;
    public final long uid;

    public CommunalItemRank(int i, long j) {
        this.uid = j;
        this.rank = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommunalItemRank)) {
            return false;
        }
        CommunalItemRank communalItemRank = (CommunalItemRank) obj;
        return this.uid == communalItemRank.uid && this.rank == communalItemRank.rank;
    }

    public final int hashCode() {
        return Integer.hashCode(this.rank) + (Long.hashCode(this.uid) * 31);
    }

    public final String toString() {
        return "CommunalItemRank(uid=" + this.uid + ", rank=" + this.rank + ")";
    }
}
