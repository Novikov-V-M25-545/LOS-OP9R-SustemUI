package com.android.systemui.statusbar.policy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.ContactsContract;
import android.util.Log;
import com.android.internal.util.UserIcons;
import com.android.settingslib.drawable.UserIconDrawable;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserInfoControllerImpl implements CallbackController {
    public final ArrayList mCallbacks = new ArrayList();
    public final Context mContext;
    public final AnonymousClass2 mProfileReceiver;
    public String mUserAccount;
    public final UserTracker.Callback mUserChangedCallback;
    public Drawable mUserDrawable;
    public AnonymousClass3 mUserInfoTask;
    public String mUserName;
    public final UserTracker mUserTracker;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.UserInfoControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ UserInfoControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            this.this$0.reloadUserInfo();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserInfoQueryResult {
        public Drawable mAvatar;
        public String mName;
        public String mUserAccount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.BroadcastReceiver, com.android.systemui.statusbar.policy.UserInfoControllerImpl$2] */
    public UserInfoControllerImpl(Context context, Executor executor, UserTracker userTracker) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        ?? r2 = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.policy.UserInfoControllerImpl.2
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if ("android.provider.Contacts.PROFILE_CHANGED".equals(action) || "android.intent.action.USER_INFO_CHANGED".equals(action)) {
                    if (intent.getIntExtra("android.intent.extra.user_handle", getSendingUserId()) == ((UserTrackerImpl) UserInfoControllerImpl.this.mUserTracker).getUserId()) {
                        UserInfoControllerImpl.this.reloadUserInfo();
                    }
                }
            }
        };
        this.mProfileReceiver = r2;
        this.mContext = context;
        this.mUserTracker = userTracker;
        ((UserTrackerImpl) userTracker).addCallback(anonymousClass1, executor);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.provider.Contacts.PROFILE_CHANGED");
        intentFilter.addAction("android.intent.action.USER_INFO_CHANGED");
        context.registerReceiverAsUser(r2, UserHandle.ALL, intentFilter, null, null, 2);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        UserInfoController$OnUserInfoChangedListener userInfoController$OnUserInfoChangedListener = (UserInfoController$OnUserInfoChangedListener) obj;
        this.mCallbacks.add(userInfoController$OnUserInfoChangedListener);
        userInfoController$OnUserInfoChangedListener.onUserInfoChanged(this.mUserDrawable);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.AsyncTask, com.android.systemui.statusbar.policy.UserInfoControllerImpl$3] */
    public final void reloadUserInfo() {
        AnonymousClass3 anonymousClass3 = this.mUserInfoTask;
        if (anonymousClass3 != null) {
            anonymousClass3.cancel(false);
            this.mUserInfoTask = null;
        }
        try {
            UserInfo userInfo = ((UserTrackerImpl) this.mUserTracker).getUserInfo();
            final Context contextCreatePackageContextAsUser = this.mContext.createPackageContextAsUser("android", 0, new UserHandle(userInfo.id));
            final int i = userInfo.id;
            final boolean zIsGuest = userInfo.isGuest();
            final String str = userInfo.name;
            final boolean z = this.mContext.getThemeResId() != 2132018795;
            Resources resources = this.mContext.getResources();
            final int iMax = Math.max(resources.getDimensionPixelSize(R.dimen.multi_user_avatar_expanded_size), resources.getDimensionPixelSize(R.dimen.multi_user_avatar_keyguard_size));
            ?? r6 = new AsyncTask() { // from class: com.android.systemui.statusbar.policy.UserInfoControllerImpl.3
                @Override // android.os.AsyncTask
                public final Object doInBackground(Object[] objArr) {
                    Drawable defaultUserIcon;
                    Cursor cursorQuery;
                    UserManager userManager = UserManager.get(UserInfoControllerImpl.this.mContext);
                    String string = str;
                    Bitmap userIcon = userManager.getUserIcon(i);
                    if (userIcon != null) {
                        UserIconDrawable userIconDrawable = new UserIconDrawable(iMax);
                        userIconDrawable.setIcon(userIcon);
                        userIconDrawable.setBadgeIfManagedUser(i, UserInfoControllerImpl.this.mContext);
                        if (userIconDrawable.mSize <= 0) {
                            throw new IllegalStateException("Baking requires an explicit intrinsic size");
                        }
                        int i2 = userIconDrawable.mSize;
                        userIconDrawable.onBoundsChange(new Rect(0, 0, i2, i2));
                        userIconDrawable.rebake();
                        userIconDrawable.mFrameColor = null;
                        userIconDrawable.mFramePaint = null;
                        userIconDrawable.mClearPaint = null;
                        Drawable drawable = userIconDrawable.mUserDrawable;
                        if (drawable != null) {
                            drawable.setCallback(null);
                            userIconDrawable.mUserDrawable = null;
                            defaultUserIcon = userIconDrawable;
                        } else {
                            Bitmap bitmap = userIconDrawable.mUserIcon;
                            defaultUserIcon = userIconDrawable;
                            if (bitmap != null) {
                                bitmap.recycle();
                                userIconDrawable.mUserIcon = null;
                                defaultUserIcon = userIconDrawable;
                            }
                        }
                    } else {
                        defaultUserIcon = UserIcons.getDefaultUserIcon(contextCreatePackageContextAsUser.getResources(), zIsGuest ? -10000 : i, z);
                    }
                    if (userManager.getUsers().size() <= 1 && (cursorQuery = contextCreatePackageContextAsUser.getContentResolver().query(ContactsContract.Profile.CONTENT_URI, new String[]{"_id", "display_name"}, null, null, null)) != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                string = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                            }
                            cursorQuery.close();
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    String userAccount = userManager.getUserAccount(i);
                    UserInfoQueryResult userInfoQueryResult = new UserInfoQueryResult();
                    userInfoQueryResult.mName = string;
                    userInfoQueryResult.mAvatar = defaultUserIcon;
                    userInfoQueryResult.mUserAccount = userAccount;
                    return userInfoQueryResult;
                }

                @Override // android.os.AsyncTask
                public final void onPostExecute(Object obj) {
                    UserInfoQueryResult userInfoQueryResult = (UserInfoQueryResult) obj;
                    UserInfoControllerImpl userInfoControllerImpl = UserInfoControllerImpl.this;
                    userInfoControllerImpl.mUserName = userInfoQueryResult.mName;
                    userInfoControllerImpl.mUserDrawable = userInfoQueryResult.mAvatar;
                    userInfoControllerImpl.mUserAccount = userInfoQueryResult.mUserAccount;
                    userInfoControllerImpl.mUserInfoTask = null;
                    ArrayList arrayList = userInfoControllerImpl.mCallbacks;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        ((UserInfoController$OnUserInfoChangedListener) obj2).onUserInfoChanged(userInfoControllerImpl.mUserDrawable);
                    }
                }
            };
            this.mUserInfoTask = r6;
            r6.execute(new Void[0]);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("UserInfoController", "Couldn't create user context", e);
            throw new RuntimeException(e);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mCallbacks.remove((UserInfoController$OnUserInfoChangedListener) obj);
    }
}
