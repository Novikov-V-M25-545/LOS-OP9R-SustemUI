package com.android.systemui.statusbar.featurepods.media.shared.model;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.controls.shared.model.MediaAction;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaControlChipModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Compose implements MediaControlChipModel {
        public Icon appIcon;
        public String appName;
        public MediaAction playOrPause;
        public CharSequence songName;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Compose)) {
                return false;
            }
            Compose compose = (Compose) obj;
            return Intrinsics.areEqual(this.appIcon, compose.appIcon) && Intrinsics.areEqual(this.appName, compose.appName) && Intrinsics.areEqual(this.songName, compose.songName) && Intrinsics.areEqual(this.playOrPause, compose.playOrPause);
        }

        @Override // com.android.systemui.statusbar.featurepods.media.shared.model.MediaControlChipModel
        public final String getAppName() {
            return this.appName;
        }

        @Override // com.android.systemui.statusbar.featurepods.media.shared.model.MediaControlChipModel
        public final MediaAction getPlayOrPause() {
            return this.playOrPause;
        }

        @Override // com.android.systemui.statusbar.featurepods.media.shared.model.MediaControlChipModel
        public final CharSequence getSongName() {
            return this.songName;
        }

        public final int hashCode() {
            int iHashCode = this.appIcon.hashCode() * 31;
            String str = this.appName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            CharSequence charSequence = this.songName;
            int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            MediaAction mediaAction = this.playOrPause;
            return iHashCode3 + (mediaAction != null ? mediaAction.hashCode() : 0);
        }

        public final String toString() {
            Icon icon = this.appIcon;
            String str = this.appName;
            CharSequence charSequence = this.songName;
            return "Compose(appIcon=" + icon + ", appName=" + str + ", songName=" + ((Object) charSequence) + ", playOrPause=" + this.playOrPause + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Legacy implements MediaControlChipModel {
        public android.graphics.drawable.Icon appIcon;
        public String appName;
        public MediaAction playOrPause;
        public CharSequence songName;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Legacy)) {
                return false;
            }
            Legacy legacy = (Legacy) obj;
            return Intrinsics.areEqual(this.appIcon, legacy.appIcon) && Intrinsics.areEqual(this.appName, legacy.appName) && Intrinsics.areEqual(this.songName, legacy.songName) && Intrinsics.areEqual(this.playOrPause, legacy.playOrPause);
        }

        @Override // com.android.systemui.statusbar.featurepods.media.shared.model.MediaControlChipModel
        public final String getAppName() {
            return this.appName;
        }

        @Override // com.android.systemui.statusbar.featurepods.media.shared.model.MediaControlChipModel
        public final MediaAction getPlayOrPause() {
            return this.playOrPause;
        }

        @Override // com.android.systemui.statusbar.featurepods.media.shared.model.MediaControlChipModel
        public final CharSequence getSongName() {
            return this.songName;
        }

        public final int hashCode() {
            android.graphics.drawable.Icon icon = this.appIcon;
            int iHashCode = (icon == null ? 0 : icon.hashCode()) * 31;
            String str = this.appName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            CharSequence charSequence = this.songName;
            int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            MediaAction mediaAction = this.playOrPause;
            return iHashCode3 + (mediaAction != null ? mediaAction.hashCode() : 0);
        }

        public final String toString() {
            android.graphics.drawable.Icon icon = this.appIcon;
            String str = this.appName;
            CharSequence charSequence = this.songName;
            return "Legacy(appIcon=" + icon + ", appName=" + str + ", songName=" + ((Object) charSequence) + ", playOrPause=" + this.playOrPause + ")";
        }
    }

    String getAppName();

    MediaAction getPlayOrPause();

    CharSequence getSongName();
}
