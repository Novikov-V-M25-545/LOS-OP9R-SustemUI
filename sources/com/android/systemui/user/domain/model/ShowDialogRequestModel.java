package com.android.systemui.user.domain.model;

import android.content.Context;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.Expandable;
import com.android.systemui.user.ui.dialog.DialogShowerImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShowDialogRequestModel {
    public final DialogShowerImpl dialogShower;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShowExitGuestDialog extends ShowDialogRequestModel {
        public final DialogShowerImpl dialogShower;
        public final int guestUserId;
        public final boolean isGuestEphemeral;
        public final boolean isKeyguardShowing;
        public final FunctionReferenceImpl onExitGuestUser;
        public final int targetUserId;

        /* JADX WARN: Multi-variable type inference failed */
        public ShowExitGuestDialog(int i, int i2, boolean z, boolean z2, Function3 function3, DialogShowerImpl dialogShowerImpl) {
            super(6, dialogShowerImpl);
            this.guestUserId = i;
            this.targetUserId = i2;
            this.isGuestEphemeral = z;
            this.isKeyguardShowing = z2;
            this.onExitGuestUser = (FunctionReferenceImpl) function3;
            this.dialogShower = dialogShowerImpl;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowExitGuestDialog)) {
                return false;
            }
            ShowExitGuestDialog showExitGuestDialog = (ShowExitGuestDialog) obj;
            return this.guestUserId == showExitGuestDialog.guestUserId && this.targetUserId == showExitGuestDialog.targetUserId && this.isGuestEphemeral == showExitGuestDialog.isGuestEphemeral && this.isKeyguardShowing == showExitGuestDialog.isKeyguardShowing && this.onExitGuestUser.equals(showExitGuestDialog.onExitGuestUser) && Intrinsics.areEqual(this.dialogShower, showExitGuestDialog.dialogShower);
        }

        @Override // com.android.systemui.user.domain.model.ShowDialogRequestModel
        public final DialogShowerImpl getDialogShower() {
            return this.dialogShower;
        }

        public final int hashCode() {
            int iHashCode = (this.onExitGuestUser.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.targetUserId, Integer.hashCode(this.guestUserId) * 31, 31), 31, this.isGuestEphemeral), 31, this.isKeyguardShowing)) * 31;
            DialogShowerImpl dialogShowerImpl = this.dialogShower;
            return iHashCode + (dialogShowerImpl == null ? 0 : dialogShowerImpl.hashCode());
        }

        public final String toString() {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.guestUserId, this.targetUserId, "ShowExitGuestDialog(guestUserId=", ", targetUserId=", ", isGuestEphemeral=");
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isKeyguardShowing=", ", onExitGuestUser=", sbM, this.isGuestEphemeral, this.isKeyguardShowing);
            sbM.append(this.onExitGuestUser);
            sbM.append(", dialogShower=");
            sbM.append(this.dialogShower);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShowUserCreationDialog extends ShowDialogRequestModel {
        public boolean isGuest;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ShowUserCreationDialog) && this.isGuest == ((ShowUserCreationDialog) obj).isGuest;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isGuest);
        }

        public final String toString() {
            return ClockEventController$$ExternalSyntheticOutline0.m("ShowUserCreationDialog(isGuest=", ")", this.isGuest);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShowUserSwitcherDialog extends ShowDialogRequestModel {
        public Context context;
        public Expandable expandable;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowUserSwitcherDialog)) {
                return false;
            }
            ShowUserSwitcherDialog showUserSwitcherDialog = (ShowUserSwitcherDialog) obj;
            return Intrinsics.areEqual(this.expandable, showUserSwitcherDialog.expandable) && Intrinsics.areEqual(this.context, showUserSwitcherDialog.context);
        }

        @Override // com.android.systemui.user.domain.model.ShowDialogRequestModel
        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.user.domain.model.ShowDialogRequestModel
        public final Expandable getExpandable() {
            return this.expandable;
        }

        public final int hashCode() {
            Expandable expandable = this.expandable;
            int iHashCode = (expandable == null ? 0 : expandable.hashCode()) * 31;
            Context context = this.context;
            return iHashCode + (context != null ? context.hashCode() : 0);
        }

        public final String toString() {
            return "ShowUserSwitcherDialog(expandable=" + this.expandable + ", context=" + this.context + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShowUserSwitcherFullscreenDialog extends ShowDialogRequestModel {
        public Context context;
        public Expandable expandable;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowUserSwitcherFullscreenDialog)) {
                return false;
            }
            ShowUserSwitcherFullscreenDialog showUserSwitcherFullscreenDialog = (ShowUserSwitcherFullscreenDialog) obj;
            return Intrinsics.areEqual(this.expandable, showUserSwitcherFullscreenDialog.expandable) && Intrinsics.areEqual(this.context, showUserSwitcherFullscreenDialog.context);
        }

        @Override // com.android.systemui.user.domain.model.ShowDialogRequestModel
        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.user.domain.model.ShowDialogRequestModel
        public final Expandable getExpandable() {
            return this.expandable;
        }

        public final int hashCode() {
            Expandable expandable = this.expandable;
            int iHashCode = (expandable == null ? 0 : expandable.hashCode()) * 31;
            Context context = this.context;
            return iHashCode + (context != null ? context.hashCode() : 0);
        }

        public final String toString() {
            return "ShowUserSwitcherFullscreenDialog(expandable=" + this.expandable + ", context=" + this.context + ")";
        }
    }

    public ShowDialogRequestModel(int i, DialogShowerImpl dialogShowerImpl) {
        this.dialogShower = (i & 1) != 0 ? null : dialogShowerImpl;
    }

    public Context getContext() {
        return null;
    }

    public DialogShowerImpl getDialogShower() {
        return this.dialogShower;
    }

    public Expandable getExpandable() {
        return null;
    }
}
