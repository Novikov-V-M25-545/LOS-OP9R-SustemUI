package com.android.systemui.user.ui.viewmodel;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.ui.drawable.CircularDrawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserViewModel {
    public float alpha;
    public CircularDrawable image;
    public boolean isSelectionMarkerVisible;
    public Text name;
    public UserSwitcherViewModel$$ExternalSyntheticLambda0 onClicked;
    public int viewKey;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserViewModel)) {
            return false;
        }
        UserViewModel userViewModel = (UserViewModel) obj;
        return this.viewKey == userViewModel.viewKey && Intrinsics.areEqual(this.name, userViewModel.name) && this.image.equals(userViewModel.image) && this.isSelectionMarkerVisible == userViewModel.isSelectionMarkerVisible && Float.compare(this.alpha, userViewModel.alpha) == 0 && Intrinsics.areEqual(this.onClicked, userViewModel.onClicked);
    }

    public final int hashCode() {
        int iM = FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((this.image.hashCode() + ((this.name.hashCode() + (Integer.hashCode(this.viewKey) * 31)) * 31)) * 31, 31, this.isSelectionMarkerVisible), this.alpha, 31);
        UserSwitcherViewModel$$ExternalSyntheticLambda0 userSwitcherViewModel$$ExternalSyntheticLambda0 = this.onClicked;
        return iM + (userSwitcherViewModel$$ExternalSyntheticLambda0 == null ? 0 : userSwitcherViewModel$$ExternalSyntheticLambda0.hashCode());
    }

    public final String toString() {
        return "UserViewModel(viewKey=" + this.viewKey + ", name=" + this.name + ", image=" + this.image + ", isSelectionMarkerVisible=" + this.isSelectionMarkerVisible + ", alpha=" + this.alpha + ", onClicked=" + this.onClicked + ")";
    }
}
