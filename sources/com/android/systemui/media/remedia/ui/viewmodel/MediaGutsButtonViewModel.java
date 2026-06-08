package com.android.systemui.media.remedia.ui.viewmodel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaGutsButtonViewModel {
    public final Function0 onClick;
    public final String text;

    public MediaGutsButtonViewModel(String str, Function0 function0) {
        this.text = str;
        this.onClick = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaGutsButtonViewModel)) {
            return false;
        }
        MediaGutsButtonViewModel mediaGutsButtonViewModel = (MediaGutsButtonViewModel) obj;
        return Intrinsics.areEqual(this.text, mediaGutsButtonViewModel.text) && Intrinsics.areEqual(this.onClick, mediaGutsButtonViewModel.onClick);
    }

    public final int hashCode() {
        return this.onClick.hashCode() + (this.text.hashCode() * 31);
    }

    public final String toString() {
        return "MediaGutsButtonViewModel(text=" + this.text + ", onClick=" + this.onClick + ")";
    }
}
