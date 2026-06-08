package com.android.systemui.user.ui.viewmodel;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserActionViewModel {
    public int iconResourceId;
    public UserSwitcherViewModel$$ExternalSyntheticLambda0 onClicked;
    public int textResourceId;
    public long viewKey;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserActionViewModel)) {
            return false;
        }
        UserActionViewModel userActionViewModel = (UserActionViewModel) obj;
        return this.viewKey == userActionViewModel.viewKey && this.iconResourceId == userActionViewModel.iconResourceId && this.textResourceId == userActionViewModel.textResourceId && this.onClicked.equals(userActionViewModel.onClicked);
    }

    public final int hashCode() {
        return this.onClicked.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.textResourceId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.iconResourceId, Long.hashCode(this.viewKey) * 31, 31), 31);
    }

    public final String toString() {
        return "UserActionViewModel(viewKey=" + this.viewKey + ", iconResourceId=" + this.iconResourceId + ", textResourceId=" + this.textResourceId + ", onClicked=" + this.onClicked + ")";
    }
}
