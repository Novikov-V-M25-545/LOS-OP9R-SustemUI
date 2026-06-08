package com.android.systemui.qs.tiles;

import android.os.ParcelUuid;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.android.systemui.qs.tiles.ProfilesTile;
import java.util.UUID;
import lineageos.app.IProfileManager;
import lineageos.app.Profile;
import lineageos.app.ProfileManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ProfilesTile$ProfileViewHolder$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ ProfilesTile.ProfileViewHolder f$0;
    public /* synthetic */ Profile f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ProfilesTile.ProfileViewHolder profileViewHolder = this.f$0;
        Profile profile = this.f$1;
        ProfilesTile profilesTile = ProfilesTile.this;
        ProfileManager profileManager = profilesTile.mProfileManager;
        if (profile.mUuid == null) {
            profile.mUuid = UUID.randomUUID();
        }
        UUID uuid = profile.mUuid;
        profileManager.getClass();
        try {
            ((IProfileManager.Stub.Proxy) ProfileManager.getService()).setActiveProfile(new ParcelUuid(uuid));
        } catch (RemoteException e) {
            Log.e("ProfileManager", e.getLocalizedMessage(), e);
        }
        profilesTile.mAdapter.notifyDataSetChanged();
    }
}
