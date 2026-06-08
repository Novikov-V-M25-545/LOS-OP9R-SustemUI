package com.android.systemui.qs.composefragment;

import android.content.ContentResolver;
import androidx.compose.runtime.MutableState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFragmentComposeKt$rememberQsBrightnessSettings$1$1$observer$1$onChange$1 implements Runnable {
    public /* synthetic */ ContentResolver $cr;
    public /* synthetic */ MutableState $state$delegate;

    @Override // java.lang.Runnable
    public final void run() {
        this.$state$delegate.setValue(QSFragmentComposeKt.rememberQsBrightnessSettings$readCurrent(this.$cr));
    }
}
