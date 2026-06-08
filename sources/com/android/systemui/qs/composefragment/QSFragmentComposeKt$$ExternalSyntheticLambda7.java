package com.android.systemui.qs.composefragment;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import androidx.compose.runtime.MutableState;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentComposeKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ ContentResolver f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ MutableState f$2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.database.ContentObserver, com.android.systemui.qs.composefragment.QSFragmentComposeKt$rememberQsBrightnessSettings$1$1$observer$1] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        final ContentResolver contentResolver = this.f$0;
        final Context context = this.f$1;
        final MutableState mutableState = this.f$2;
        ?? r5 = new ContentObserver() { // from class: com.android.systemui.qs.composefragment.QSFragmentComposeKt$rememberQsBrightnessSettings$1$1$observer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                Executor mainExecutor = context.getMainExecutor();
                ContentResolver contentResolver2 = contentResolver;
                MutableState mutableState2 = mutableState;
                QSFragmentComposeKt$rememberQsBrightnessSettings$1$1$observer$1$onChange$1 qSFragmentComposeKt$rememberQsBrightnessSettings$1$1$observer$1$onChange$1 = new QSFragmentComposeKt$rememberQsBrightnessSettings$1$1$observer$1$onChange$1();
                qSFragmentComposeKt$rememberQsBrightnessSettings$1$1$observer$1$onChange$1.$cr = contentResolver2;
                qSFragmentComposeKt$rememberQsBrightnessSettings$1$1$observer$1$onChange$1.$state$delegate = mutableState2;
                VarHandle.storeStoreFence();
                mainExecutor.execute(qSFragmentComposeKt$rememberQsBrightnessSettings$1$1$observer$1$onChange$1);
            }
        };
        Uri uri = LineageSettings.Secure.CONTENT_URI;
        contentResolver.registerContentObserver(Settings.NameValueTable.getUriFor(uri, "qs_brightness_slider_position"), false, r5, -1);
        contentResolver.registerContentObserver(Settings.NameValueTable.getUriFor(uri, "qs_show_brightness_slider"), false, r5, -1);
        QSFragmentComposeKt$rememberQsBrightnessSettings$lambda$37$lambda$36$$inlined$onDispose$1 qSFragmentComposeKt$rememberQsBrightnessSettings$lambda$37$lambda$36$$inlined$onDispose$1 = new QSFragmentComposeKt$rememberQsBrightnessSettings$lambda$37$lambda$36$$inlined$onDispose$1();
        qSFragmentComposeKt$rememberQsBrightnessSettings$lambda$37$lambda$36$$inlined$onDispose$1.$cr$inlined = contentResolver;
        qSFragmentComposeKt$rememberQsBrightnessSettings$lambda$37$lambda$36$$inlined$onDispose$1.$observer$inlined = r5;
        VarHandle.storeStoreFence();
        return qSFragmentComposeKt$rememberQsBrightnessSettings$lambda$37$lambda$36$$inlined$onDispose$1;
    }
}
