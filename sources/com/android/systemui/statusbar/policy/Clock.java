package com.android.systemui.statusbar.policy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.database.ContentObserver;
import android.icu.lang.UCharacter;
import android.icu.text.DateTimePatternGenerator;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.widget.TextView;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.Dependency;
import com.android.systemui.FontSizeUtils;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.demomode.DemoModeCommandReceiver;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.res.R$styleable;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.tuner.TunerService;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class Clock extends TextView implements DemoModeCommandReceiver, TunerService.Tunable, CommandQueue.Callbacks, DarkIconDispatcher.DarkReceiver {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mAmPmStyle;
    public boolean mAttached;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public Calendar mCalendar;
    public SimpleDateFormat mClockFormat;
    public boolean mClockVisibleByPolicy;
    public boolean mClockVisibleByUser;
    public final CommandQueue mCommandQueue;
    public SimpleDateFormat mContentDescriptionFormat;
    public String mContentDescriptionFormatString;
    public final AnonymousClass2 mContentObserver;
    public int mCurrentUserId;
    public DateTimePatternGenerator mDateTimePatternGenerator;
    public boolean mDemoMode;
    public final AnonymousClass3 mIntentReceiver;
    public final InterestingConfigChanges mInterestingConfigChanges;
    public Locale mLocale;
    public final AnonymousClass3 mScreenReceiver;
    public boolean mScreenReceiverRegistered;
    public final AnonymousClass5 mSecondTick;
    public Handler mSecondsHandler;
    public boolean mShowSeconds;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.Clock$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ Clock this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            Clock clock = this.this$0;
            clock.mCurrentUserId = i;
            clock.updateClock(false);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.Clock$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends ContentObserver {
        public final /* synthetic */ Context val$context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context) {
            super(null);
            this.val$context = context;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            Clock clock = Clock.this;
            Context context = this.val$context;
            int i = Clock.$r8$clinit;
            clock.mAmPmStyle = LineageSettings.System.getIntForUser(context.getContentResolver(), "status_bar_am_pm", 2, -2);
            Clock clock2 = Clock.this;
            clock2.mContentDescriptionFormatString = "";
            clock2.mDateTimePatternGenerator = null;
            Executor mainExecutor = this.val$context.getMainExecutor();
            Clock$2$$ExternalSyntheticLambda0 clock$2$$ExternalSyntheticLambda0 = new Clock$2$$ExternalSyntheticLambda0(0);
            clock$2$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            mainExecutor.execute(clock$2$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.Clock$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends BroadcastReceiver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Clock this$0;

        public /* synthetic */ AnonymousClass3(Clock clock, int i) {
            this.$r8$classId = i;
            this.this$0 = clock;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Clock clock;
            Handler handler;
            switch (this.$r8$classId) {
                case 0:
                    Handler handler2 = this.this$0.getHandler();
                    if (handler2 != null) {
                        String action = intent.getAction();
                        if (action.equals("android.intent.action.TIMEZONE_CHANGED")) {
                            String stringExtra = intent.getStringExtra("time-zone");
                            Clock$3$$ExternalSyntheticLambda0 clock$3$$ExternalSyntheticLambda0 = new Clock$3$$ExternalSyntheticLambda0(0);
                            clock$3$$ExternalSyntheticLambda0.f$0 = this;
                            clock$3$$ExternalSyntheticLambda0.f$1 = stringExtra;
                            VarHandle.storeStoreFence();
                            handler2.post(clock$3$$ExternalSyntheticLambda0);
                        } else if (action.equals("android.intent.action.CONFIGURATION_CHANGED")) {
                            Locale locale = this.this$0.getResources().getConfiguration().locale;
                            Clock$3$$ExternalSyntheticLambda0 clock$3$$ExternalSyntheticLambda02 = new Clock$3$$ExternalSyntheticLambda0(1);
                            clock$3$$ExternalSyntheticLambda02.f$0 = this;
                            clock$3$$ExternalSyntheticLambda02.f$1 = locale;
                            VarHandle.storeStoreFence();
                            handler2.post(clock$3$$ExternalSyntheticLambda02);
                        }
                        Clock$2$$ExternalSyntheticLambda0 clock$2$$ExternalSyntheticLambda0 = new Clock$2$$ExternalSyntheticLambda0(1);
                        clock$2$$ExternalSyntheticLambda0.f$0 = this;
                        VarHandle.storeStoreFence();
                        handler2.post(clock$2$$ExternalSyntheticLambda0);
                        break;
                    }
                    break;
                default:
                    String action2 = intent.getAction();
                    if ("android.intent.action.SCREEN_OFF".equals(action2)) {
                        Clock clock2 = this.this$0;
                        Handler handler3 = clock2.mSecondsHandler;
                        if (handler3 != null) {
                            handler3.removeCallbacks(clock2.mSecondTick);
                        }
                        break;
                    } else if ("android.intent.action.SCREEN_ON".equals(action2) && (handler = (clock = this.this$0).mSecondsHandler) != null) {
                        handler.postAtTime(clock.mSecondTick, ((SystemClock.uptimeMillis() / 1000) * 1000) + 1000);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.Clock$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements Runnable {
        public /* synthetic */ Clock this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Clock clock = this.this$0;
            if (clock.mCalendar != null) {
                clock.updateClock(false);
            }
            this.this$0.mSecondsHandler.postAtTime(this, ((SystemClock.uptimeMillis() / 1000) * 1000) + 1000);
        }
    }

    public Clock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(Bundle bundle, String str) {
        String string = bundle.getString("millis");
        String string2 = bundle.getString("hhmm");
        if (string != null) {
            this.mCalendar.setTimeInMillis(Long.parseLong(string));
        } else if (string2 != null && string2.length() == 4) {
            int i = Integer.parseInt(string2.substring(0, 2));
            int i2 = Integer.parseInt(string2.substring(2));
            if (DateFormat.is24HourFormat(getContext(), this.mCurrentUserId)) {
                this.mCalendar.set(11, i);
            } else {
                this.mCalendar.set(10, i);
            }
            this.mCalendar.set(12, i2);
        }
        setText(getSmallTime());
        setContentDescription(this.mContentDescriptionFormat.format(this.mCalendar.getTime()));
    }

    public final CharSequence getSmallTime() {
        Context context = getContext();
        boolean zIs24HourFormat = DateFormat.is24HourFormat(context, this.mCurrentUserId);
        if (this.mDateTimePatternGenerator == null) {
            this.mDateTimePatternGenerator = DateTimePatternGenerator.getInstance(context.getResources().getConfiguration().locale);
        }
        String bestPattern = this.mDateTimePatternGenerator.getBestPattern(this.mShowSeconds ? zIs24HourFormat ? "Hms" : "hms" : zIs24HourFormat ? "Hm" : "hm");
        if (!bestPattern.equals(this.mContentDescriptionFormatString)) {
            this.mContentDescriptionFormatString = bestPattern;
            this.mContentDescriptionFormat = new SimpleDateFormat(bestPattern);
            if (this.mAmPmStyle != 0) {
                int i = 0;
                boolean z = false;
                while (true) {
                    if (i >= bestPattern.length()) {
                        i = -1;
                        break;
                    }
                    char cCharAt = bestPattern.charAt(i);
                    if (cCharAt == '\'') {
                        z = !z;
                    }
                    if (!z && cCharAt == 'a') {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    int i2 = i;
                    while (i2 > 0 && UCharacter.isUWhiteSpace(bestPattern.charAt(i2 - 1))) {
                        i2--;
                    }
                    bestPattern = bestPattern.substring(0, i2) + (char) 61184 + bestPattern.substring(i2, i) + "a\uef01" + bestPattern.substring(i + 1);
                }
            }
            this.mClockFormat = new SimpleDateFormat(bestPattern);
        }
        String str = this.mClockFormat.format(this.mCalendar.getTime());
        if (this.mAmPmStyle != 0) {
            int iIndexOf = str.indexOf(61184);
            int iIndexOf2 = str.indexOf(61185);
            if (iIndexOf >= 0 && iIndexOf2 > iIndexOf) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                int i3 = this.mAmPmStyle;
                if (i3 == 2) {
                    spannableStringBuilder.delete(iIndexOf, iIndexOf2 + 1);
                    return spannableStringBuilder;
                }
                if (i3 == 1) {
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.7f), iIndexOf, iIndexOf2, 34);
                }
                spannableStringBuilder.delete(iIndexOf2, iIndexOf2 + 1);
                spannableStringBuilder.delete(iIndexOf, iIndexOf + 1);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.mAttached) {
            this.mAttached = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_TICK");
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
            BroadcastDispatcher broadcastDispatcher = this.mBroadcastDispatcher;
            AnonymousClass3 anonymousClass3 = this.mIntentReceiver;
            Handler handler = (Handler) Dependency.sDependency.getDependencyInner(Dependency.TIME_TICK_HANDLER);
            UserHandle userHandle = UserHandle.ALL;
            broadcastDispatcher.getClass();
            BroadcastDispatcher.registerReceiverWithHandler$default(broadcastDispatcher, anonymousClass3, intentFilter, handler, userHandle, 48);
            ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).addTunable(this, "clock_seconds", "icon_blacklist");
            ((TextView) this).mContext.getContentResolver().registerContentObserver(Settings.NameValueTable.getUriFor(LineageSettings.System.CONTENT_URI, "status_bar_am_pm"), false, this.mContentObserver);
            this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
            ((UserTrackerImpl) this.mUserTracker).addCallback(this.mUserChangedCallback, ((TextView) this).mContext.getMainExecutor());
            this.mCurrentUserId = ((UserTrackerImpl) this.mUserTracker).getUserId();
        }
        this.mCalendar = Calendar.getInstance(TimeZone.getDefault());
        this.mContentDescriptionFormatString = "";
        this.mDateTimePatternGenerator = null;
        updateClock(false);
        updateShowSeconds();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            InterestingConfigChanges interestingConfigChanges = this.mInterestingConfigChanges;
            Configuration configuration2 = interestingConfigChanges.mLastConfiguration;
            if ((configuration2.updateFrom(Configuration.generateDelta(configuration2, configuration)) & interestingConfigChanges.mFlags) != 0) {
                FontSizeUtils.updateFontSize(this, R.dimen.status_bar_clock_size);
                setPaddingRelative(((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.status_bar_clock_starting_padding), 0, ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.status_bar_clock_end_padding), 0);
            }
        }
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public final void onDarkChanged(ArrayList arrayList, float f, int i) {
        setTextColor(DarkIconDispatcher.getTint(arrayList, this, i));
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        this.mDemoMode = false;
        updateClock(false);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        this.mDemoMode = true;
    }

    public final void onDensityOrFontScaleChanged() {
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            throw new IllegalStateException("Legacy code path not supported when com.android.systemui.shade_window_goes_around is enabled.");
        }
        FontSizeUtils.updateFontSize(this, R.dimen.status_bar_clock_size);
        setPaddingRelative(((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.status_bar_clock_starting_padding), 0, ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.status_bar_clock_end_padding), 0);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mScreenReceiverRegistered) {
            this.mScreenReceiverRegistered = false;
            this.mBroadcastDispatcher.unregisterReceiver(this.mScreenReceiver);
            Handler handler = this.mSecondsHandler;
            if (handler != null) {
                handler.removeCallbacks(this.mSecondTick);
                this.mSecondsHandler = null;
            }
        }
        if (this.mAttached) {
            this.mBroadcastDispatcher.unregisterReceiver(this.mIntentReceiver);
            this.mAttached = false;
            ((TextView) this).mContext.getContentResolver().unregisterContentObserver(this.mContentObserver);
            ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).removeTunable(this);
            this.mCommandQueue.removeCallback((CommandQueue.Callbacks) this);
            ((UserTrackerImpl) this.mUserTracker).removeCallback(this.mUserChangedCallback);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable == null || !(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("clock_super_parcelable"));
        if (bundle.containsKey("current_user_id")) {
            this.mCurrentUserId = bundle.getInt("current_user_id");
        }
        this.mClockVisibleByPolicy = bundle.getBoolean("visible_by_policy", true);
        this.mClockVisibleByUser = bundle.getBoolean("visible_by_user", true);
        this.mShowSeconds = bundle.getBoolean("show_seconds", false);
        if (bundle.containsKey("visibility")) {
            super.setVisibility(bundle.getInt("visibility"));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("clock_super_parcelable", super.onSaveInstanceState());
        bundle.putInt("current_user_id", this.mCurrentUserId);
        bundle.putBoolean("visible_by_policy", this.mClockVisibleByPolicy);
        bundle.putBoolean("visible_by_user", this.mClockVisibleByUser);
        bundle.putBoolean("show_seconds", this.mShowSeconds);
        bundle.putInt("visibility", getVisibility());
        return bundle;
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        if ("clock_seconds".equals(str)) {
            this.mShowSeconds = TunerService.parseIntegerSwitch(str2, false);
            updateShowSeconds();
        }
    }

    public final void updateClock(boolean z) {
        Calendar calendar;
        if (this.mDemoMode || (calendar = this.mCalendar) == null) {
            return;
        }
        calendar.setTimeInMillis(System.currentTimeMillis());
        CharSequence smallTime = getSmallTime();
        if (z || !TextUtils.equals(smallTime, getText())) {
            setText(smallTime);
        }
        setContentDescription(this.mContentDescriptionFormat.format(this.mCalendar.getTime()));
    }

    public final void updateShowSeconds() {
        if (!this.mShowSeconds) {
            if (this.mSecondsHandler != null) {
                this.mScreenReceiverRegistered = false;
                this.mBroadcastDispatcher.unregisterReceiver(this.mScreenReceiver);
                this.mSecondsHandler.removeCallbacks(this.mSecondTick);
                this.mSecondsHandler = null;
                updateClock(false);
            }
            setFontFeatureSettings(null);
            return;
        }
        if (this.mSecondsHandler == null && getDisplay() != null) {
            this.mSecondsHandler = new Handler();
            if (getDisplay().getState() == 2) {
                this.mSecondsHandler.postAtTime(this.mSecondTick, ((SystemClock.uptimeMillis() / 1000) * 1000) + 1000);
            }
            this.mScreenReceiverRegistered = true;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            this.mBroadcastDispatcher.registerReceiver(this.mScreenReceiver, intentFilter);
        }
        setFontFeatureSettings("tnum");
    }

    public Clock(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mClockVisibleByPolicy = true;
        this.mClockVisibleByUser = true;
        this.mAmPmStyle = 2;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        this.mIntentReceiver = new AnonymousClass3(this, 0);
        this.mScreenReceiver = new AnonymousClass3(this, 1);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSecondTick = anonymousClass5;
        this.mCommandQueue = (CommandQueue) Dependency.sDependency.getDependencyInner(CommandQueue.class);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.Clock, 0, 0);
        try {
            this.mAmPmStyle = LineageSettings.System.getIntForUser(context.getContentResolver(), "status_bar_am_pm", 2, -2);
            this.mContentObserver = new AnonymousClass2(context);
            getCurrentTextColor();
            typedArrayObtainStyledAttributes.recycle();
            this.mBroadcastDispatcher = (BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class);
            this.mUserTracker = (UserTracker) Dependency.sDependency.getDependencyInner(UserTracker.class);
            if (ShadeWindowGoesAround.FLAG.isTrue()) {
                this.mInterestingConfigChanges = new InterestingConfigChanges(1073745920);
            } else {
                this.mInterestingConfigChanges = null;
            }
            setIncludeFontPadding(false);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
    }
}
