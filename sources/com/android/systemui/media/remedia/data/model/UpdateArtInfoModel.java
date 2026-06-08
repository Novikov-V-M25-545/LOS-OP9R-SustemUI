package com.android.systemui.media.remedia.data.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UpdateArtInfoModel {
    public boolean isAppIconUpdated;
    public boolean isBackgroundUpdated;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateArtInfoModel)) {
            return false;
        }
        UpdateArtInfoModel updateArtInfoModel = (UpdateArtInfoModel) obj;
        return this.isBackgroundUpdated == updateArtInfoModel.isBackgroundUpdated && this.isAppIconUpdated == updateArtInfoModel.isAppIconUpdated;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isAppIconUpdated) + (Boolean.hashCode(this.isBackgroundUpdated) * 31);
    }

    public final String toString() {
        return "UpdateArtInfoModel(isBackgroundUpdated=" + this.isBackgroundUpdated + ", isAppIconUpdated=" + this.isAppIconUpdated + ")";
    }
}
