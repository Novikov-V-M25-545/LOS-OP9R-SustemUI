package com.android.systemui.qs.tiles;

import android.R;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.Switch;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import lineageos.app.IProfileManager;
import lineageos.app.Profile;
import lineageos.app.ProfileManager;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProfilesTile extends QSTileImpl {
    public static final Intent PROFILES_SETTINGS = new Intent("org.lineageos.lineageparts.PROFILES_SETTINGS");
    public final ActivityStarter mActivityStarter;
    public final ProfileAdapter mAdapter;
    public final Callback mCallback;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public QSTileImpl.DrawableIconWithRes mIcon;
    public final KeyguardDismissUtil mKeyguardDismissUtil;
    public final KeyguardStateController mKeyguardStateController;
    public boolean mListening;
    public final ProfilesObserver mObserver;
    public final ProfileManager mProfileManager;
    public final AnonymousClass1 mReceiver;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Callback implements KeyguardStateController.Callback {
        public /* synthetic */ ProfilesTile this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            this.this$0.refreshState(null);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProfileAdapter extends RecyclerView.Adapter {
        public List mProfilesList;

        public ProfileAdapter() {
            reload();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.mProfilesList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            Profile activeProfile;
            ProfileViewHolder profileViewHolder = (ProfileViewHolder) viewHolder;
            Profile profile = (Profile) this.mProfilesList.get(i);
            profileViewHolder.mCheckedTextView.setText(profile.mName);
            CheckedTextView checkedTextView = profileViewHolder.mCheckedTextView;
            ProfilesTile profilesTile = ProfilesTile.this;
            Intent intent = ProfilesTile.PROFILES_SETTINGS;
            checkedTextView.setEnabled(profilesTile.profilesEnabled());
            CheckedTextView checkedTextView2 = profileViewHolder.mCheckedTextView;
            if (profile.mUuid == null) {
                profile.mUuid = UUID.randomUUID();
            }
            UUID uuid = profile.mUuid;
            profilesTile.mProfileManager.getClass();
            try {
                activeProfile = ((IProfileManager.Stub.Proxy) ProfileManager.getService()).getActiveProfile();
            } catch (RemoteException e) {
                Log.e("ProfileManager", e.getLocalizedMessage(), e);
                activeProfile = null;
            }
            if (activeProfile.mUuid == null) {
                activeProfile.mUuid = UUID.randomUUID();
            }
            checkedTextView2.setChecked(uuid.equals(activeProfile.mUuid));
            CheckedTextView checkedTextView3 = profileViewHolder.mCheckedTextView;
            ProfilesTile$ProfileViewHolder$$ExternalSyntheticLambda0 profilesTile$ProfileViewHolder$$ExternalSyntheticLambda0 = new ProfilesTile$ProfileViewHolder$$ExternalSyntheticLambda0();
            profilesTile$ProfileViewHolder$$ExternalSyntheticLambda0.f$0 = profileViewHolder;
            profilesTile$ProfileViewHolder$$ExternalSyntheticLambda0.f$1 = profile;
            VarHandle.storeStoreFence();
            checkedTextView3.setOnClickListener(profilesTile$ProfileViewHolder$$ExternalSyntheticLambda0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
            ProfilesTile profilesTile = ProfilesTile.this;
            return profilesTile.new ProfileViewHolder(LayoutInflater.from(profilesTile.mContext).inflate(R.layout.simple_list_item_single_choice, viewGroup, false));
        }

        public final void reload() {
            Profile[] profiles;
            ProfilesTile.this.mProfileManager.getClass();
            try {
                profiles = ((IProfileManager.Stub.Proxy) ProfileManager.getService()).getProfiles();
            } catch (RemoteException e) {
                Log.e("ProfileManager", e.getLocalizedMessage(), e);
                profiles = null;
            }
            this.mProfilesList = Arrays.asList(profiles);
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProfileViewHolder extends RecyclerView.ViewHolder {
        public final CheckedTextView mCheckedTextView;

        public ProfileViewHolder(View view) {
            super(view);
            this.mCheckedTextView = (CheckedTextView) view.findViewById(R.id.text1);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProfilesDialog extends SystemUIDialog {
        public ProfilesDialog(Context context) {
            super(context);
            ProfilesTile.this.mAdapter.reload();
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog, android.app.AlertDialog, android.app.Dialog
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            Window window = getWindow();
            window.addPrivateFlags(16);
            window.setGravity(17);
            setTitle(com.android.wm.shell.R.string.quick_settings_profiles_label);
            setContentView(com.android.wm.shell.R.layout.profiles_dialog);
            Switch r3 = (Switch) findViewById(com.android.wm.shell.R.id.toggle);
            r3.setChecked(ProfilesTile.this.profilesEnabled());
            ProfilesTile$ProfilesDialog$$ExternalSyntheticLambda0 profilesTile$ProfilesDialog$$ExternalSyntheticLambda0 = new ProfilesTile$ProfilesDialog$$ExternalSyntheticLambda0();
            profilesTile$ProfilesDialog$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            r3.setOnCheckedChangeListener(profilesTile$ProfilesDialog$$ExternalSyntheticLambda0);
            RecyclerView recyclerView = (RecyclerView) findViewById(com.android.wm.shell.R.id.list_layout);
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            recyclerView.setAdapter(ProfilesTile.this.mAdapter);
            Button button = (Button) findViewById(com.android.wm.shell.R.id.done_button);
            ProfilesTile$ProfilesDialog$$ExternalSyntheticLambda1 profilesTile$ProfilesDialog$$ExternalSyntheticLambda1 = new ProfilesTile$ProfilesDialog$$ExternalSyntheticLambda1();
            profilesTile$ProfilesDialog$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            button.setOnClickListener(profilesTile$ProfilesDialog$$ExternalSyntheticLambda1);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProfilesObserver extends ContentObserver {
        public ProfilesObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            ProfilesTile.this.refreshState(null);
            ProfilesTile profilesTile = ProfilesTile.this;
            Handler handler = profilesTile.mUiHandler;
            ProfileAdapter profileAdapter = profilesTile.mAdapter;
            Objects.requireNonNull(profileAdapter);
            ProfilesTile$ProfilesObserver$$ExternalSyntheticLambda0 profilesTile$ProfilesObserver$$ExternalSyntheticLambda0 = new ProfilesTile$ProfilesObserver$$ExternalSyntheticLambda0();
            profilesTile$ProfilesObserver$$ExternalSyntheticLambda0.f$0 = profileAdapter;
            VarHandle.storeStoreFence();
            handler.post(profilesTile$ProfilesObserver$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.android.systemui.qs.tiles.ProfilesTile$1] */
    public ProfilesTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, DialogTransitionAnimator dialogTransitionAnimator, KeyguardDismissUtil keyguardDismissUtil, KeyguardStateController keyguardStateController) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mIcon = null;
        Callback callback = new Callback();
        callback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = callback;
        this.mReceiver = new BroadcastReceiver() { // from class: com.android.systemui.qs.tiles.ProfilesTile.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if ("lineageos.platform.intent.action.PROFILE_SELECTED".equals(intent.getAction()) || "lineageos.platform.intent.action.PROFILE_UPDATED".equals(intent.getAction())) {
                    ProfilesTile.this.refreshState(null);
                }
            }
        };
        this.mActivityStarter = activityStarter;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mKeyguardDismissUtil = keyguardDismissUtil;
        this.mKeyguardStateController = keyguardStateController;
        Context context = this.mContext;
        if (ProfileManager.sProfileManagerInstance == null) {
            ProfileManager profileManager = new ProfileManager();
            context.getApplicationContext();
            try {
                ProfileManager.sService = ProfileManager.getService();
            } catch (RemoteException unused) {
                ProfileManager.sService = null;
            }
            if (context.getPackageManager().hasSystemFeature("org.lineageos.profiles") && ProfileManager.sService == null) {
                Log.wtf("ProfileManager", "Unable to get ProfileManagerService. The service either crashed, was not started, or the interface has been called to early in SystemServer init");
            }
            ProfileManager.sProfileManagerInstance = profileManager;
        }
        this.mProfileManager = ProfileManager.sProfileManagerInstance;
        this.mAdapter = new ProfileAdapter();
        this.mObserver = new ProfilesObserver(this.mHandler);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return PROFILES_SETTINGS;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return -2147483615;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(com.android.wm.shell.R.string.quick_settings_profiles_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        ProfilesTile$$ExternalSyntheticLambda0 profilesTile$$ExternalSyntheticLambda0 = new ProfilesTile$$ExternalSyntheticLambda0();
        profilesTile$$ExternalSyntheticLambda0.f$0 = this;
        profilesTile$$ExternalSyntheticLambda0.f$1 = expandable;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(profilesTile$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleLongClick(Expandable expandable) {
        this.mActivityStarter.postStartActivityDismissingKeyguard(PROFILES_SETTINGS, 0);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        AnonymousClass1 anonymousClass1 = this.mReceiver;
        Callback callback = this.mCallback;
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        ProfilesObserver profilesObserver = this.mObserver;
        if (!z) {
            ProfilesTile.this.mContext.getContentResolver().unregisterContentObserver(profilesObserver);
            this.mContext.unregisterReceiver(anonymousClass1);
            ((KeyguardStateControllerImpl) keyguardStateController).removeCallback(callback);
            return;
        }
        ProfilesTile.this.mContext.getContentResolver().registerContentObserver(Settings.NameValueTable.getUriFor(LineageSettings.System.CONTENT_URI, "system_profiles_enabled"), false, profilesObserver);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("lineageos.platform.intent.action.PROFILE_SELECTED");
        intentFilter.addAction("lineageos.platform.intent.action.PROFILE_UPDATED");
        this.mContext.registerReceiver(anonymousClass1, intentFilter);
        ((KeyguardStateControllerImpl) keyguardStateController).addCallback(callback);
        refreshState(null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        if (this.mIcon == null) {
            this.mIcon = QSTileImpl.maybeLoadResourceIcon(com.android.wm.shell.R.drawable.ic_qs_profiles, this.mContext);
        }
        state.icon = this.mIcon;
        state.label = this.mContext.getString(com.android.wm.shell.R.string.quick_settings_profiles_label);
        Profile activeProfile = null;
        if (profilesEnabled()) {
            this.mProfileManager.getClass();
            try {
                activeProfile = ((IProfileManager.Stub.Proxy) ProfileManager.getService()).getActiveProfile();
            } catch (RemoteException e) {
                Log.e("ProfileManager", e.getLocalizedMessage(), e);
            }
            state.secondaryLabel = activeProfile.mName;
            state.contentDescription = this.mContext.getString(com.android.wm.shell.R.string.accessibility_quick_settings_profiles, state.label);
            state.state = 2;
        } else {
            state.secondaryLabel = null;
            state.contentDescription = this.mContext.getString(com.android.wm.shell.R.string.accessibility_quick_settings_profiles_off);
            state.state = 1;
        }
        state.dualTarget = true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.State();
    }

    public final boolean profilesEnabled() {
        ContentResolver contentResolver = this.mContext.getContentResolver();
        Uri uri = LineageSettings.System.CONTENT_URI;
        return LineageSettings.System.getIntForUser(contentResolver, "system_profiles_enabled", 1, contentResolver.getUserId()) == 1;
    }
}
