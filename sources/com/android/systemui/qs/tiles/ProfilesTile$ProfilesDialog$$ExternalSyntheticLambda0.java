package com.android.systemui.qs.tiles;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.widget.CompoundButton;
import com.android.systemui.qs.tiles.ProfilesTile;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ProfilesTile$ProfilesDialog$$ExternalSyntheticLambda0 implements CompoundButton.OnCheckedChangeListener {
    public /* synthetic */ ProfilesTile.ProfilesDialog f$0;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        ContentResolver contentResolver = ProfilesTile.this.mContext.getContentResolver();
        Uri uri = LineageSettings.System.CONTENT_URI;
        int userId = contentResolver.getUserId();
        String string = Integer.toString(z ? 1 : 0);
        if (LineageSettings.System.MOVED_TO_SECURE.contains("system_profiles_enabled")) {
            Log.w("LineageSettings", "Setting system_profiles_enabled has moved from LineageSettings.System to LineageSettings.Secure, value is unchanged.");
            return;
        }
        LineageSettings.NameValueCache nameValueCache = LineageSettings.System.sNameValueCache;
        LineageSettings.ContentProviderHolder contentProviderHolder = nameValueCache.mProviderHolder;
        try {
            Bundle bundle = new Bundle();
            bundle.putString("value", string);
            bundle.putInt("_user", userId);
            contentProviderHolder.getProvider(contentResolver).call(contentResolver.getAttributionSource(), contentProviderHolder.mUri.getAuthority(), nameValueCache.mCallSetCommand, "system_profiles_enabled", bundle);
        } catch (RemoteException e) {
            Log.w("LineageSettings", "Can't set key system_profiles_enabled in " + nameValueCache.mUri, e);
        }
    }
}
