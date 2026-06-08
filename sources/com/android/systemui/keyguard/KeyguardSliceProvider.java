package com.android.systemui.keyguard;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.Slice;
import androidx.slice.SliceProvider;
import androidx.slice.builders.ListBuilder;
import androidx.slice.builders.SliceAction;
import androidx.slice.builders.impl.TemplateBuilderImpl;
import androidx.slice.core.SliceActionImpl;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.SystemUIAppComponentFactoryBase$instantiateProviderCompat$1;
import com.android.systemui.application.ContentProviderContextInitializer;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.NotificationMediaManager$$ExternalSyntheticLambda0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.NextAlarmController$NextAlarmChangeCallback;
import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.util.wakelock.SettableWakeLock;
import com.android.systemui.util.wakelock.WakeLock;
import com.android.systemui.util.wakelock.WakeLockLogger;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Date;
import java.util.Locale;
import java.util.Optional;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class KeyguardSliceProvider extends SliceProvider implements NextAlarmController$NextAlarmChangeCallback, ZenModeController.Callback, StatusBarStateController.StateListener, ContentProviderContextInitializer {
    static final int ALARM_VISIBILITY_HOURS = 12;
    public static KeyguardSliceProvider sInstance;
    public static final Object sInstanceLock;
    public AlarmManager mAlarmManager;
    public final Uri mAlarmUri;
    public Handler mBgHandler;
    public ContentResolver mContentResolver;
    public SystemUIAppComponentFactoryBase$instantiateProviderCompat$1 mContextAvailableCallback;
    public final Date mCurrentTime;
    public DateFormat mDateFormat;
    public String mDatePattern;
    public final Uri mDateUri;
    public final Uri mDndUri;
    public DozeParameters mDozeParameters;
    public boolean mDozing;
    public final Handler mHandler;
    public final Uri mHeaderUri;
    final BroadcastReceiver mIntentReceiver;
    public KeyguardBypassController mKeyguardBypassController;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public String mLastText;
    public CharSequence mMediaArtist;
    public final Handler mMediaHandler;
    public boolean mMediaIsVisible;
    public NotificationMediaManager mMediaManager;
    public CharSequence mMediaTitle;
    public final Uri mMediaUri;
    protected SettableWakeLock mMediaWakeLock;
    public String mNextAlarm;
    public NextAlarmControllerImpl mNextAlarmController;
    public AlarmManager.AlarmClockInfo mNextAlarmInfo;
    public PendingIntent mPendingIntent;
    public boolean mRegistered;
    public final Uri mSliceUri;
    public int mStatusBarState;
    public StatusBarStateController mStatusBarStateController;
    public final KeyguardSliceProvider$$ExternalSyntheticLambda2 mUpdateNextAlarm;
    public UserTracker mUserTracker;
    public WakeLockLogger mWakeLockLogger;
    public ZenModeController mZenModeController;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardSliceProvider$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardSliceProvider this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTimeChanged() {
            synchronized (this) {
                this.this$0.updateClockLocked();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTimeZoneChanged(TimeZone timeZone) {
            synchronized (this) {
                this.this$0.cleanDateFormatLocked();
            }
        }
    }

    static {
        new StyleSpan(1);
        sInstanceLock = new Object();
    }

    public KeyguardSliceProvider() {
        this.mContext = null;
        this.mPinnedSliceUrisLock = new Object();
        this.mAutoGrantPermissions = new String[0];
        this.mCurrentTime = new Date();
        KeyguardSliceProvider$$ExternalSyntheticLambda2 keyguardSliceProvider$$ExternalSyntheticLambda2 = new KeyguardSliceProvider$$ExternalSyntheticLambda2();
        keyguardSliceProvider$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateNextAlarm = keyguardSliceProvider$$ExternalSyntheticLambda2;
        this.mIntentReceiver = new BroadcastReceiver() { // from class: com.android.systemui.keyguard.KeyguardSliceProvider.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                if ("android.intent.action.DATE_CHANGED".equals(action)) {
                    synchronized (this) {
                        KeyguardSliceProvider.this.updateClockLocked();
                    }
                } else if ("android.intent.action.LOCALE_CHANGED".equals(action)) {
                    synchronized (this) {
                        KeyguardSliceProvider.this.cleanDateFormatLocked();
                    }
                }
            }
        };
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass2;
        this.mHandler = new Handler();
        this.mMediaHandler = new Handler();
        this.mSliceUri = Uri.parse("content://com.android.systemui.keyguard/main");
        this.mHeaderUri = Uri.parse("content://com.android.systemui.keyguard/header");
        this.mDateUri = Uri.parse("content://com.android.systemui.keyguard/date");
        this.mAlarmUri = Uri.parse("content://com.android.systemui.keyguard/alarm");
        this.mDndUri = Uri.parse("content://com.android.systemui.keyguard/dnd");
        this.mMediaUri = Uri.parse("content://com.android.systemui.keyguard/media");
    }

    public final void addMediaLocked(ListBuilder listBuilder) {
        String str;
        Icon icon;
        if (TextUtils.isEmpty(this.mMediaTitle)) {
            return;
        }
        Uri uri = this.mHeaderUri;
        ListBuilder.HeaderBuilder headerBuilder = new ListBuilder.HeaderBuilder();
        headerBuilder.mUri = uri;
        VarHandle.storeStoreFence();
        headerBuilder.mTitle = this.mMediaTitle;
        listBuilder.mImpl.setHeader(headerBuilder);
        if (TextUtils.isEmpty(this.mMediaArtist)) {
            return;
        }
        ListBuilder.RowBuilder rowBuilder = new ListBuilder.RowBuilder(this.mMediaUri);
        rowBuilder.mTitle = this.mMediaArtist;
        NotificationMediaManager notificationMediaManager = this.mMediaManager;
        if (notificationMediaManager == null || (str = notificationMediaManager.mMediaNotificationKey) == null) {
            icon = null;
        } else {
            final int i = 0;
            Optional map = Optional.ofNullable(notificationMediaManager.mNotifPipeline.mNotifCollection.getEntry(str)).map(new Function() { // from class: com.android.systemui.media.NotificationMediaManager$$ExternalSyntheticLambda1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    switch (i) {
                        case 0:
                            return ((NotificationEntry) obj).mIcons.mShelfIcon;
                        default:
                            return ((StatusBarIconView) obj).mIcon.icon;
                    }
                }
            });
            final int i2 = 1;
            icon = (Icon) map.map(new Function() { // from class: com.android.systemui.media.NotificationMediaManager$$ExternalSyntheticLambda1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    switch (i2) {
                        case 0:
                            return ((NotificationEntry) obj).mIcons.mShelfIcon;
                        default:
                            return ((StatusBarIconView) obj).mIcon.icon;
                    }
                }
            }).orElse(null);
        }
        IconCompat iconCompatCreateFromIcon = icon != null ? IconCompat.createFromIcon(getContext(), icon) : null;
        if (iconCompatCreateFromIcon != null) {
            rowBuilder.addEndItem(iconCompatCreateFromIcon);
        }
        listBuilder.mImpl.addRow(rowBuilder);
    }

    public final void addPrimaryActionLocked(ListBuilder listBuilder) {
        Context context = getContext();
        PorterDuff.Mode mode = IconCompat.DEFAULT_TINT_MODE;
        context.getClass();
        IconCompat iconCompatCreateWithResource = IconCompat.createWithResource(R.drawable.ic_access_alarms_big, context.getResources(), context.getPackageName());
        PendingIntent pendingIntent = this.mPendingIntent;
        String str = this.mLastText;
        SliceAction sliceAction = new SliceAction();
        SliceActionImpl sliceActionImpl = new SliceActionImpl(pendingIntent, iconCompatCreateWithResource, 0, str);
        sliceAction.mSliceAction = sliceActionImpl;
        VarHandle.storeStoreFence();
        sliceActionImpl.mIsActivity = true;
        ListBuilder.RowBuilder rowBuilder = new ListBuilder.RowBuilder(Uri.parse("content://com.android.systemui.keyguard/action"));
        rowBuilder.mPrimaryAction = sliceAction;
        listBuilder.mImpl.addRow(rowBuilder);
    }

    public void cleanDateFormatLocked() {
        this.mDateFormat = null;
    }

    public boolean isRegistered() {
        boolean z;
        synchronized (this) {
            z = this.mRegistered;
        }
        return z;
    }

    public final boolean needsMediaLocked() {
        KeyguardBypassController keyguardBypassController = this.mKeyguardBypassController;
        return !TextUtils.isEmpty(this.mMediaTitle) && this.mMediaIsVisible && (this.mDozing || (keyguardBypassController != null && keyguardBypassController.getBypassEnabled() && this.mDozeParameters.getAlwaysOn()) || (this.mStatusBarState == 0 && this.mMediaIsVisible));
    }

    public final void notifyChange() {
        Handler handler = this.mBgHandler;
        KeyguardSliceProvider$$ExternalSyntheticLambda1 keyguardSliceProvider$$ExternalSyntheticLambda1 = new KeyguardSliceProvider$$ExternalSyntheticLambda1();
        keyguardSliceProvider$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(keyguardSliceProvider$$ExternalSyntheticLambda1);
    }

    @Override // androidx.slice.SliceProvider
    public final Slice onBindSlice() {
        Slice sliceBuild = null;
        try {
            Trace.beginSection("KeyguardSliceProvider#onBindSlice");
            synchronized (this) {
                try {
                    ListBuilder listBuilder = new ListBuilder(getContext(), this.mSliceUri);
                    if (needsMediaLocked()) {
                        addMediaLocked(listBuilder);
                    } else {
                        ListBuilder.RowBuilder rowBuilder = new ListBuilder.RowBuilder(this.mDateUri);
                        rowBuilder.mTitle = this.mLastText;
                        listBuilder.mImpl.addRow(rowBuilder);
                    }
                    if (!TextUtils.isEmpty(this.mNextAlarm)) {
                        Context context = getContext();
                        PorterDuff.Mode mode = IconCompat.DEFAULT_TINT_MODE;
                        context.getClass();
                        IconCompat iconCompatCreateWithResource = IconCompat.createWithResource(R.drawable.ic_access_alarms_big, context.getResources(), context.getPackageName());
                        ListBuilder.RowBuilder rowBuilder2 = new ListBuilder.RowBuilder(this.mAlarmUri);
                        rowBuilder2.mTitle = this.mNextAlarm;
                        rowBuilder2.addEndItem(iconCompatCreateWithResource);
                        listBuilder.mImpl.addRow(rowBuilder2);
                    }
                    if (((ZenModeControllerImpl) this.mZenModeController).mZenMode != 0) {
                        ListBuilder.RowBuilder rowBuilder3 = new ListBuilder.RowBuilder(this.mDndUri);
                        rowBuilder3.mContentDescription = getContext().getResources().getString(R.string.accessibility_quick_settings_dnd);
                        Context context2 = getContext();
                        PorterDuff.Mode mode2 = IconCompat.DEFAULT_TINT_MODE;
                        context2.getClass();
                        rowBuilder3.addEndItem(IconCompat.createWithResource(R.drawable.stat_sys_dnd, context2.getResources(), context2.getPackageName()));
                        listBuilder.mImpl.addRow(rowBuilder3);
                    }
                    addPrimaryActionLocked(listBuilder);
                    sliceBuild = ((TemplateBuilderImpl) listBuilder.mImpl).build();
                } finally {
                }
            }
            return sliceBuild;
        } catch (IllegalStateException e) {
            Log.w("KgdSliceProvider", "Could not initialize slice", e);
            return sliceBuild;
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
    public final void onConfigChanged() {
        notifyChange();
    }

    @Override // androidx.slice.SliceProvider
    public final boolean onCreateSliceProvider() {
        this.mContextAvailableCallback.onContextAvailable(getContext());
        int i = 0;
        if (this.mMediaManager == null) {
            Log.e("KgdSliceProvider", "Dagger injection failed, cannot start. See any above warnings with string: \"No injector for class\"");
            return false;
        }
        Context context = getContext();
        this.mMediaWakeLock = new SettableWakeLock(WakeLock.wrap(WakeLock.createWakeLockInner(context, "media", 1), this.mWakeLockLogger, 20000L), "media");
        synchronized (sInstanceLock) {
            try {
                KeyguardSliceProvider keyguardSliceProvider = sInstance;
                if (keyguardSliceProvider != null) {
                    keyguardSliceProvider.onDestroy();
                }
                this.mDatePattern = getContext().getString(R.string.system_ui_aod_date_pattern);
                this.mPendingIntent = PendingIntent.getActivity(getContext(), 0, new Intent(getContext(), (Class<?>) KeyguardSliceProvider.class), 67108864);
                NotificationMediaManager notificationMediaManager = this.mMediaManager;
                notificationMediaManager.mMediaListeners.add(this);
                Executor executor = notificationMediaManager.mBackgroundExecutor;
                NotificationMediaManager$$ExternalSyntheticLambda0 notificationMediaManager$$ExternalSyntheticLambda0 = new NotificationMediaManager$$ExternalSyntheticLambda0(i);
                notificationMediaManager$$ExternalSyntheticLambda0.f$0 = notificationMediaManager;
                notificationMediaManager$$ExternalSyntheticLambda0.f$1 = this;
                VarHandle.storeStoreFence();
                executor.execute(notificationMediaManager$$ExternalSyntheticLambda0);
                this.mStatusBarStateController.addCallback(this);
                this.mNextAlarmController.addCallback(this);
                ((ZenModeControllerImpl) this.mZenModeController).addCallback(this);
                sInstance = this;
                registerClockUpdate();
                updateClockLocked();
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    public void onDestroy() {
        synchronized (sInstanceLock) {
            try {
                this.mNextAlarmController.removeCallback(this);
                ((ZenModeControllerImpl) this.mZenModeController).removeCallback(this);
                this.mMediaWakeLock.setAcquired(false);
                this.mAlarmManager.cancel(this.mUpdateNextAlarm);
                if (this.mRegistered) {
                    this.mRegistered = false;
                    this.mKeyguardUpdateMonitor.removeCallback(this.mKeyguardUpdateMonitorCallback);
                    getContext().unregisterReceiver(this.mIntentReceiver);
                }
                sInstance = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        boolean z2;
        synchronized (this) {
            boolean zNeedsMediaLocked = needsMediaLocked();
            this.mDozing = z;
            z2 = zNeedsMediaLocked != needsMediaLocked();
        }
        if (z2) {
            notifyChange();
        }
    }

    @Override // com.android.systemui.statusbar.policy.NextAlarmController$NextAlarmChangeCallback
    public final void onNextAlarmChanged(AlarmManager.AlarmClockInfo alarmClockInfo) {
        synchronized (this) {
            try {
                this.mNextAlarmInfo = alarmClockInfo;
                this.mAlarmManager.cancel(this.mUpdateNextAlarm);
                AlarmManager.AlarmClockInfo alarmClockInfo2 = this.mNextAlarmInfo;
                long triggerTime = alarmClockInfo2 == null ? -1L : alarmClockInfo2.getTriggerTime() - TimeUnit.HOURS.toMillis(12L);
                if (triggerTime > 0) {
                    this.mAlarmManager.setExact(1, triggerTime, "lock_screen_next_alarm", this.mUpdateNextAlarm, this.mHandler);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        updateNextAlarm();
    }

    public final void onPrimaryMetadataOrStateChanged(MediaMetadata mediaMetadata, int i) {
        synchronized (this) {
            try {
                boolean zIsPlayingState = NotificationMediaManager.isPlayingState(i);
                this.mMediaHandler.removeCallbacksAndMessages(null);
                if (!this.mMediaIsVisible || zIsPlayingState || this.mStatusBarState == 0) {
                    this.mMediaWakeLock.setAcquired(false);
                    updateMediaStateLocked(mediaMetadata, i);
                } else {
                    this.mMediaWakeLock.setAcquired(true);
                    Handler handler = this.mMediaHandler;
                    KeyguardSliceProvider$$ExternalSyntheticLambda3 keyguardSliceProvider$$ExternalSyntheticLambda3 = new KeyguardSliceProvider$$ExternalSyntheticLambda3();
                    keyguardSliceProvider$$ExternalSyntheticLambda3.f$0 = this;
                    keyguardSliceProvider$$ExternalSyntheticLambda3.f$1 = mediaMetadata;
                    keyguardSliceProvider$$ExternalSyntheticLambda3.f$2 = i;
                    VarHandle.storeStoreFence();
                    handler.postDelayed(keyguardSliceProvider$$ExternalSyntheticLambda3, 2000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        boolean z;
        synchronized (this) {
            boolean zNeedsMediaLocked = needsMediaLocked();
            this.mStatusBarState = i;
            z = zNeedsMediaLocked != needsMediaLocked();
        }
        if (z) {
            notifyChange();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
    public final void onZenChanged() {
        notifyChange();
    }

    public void registerClockUpdate() {
        synchronized (this) {
            try {
                if (this.mRegistered) {
                    return;
                }
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.DATE_CHANGED");
                intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
                Handler handler = this.mBgHandler;
                KeyguardSliceProvider$$ExternalSyntheticLambda0 keyguardSliceProvider$$ExternalSyntheticLambda0 = new KeyguardSliceProvider$$ExternalSyntheticLambda0();
                keyguardSliceProvider$$ExternalSyntheticLambda0.f$0 = this;
                keyguardSliceProvider$$ExternalSyntheticLambda0.f$1 = intentFilter;
                VarHandle.storeStoreFence();
                handler.post(keyguardSliceProvider$$ExternalSyntheticLambda0);
                this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
                this.mRegistered = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.application.ContentProviderContextInitializer
    public final void setContextAvailableCallback(SystemUIAppComponentFactoryBase$instantiateProviderCompat$1 systemUIAppComponentFactoryBase$instantiateProviderCompat$1) {
        this.mContextAvailableCallback = systemUIAppComponentFactoryBase$instantiateProviderCompat$1;
    }

    public final void updateClockLocked() {
        if (this.mDateFormat == null) {
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(this.mDatePattern, Locale.getDefault());
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_BEGINNING_OF_SENTENCE);
            this.mDateFormat = instanceForSkeleton;
        }
        this.mCurrentTime.setTime(System.currentTimeMillis());
        String str = this.mDateFormat.format(this.mCurrentTime);
        if (str.equals(this.mLastText)) {
            return;
        }
        this.mLastText = str;
        notifyChange();
    }

    public final void updateMediaStateLocked(MediaMetadata mediaMetadata, int i) {
        CharSequence text;
        boolean zIsPlayingState = NotificationMediaManager.isPlayingState(i);
        if (mediaMetadata != null) {
            text = mediaMetadata.getText("android.media.metadata.TITLE");
            if (TextUtils.isEmpty(text)) {
                text = getContext().getResources().getString(R.string.music_controls_no_title);
            }
        } else {
            text = null;
        }
        CharSequence text2 = mediaMetadata != null ? mediaMetadata.getText("android.media.metadata.ARTIST") : null;
        if (zIsPlayingState == this.mMediaIsVisible && TextUtils.equals(text, this.mMediaTitle) && TextUtils.equals(text2, this.mMediaArtist)) {
            return;
        }
        this.mMediaTitle = text;
        this.mMediaArtist = text2;
        this.mMediaIsVisible = zIsPlayingState;
        notifyChange();
    }

    public final void updateNextAlarm() {
        synchronized (this) {
            try {
                boolean z = false;
                if (this.mNextAlarmInfo != null) {
                    if (this.mNextAlarmInfo.getTriggerTime() <= TimeUnit.HOURS.toMillis(12) + System.currentTimeMillis()) {
                        z = true;
                    }
                }
                if (z) {
                    this.mNextAlarm = android.text.format.DateFormat.format(android.text.format.DateFormat.is24HourFormat(getContext(), ((UserTrackerImpl) this.mUserTracker).getUserId()) ? "HH:mm" : "h:mm", this.mNextAlarmInfo.getTriggerTime()).toString();
                } else {
                    this.mNextAlarm = "";
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyChange();
    }
}
