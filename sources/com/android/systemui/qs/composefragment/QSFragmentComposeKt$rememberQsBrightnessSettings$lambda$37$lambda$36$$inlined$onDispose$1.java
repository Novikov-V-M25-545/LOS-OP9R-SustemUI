package com.android.systemui.qs.composefragment;

import android.content.ContentResolver;
import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFragmentComposeKt$rememberQsBrightnessSettings$lambda$37$lambda$36$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ContentResolver $cr$inlined;
    public /* synthetic */ QSFragmentComposeKt$rememberQsBrightnessSettings$1$1$observer$1 $observer$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$cr$inlined.unregisterContentObserver(this.$observer$inlined);
    }
}
