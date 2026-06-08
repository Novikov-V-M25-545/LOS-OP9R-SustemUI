package com.android.systemui.screenshot.ui.viewmodel;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActionButtonViewModel {
    public static int nextId;
    public ActionButtonAppearance appearance;
    public int id;
    public Function0 onClicked;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionButtonViewModel)) {
            return false;
        }
        ActionButtonViewModel actionButtonViewModel = (ActionButtonViewModel) obj;
        return this.appearance.equals(actionButtonViewModel.appearance) && this.id == actionButtonViewModel.id && this.onClicked.equals(actionButtonViewModel.onClicked);
    }

    public final int hashCode() {
        return this.onClicked.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.id, this.appearance.hashCode() * 31, 31), 31, true), 31, true);
    }

    public final String toString() {
        return "ActionButtonViewModel(appearance=" + this.appearance + ", id=" + this.id + ", visible=true, showDuringEntrance=true, onClicked=" + this.onClicked + ")";
    }
}
