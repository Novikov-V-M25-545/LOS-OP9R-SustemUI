package com.android.systemui.power;

import android.app.Dialog;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.util.Log;
import android.util.Slog;
import android.view.View;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.Utils;
import com.android.settingslib.fuelgauge.BatterySaverUtils;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PowerNotificationWarnings {
    public static final boolean DEBUG = PowerUI.DEBUG;
    public static final String[] SHOWING_STRINGS = {"SHOWING_NOTHING", "SHOWING_WARNING", "SHOWING_SAVER", "SHOWING_INVALID_CHARGER", "SHOWING_AUTO_SAVER_SUGGESTION"};
    public final ActivityStarter mActivityStarter;
    public final Lazy mBatteryControllerLazy;
    public int mBatteryLevel;
    public final BroadcastSender mBroadcastSender;
    public int mBucket;
    public final Context mContext;
    public BatteryStateSnapshot mCurrentBatterySnapshot;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final Handler mHandler;
    public SystemUIDialog mHighTempDialog;
    public boolean mHighTempWarning;
    public boolean mInvalidCharger;
    public final KeyguardManager mKeyguard;
    public final NotificationManager mNoMan;
    public final Intent mOpenBatterySaverSettings;
    public final Intent mOpenBatterySettings;
    public boolean mPlaySound;
    public final PowerManager mPowerMan;
    public SystemUIDialog mSaverConfirmation;
    public boolean mShowAutoSaverSuggestion;
    public int mShowing;
    public final SystemUIDialog.Factory mSystemUIDialogFactory;
    public SystemUIDialog mThermalShutdownDialog;
    public final UiEventLogger mUiEventLogger;
    SystemUIDialog mUsbHighTempDialog;
    public final boolean mUseExtraSaverConfirmation;
    public final UserTracker mUserTracker;
    public boolean mWarning;
    public long mWarningTriggerTimeMs;

    /* JADX INFO: renamed from: com.android.systemui.power.PowerNotificationWarnings$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DialogInterface.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PowerNotificationWarnings this$0;
        public /* synthetic */ String val$url;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            int i2 = 1;
            switch (this.$r8$classId) {
                case 0:
                    Intent flags = new Intent("android.intent.action.VIEW").setData(Uri.parse(this.val$url)).setFlags(268435456);
                    ActivityStarter activityStarter = this.this$0.mActivityStarter;
                    PowerNotificationWarnings$$ExternalSyntheticLambda4 powerNotificationWarnings$$ExternalSyntheticLambda4 = new PowerNotificationWarnings$$ExternalSyntheticLambda4(i2);
                    powerNotificationWarnings$$ExternalSyntheticLambda4.f$0 = this;
                    VarHandle.storeStoreFence();
                    activityStarter.startActivity(flags, true, (ActivityStarter.Callback) powerNotificationWarnings$$ExternalSyntheticLambda4);
                    break;
                default:
                    Intent flags2 = new Intent("android.intent.action.VIEW").setData(Uri.parse(this.val$url)).setFlags(268435456);
                    ActivityStarter activityStarter2 = this.this$0.mActivityStarter;
                    PowerNotificationWarnings$$ExternalSyntheticLambda4 powerNotificationWarnings$$ExternalSyntheticLambda42 = new PowerNotificationWarnings$$ExternalSyntheticLambda4(2);
                    powerNotificationWarnings$$ExternalSyntheticLambda42.f$0 = this;
                    VarHandle.storeStoreFence();
                    activityStarter2.startActivity(flags2, true, (ActivityStarter.Callback) powerNotificationWarnings$$ExternalSyntheticLambda42);
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Receiver extends BroadcastReceiver {
        public Receiver() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            CharSequence text;
            int i;
            DialogTransitionAnimator.Controller controllerM;
            String action = intent.getAction();
            Slog.i("PowerUI.Notification", "Received " + action);
            if (action.equals("PNW.batterySaverSettings")) {
                PowerNotificationWarnings.this.logEvent(BatteryWarningEvents$LowBatteryWarningEvent.LOW_BATTERY_NOTIFICATION_SETTINGS);
                PowerNotificationWarnings.this.dismissLowBatteryNotification();
                PowerNotificationWarnings powerNotificationWarnings = PowerNotificationWarnings.this;
                powerNotificationWarnings.mContext.startActivityAsUser(powerNotificationWarnings.mOpenBatterySaverSettings, ((UserTrackerImpl) powerNotificationWarnings.mUserTracker).getUserHandle());
                return;
            }
            if (action.equals("PNW.startSaver")) {
                PowerNotificationWarnings.this.logEvent(BatteryWarningEvents$LowBatteryWarningEvent.LOW_BATTERY_NOTIFICATION_TURN_ON);
                BatterySaverUtils.setPowerSaveMode(PowerNotificationWarnings.this.mContext, true, true, 5);
                PowerNotificationWarnings.this.dismissLowBatteryNotification();
                return;
            }
            if (action.equals("PNW.startSaverConfirmation")) {
                PowerNotificationWarnings.this.dismissLowBatteryNotification();
                final PowerNotificationWarnings powerNotificationWarnings2 = PowerNotificationWarnings.this;
                Bundle extras = intent.getExtras();
                Lazy lazy = powerNotificationWarnings2.mBatteryControllerLazy;
                if (powerNotificationWarnings2.mSaverConfirmation != null || powerNotificationWarnings2.mUseExtraSaverConfirmation) {
                    return;
                }
                SystemUIDialog systemUIDialogCreate = powerNotificationWarnings2.mSystemUIDialogFactory.create();
                boolean z = extras.getBoolean("extra_confirm_only");
                int i2 = extras.getInt("extra_power_save_mode_trigger", 0);
                int i3 = extras.getInt("extra_power_save_mode_trigger_level", 0);
                String string = powerNotificationWarnings2.mContext.getText(R.string.help_uri_battery_saver_learn_more_link_target).toString();
                if (TextUtils.isEmpty(string)) {
                    text = powerNotificationWarnings2.mContext.getText(R.string.battery_low_intro);
                } else {
                    SpannableString spannableString = new SpannableString(powerNotificationWarnings2.mContext.getText(android.R.string.battery_saver_off_notification_title));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableString);
                    for (Annotation annotation : (Annotation[]) spannableString.getSpans(0, spannableString.length(), Annotation.class)) {
                        if ("url".equals(annotation.getValue())) {
                            int spanStart = spannableString.getSpanStart(annotation);
                            int spanEnd = spannableString.getSpanEnd(annotation);
                            URLSpan uRLSpan = new URLSpan(string) { // from class: com.android.systemui.power.PowerNotificationWarnings.3
                                @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
                                public final void onClick(View view) {
                                    SystemUIDialog systemUIDialog = PowerNotificationWarnings.this.mSaverConfirmation;
                                    if (systemUIDialog != null) {
                                        systemUIDialog.dismiss();
                                    }
                                    PowerNotificationWarnings.this.mBroadcastSender.closeSystemDialogs();
                                    Uri uri = Uri.parse(getURL());
                                    Context context2 = view.getContext();
                                    Intent flags = new Intent("android.intent.action.VIEW", uri).setFlags(268435456);
                                    try {
                                        context2.startActivity(flags);
                                    } catch (ActivityNotFoundException unused) {
                                        Log.w("PowerUI.Notification", "Activity was not found for intent, " + flags.toString());
                                    }
                                }

                                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                public final void updateDrawState(TextPaint textPaint) {
                                    super.updateDrawState(textPaint);
                                    textPaint.setUnderlineText(false);
                                }
                            };
                            spannableStringBuilder.setSpan(uRLSpan, spanStart, spanEnd, spannableString.getSpanFlags(uRLSpan));
                        }
                    }
                    text = spannableStringBuilder;
                }
                systemUIDialogCreate.setMessage(text);
                if (Objects.equals(Locale.getDefault().getLanguage(), Locale.ENGLISH.getLanguage())) {
                    systemUIDialogCreate.setMessageHyphenationFrequency(0);
                }
                systemUIDialogCreate.setMessageMovementMethod(LinkMovementMethod.getInstance());
                if (z) {
                    systemUIDialogCreate.setTitle(R.string.battery_saver_confirmation_title_generic);
                    PowerNotificationWarnings$$ExternalSyntheticLambda7 powerNotificationWarnings$$ExternalSyntheticLambda7 = new PowerNotificationWarnings$$ExternalSyntheticLambda7();
                    powerNotificationWarnings$$ExternalSyntheticLambda7.f$0 = powerNotificationWarnings2;
                    powerNotificationWarnings$$ExternalSyntheticLambda7.f$1 = i2;
                    powerNotificationWarnings$$ExternalSyntheticLambda7.f$2 = i3;
                    VarHandle.storeStoreFence();
                    systemUIDialogCreate.setPositiveButton(android.R.string.conversation_title_fallback_group_chat, powerNotificationWarnings$$ExternalSyntheticLambda7);
                    i = 1;
                } else {
                    systemUIDialogCreate.setTitle(R.string.battery_saver_confirmation_title);
                    PowerNotificationWarnings$$ExternalSyntheticLambda1 powerNotificationWarnings$$ExternalSyntheticLambda1 = new PowerNotificationWarnings$$ExternalSyntheticLambda1(2);
                    powerNotificationWarnings$$ExternalSyntheticLambda1.f$0 = powerNotificationWarnings2;
                    VarHandle.storeStoreFence();
                    systemUIDialogCreate.setPositiveButton(R.string.battery_saver_confirmation_ok, powerNotificationWarnings$$ExternalSyntheticLambda1);
                    PowerNotificationWarnings$$ExternalSyntheticLambda1 powerNotificationWarnings$$ExternalSyntheticLambda12 = new PowerNotificationWarnings$$ExternalSyntheticLambda1(3);
                    powerNotificationWarnings$$ExternalSyntheticLambda12.f$0 = powerNotificationWarnings2;
                    VarHandle.storeStoreFence();
                    i = 1;
                    systemUIDialogCreate.setNegativeButton(android.R.string.cancel, powerNotificationWarnings$$ExternalSyntheticLambda12, true);
                }
                SystemUIDialog.setShowForAllUsers(systemUIDialogCreate);
                PowerNotificationWarnings$$ExternalSyntheticLambda3 powerNotificationWarnings$$ExternalSyntheticLambda3 = new PowerNotificationWarnings$$ExternalSyntheticLambda3(i);
                powerNotificationWarnings$$ExternalSyntheticLambda3.f$0 = powerNotificationWarnings2;
                VarHandle.storeStoreFence();
                systemUIDialogCreate.setOnDismissListener(powerNotificationWarnings$$ExternalSyntheticLambda3);
                WeakReference weakReference = (WeakReference) ((BatteryControllerImpl) ((BatteryController) lazy.get())).mPowerSaverStartExpandable.get();
                if (weakReference == null || weakReference.get() == null || (controllerM = ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "start_power_saver", (Expandable) weakReference.get())) == null) {
                    systemUIDialogCreate.show();
                } else {
                    powerNotificationWarnings2.mDialogTransitionAnimator.show(systemUIDialogCreate, controllerM, false);
                }
                powerNotificationWarnings2.logEvent(BatteryWarningEvents$LowBatteryWarningEvent.SAVER_CONFIRM_DIALOG);
                powerNotificationWarnings2.mSaverConfirmation = systemUIDialogCreate;
                ((BatteryControllerImpl) ((BatteryController) lazy.get())).mPowerSaverStartExpandable.set(null);
                return;
            }
            if (action.equals("PNW.dismissedWarning")) {
                PowerNotificationWarnings.this.logEvent(BatteryWarningEvents$LowBatteryWarningEvent.LOW_BATTERY_NOTIFICATION_CANCEL);
                PowerNotificationWarnings.this.dismissLowBatteryWarning();
                return;
            }
            if ("PNW.clickedTempWarning".equals(action)) {
                PowerNotificationWarnings.this.dismissHighTemperatureWarningInternal();
                PowerNotificationWarnings powerNotificationWarnings3 = PowerNotificationWarnings.this;
                if (powerNotificationWarnings3.mHighTempDialog != null) {
                    return;
                }
                SystemUIDialog systemUIDialogCreate2 = powerNotificationWarnings3.mSystemUIDialogFactory.create();
                systemUIDialogCreate2.setIconAttribute(android.R.attr.alertDialogIcon);
                systemUIDialogCreate2.setTitle(R.string.high_temp_title);
                systemUIDialogCreate2.setMessage(R.string.high_temp_dialog_message);
                systemUIDialogCreate2.setPositiveButton(android.R.string.ok, null);
                SystemUIDialog.setShowForAllUsers(systemUIDialogCreate2);
                PowerNotificationWarnings$$ExternalSyntheticLambda3 powerNotificationWarnings$$ExternalSyntheticLambda32 = new PowerNotificationWarnings$$ExternalSyntheticLambda3(3);
                powerNotificationWarnings$$ExternalSyntheticLambda32.f$0 = powerNotificationWarnings3;
                VarHandle.storeStoreFence();
                systemUIDialogCreate2.setOnDismissListener(powerNotificationWarnings$$ExternalSyntheticLambda32);
                String string2 = powerNotificationWarnings3.mContext.getString(R.string.high_temp_dialog_help_url);
                if (!string2.isEmpty()) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.this$0 = powerNotificationWarnings3;
                    anonymousClass1.val$url = string2;
                    VarHandle.storeStoreFence();
                    systemUIDialogCreate2.setNeutralButton(R.string.high_temp_dialog_help_text, anonymousClass1, true);
                }
                systemUIDialogCreate2.show();
                powerNotificationWarnings3.mHighTempDialog = systemUIDialogCreate2;
                return;
            }
            if ("PNW.dismissedTempWarning".equals(action)) {
                PowerNotificationWarnings.this.dismissHighTemperatureWarningInternal();
                return;
            }
            if ("PNW.clickedThermalShutdownWarning".equals(action)) {
                PowerNotificationWarnings.this.dismissThermalShutdownWarning();
                PowerNotificationWarnings powerNotificationWarnings4 = PowerNotificationWarnings.this;
                if (powerNotificationWarnings4.mThermalShutdownDialog != null) {
                    return;
                }
                SystemUIDialog systemUIDialogCreate3 = powerNotificationWarnings4.mSystemUIDialogFactory.create();
                systemUIDialogCreate3.setIconAttribute(android.R.attr.alertDialogIcon);
                systemUIDialogCreate3.setTitle(R.string.thermal_shutdown_title);
                systemUIDialogCreate3.setMessage(R.string.thermal_shutdown_dialog_message);
                systemUIDialogCreate3.setPositiveButton(android.R.string.ok, null);
                SystemUIDialog.setShowForAllUsers(systemUIDialogCreate3);
                PowerNotificationWarnings$$ExternalSyntheticLambda3 powerNotificationWarnings$$ExternalSyntheticLambda33 = new PowerNotificationWarnings$$ExternalSyntheticLambda3(2);
                powerNotificationWarnings$$ExternalSyntheticLambda33.f$0 = powerNotificationWarnings4;
                VarHandle.storeStoreFence();
                systemUIDialogCreate3.setOnDismissListener(powerNotificationWarnings$$ExternalSyntheticLambda33);
                String string3 = powerNotificationWarnings4.mContext.getString(R.string.thermal_shutdown_dialog_help_url);
                if (!string3.isEmpty()) {
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
                    anonymousClass12.this$0 = powerNotificationWarnings4;
                    anonymousClass12.val$url = string3;
                    VarHandle.storeStoreFence();
                    systemUIDialogCreate3.setNeutralButton(R.string.thermal_shutdown_dialog_help_text, anonymousClass12, true);
                }
                systemUIDialogCreate3.show();
                powerNotificationWarnings4.mThermalShutdownDialog = systemUIDialogCreate3;
                return;
            }
            if ("PNW.dismissedThermalShutdownWarning".equals(action)) {
                PowerNotificationWarnings.this.dismissThermalShutdownWarning();
                return;
            }
            if ("PNW.autoSaverSuggestion".equals(action)) {
                PowerNotificationWarnings powerNotificationWarnings5 = PowerNotificationWarnings.this;
                powerNotificationWarnings5.mShowAutoSaverSuggestion = true;
                powerNotificationWarnings5.updateNotification();
                return;
            }
            if ("PNW.dismissAutoSaverSuggestion".equals(action)) {
                PowerNotificationWarnings powerNotificationWarnings6 = PowerNotificationWarnings.this;
                powerNotificationWarnings6.mShowAutoSaverSuggestion = false;
                powerNotificationWarnings6.updateNotification();
                return;
            }
            if (!"PNW.enableAutoSaver".equals(action)) {
                if ("PNW.autoSaverNoThanks".equals(action)) {
                    PowerNotificationWarnings powerNotificationWarnings7 = PowerNotificationWarnings.this;
                    powerNotificationWarnings7.mShowAutoSaverSuggestion = false;
                    powerNotificationWarnings7.updateNotification();
                    Settings.Secure.putInt(context.getContentResolver(), "suppress_auto_battery_saver_suggestion", 1);
                    return;
                }
                return;
            }
            PowerNotificationWarnings powerNotificationWarnings8 = PowerNotificationWarnings.this;
            powerNotificationWarnings8.mShowAutoSaverSuggestion = false;
            powerNotificationWarnings8.updateNotification();
            PowerNotificationWarnings powerNotificationWarnings9 = PowerNotificationWarnings.this;
            Intent intent2 = new Intent("com.android.settings.BATTERY_SAVER_SCHEDULE_SETTINGS");
            intent2.setFlags(268468224);
            powerNotificationWarnings9.mActivityStarter.startActivity(intent2, true);
        }
    }

    static {
        new AudioAttributes.Builder().setContentType(4).setUsage(13).build();
    }

    public PowerNotificationWarnings(Context context, ActivityStarter activityStarter, BroadcastSender broadcastSender, Lazy lazy, DialogTransitionAnimator dialogTransitionAnimator, UiEventLogger uiEventLogger, UserTracker userTracker, SystemUIDialog.Factory factory) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.mHandler = handler;
        Receiver receiver = new Receiver();
        this.mOpenBatterySettings = new Intent("android.intent.action.POWER_USAGE_SUMMARY").setFlags(1551892480);
        this.mOpenBatterySaverSettings = new Intent("android.settings.BATTERY_SAVER_SETTINGS").setFlags(1551892480);
        this.mContext = context;
        this.mSystemUIDialogFactory = factory;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        this.mNoMan = notificationManager;
        this.mPowerMan = (PowerManager) context.getSystemService("power");
        this.mKeyguard = (KeyguardManager) context.getSystemService(KeyguardManager.class);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("PNW.batterySaverSettings");
        intentFilter.addAction("PNW.startSaver");
        intentFilter.addAction("PNW.dismissedWarning");
        intentFilter.addAction("PNW.clickedTempWarning");
        intentFilter.addAction("PNW.dismissedTempWarning");
        intentFilter.addAction("PNW.clickedThermalShutdownWarning");
        intentFilter.addAction("PNW.dismissedThermalShutdownWarning");
        intentFilter.addAction("PNW.startSaverConfirmation");
        intentFilter.addAction("PNW.autoSaverSuggestion");
        intentFilter.addAction("PNW.enableAutoSaver");
        intentFilter.addAction("PNW.autoSaverNoThanks");
        intentFilter.addAction("PNW.dismissAutoSaverSuggestion");
        context.registerReceiverAsUser(receiver, UserHandle.ALL, intentFilter, "android.permission.DEVICE_POWER", handler, 2);
        this.mActivityStarter = activityStarter;
        this.mBroadcastSender = broadcastSender;
        this.mBatteryControllerLazy = lazy;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mUiEventLogger = uiEventLogger;
        this.mUserTracker = userTracker;
        this.mUseExtraSaverConfirmation = context.getResources().getBoolean(R.bool.config_extra_battery_saver_confirmation);
        if (context.getPackageManager().hasSystemFeature("android.software.leanback")) {
            notificationManager.createNotificationChannel(new NotificationChannel("powernotifications.battery.tv", context.getString(R.string.battery_notification_channel_tv), 4));
        }
    }

    public final void dismissHighTemperatureWarningInternal() {
        this.mNoMan.cancelAsUser("high_temp", 4, UserHandle.ALL);
        this.mHighTempWarning = false;
    }

    public final void dismissLowBatteryNotification() {
        if (this.mWarning) {
            Slog.i("PowerUI.Notification", "dismissing low battery notification");
        }
        this.mWarning = false;
        updateNotification();
    }

    public final void dismissLowBatteryWarning() {
        if (DEBUG) {
            Slog.d("PowerUI.Notification", "dismissing low battery warning: level=" + this.mBatteryLevel);
        }
        dismissLowBatteryNotification();
    }

    public void dismissThermalShutdownWarning() {
        this.mNoMan.cancelAsUser("high_temp", 39, UserHandle.ALL);
    }

    public Dialog getSaverConfirmationDialog() {
        return this.mSaverConfirmation;
    }

    public final void logEvent(BatteryWarningEvents$LowBatteryWarningEvent batteryWarningEvents$LowBatteryWarningEvent) {
        UiEventLogger uiEventLogger = this.mUiEventLogger;
        if (uiEventLogger != null) {
            uiEventLogger.log(batteryWarningEvents$LowBatteryWarningEvent);
        }
    }

    public final PendingIntent pendingBroadcast(String str) {
        return PendingIntent.getBroadcastAsUser(this.mContext, 0, new Intent(str).setPackage(this.mContext.getPackageName()).setFlags(268435456), 67108864, UserHandle.CURRENT);
    }

    public final void updateNotification() {
        if (DEBUG) {
            Slog.d("PowerUI.Notification", "updateNotification mWarning=" + this.mWarning + " mPlaySound=" + this.mPlaySound + " mInvalidCharger=" + this.mInvalidCharger);
        }
        if (this.mInvalidCharger) {
            Notification.Builder color = new Notification.Builder(this.mContext, "ALR").setSmallIcon(R.drawable.ic_power_low).setWhen(0L).setShowWhen(false).setOngoing(true).setContentTitle(this.mContext.getString(R.string.invalid_charger_title)).setContentText(this.mContext.getString(R.string.invalid_charger_text)).setColor(this.mContext.getColor(android.R.color.system_notification_accent_color));
            NotificationUtils.overrideNotificationAppName(this.mContext, color, false);
            Notification notificationBuild = color.build();
            NotificationManager notificationManager = this.mNoMan;
            UserHandle userHandle = UserHandle.ALL;
            notificationManager.cancelAsUser("low_battery", 3, userHandle);
            this.mNoMan.notifyAsUser("low_battery", 2, notificationBuild, userHandle);
            this.mShowing = 3;
            return;
        }
        if (!this.mWarning) {
            if (!this.mShowAutoSaverSuggestion) {
                NotificationManager notificationManager2 = this.mNoMan;
                UserHandle userHandle2 = UserHandle.ALL;
                notificationManager2.cancelAsUser("low_battery", 2, userHandle2);
                this.mNoMan.cancelAsUser("low_battery", 3, userHandle2);
                this.mNoMan.cancelAsUser("auto_saver", 49, userHandle2);
                this.mShowing = 0;
                return;
            }
            if (this.mShowing != 4) {
                String string = this.mContext.getString(R.string.auto_saver_text);
                Notification.Builder contentText = new Notification.Builder(this.mContext, "HNT").setSmallIcon(R.drawable.ic_power_saver).setWhen(0L).setShowWhen(false).setContentTitle(this.mContext.getString(R.string.auto_saver_title)).setStyle(new Notification.BigTextStyle().bigText(string)).setContentText(string);
                contentText.setContentIntent(pendingBroadcast("PNW.enableAutoSaver"));
                contentText.setDeleteIntent(pendingBroadcast("PNW.dismissAutoSaverSuggestion"));
                contentText.addAction(0, this.mContext.getString(R.string.no_auto_saver_action), pendingBroadcast("PNW.autoSaverNoThanks"));
                NotificationUtils.overrideNotificationAppName(this.mContext, contentText, false);
                this.mNoMan.notifyAsUser("auto_saver", 49, contentText.build(), UserHandle.ALL);
            }
            this.mShowing = 4;
            return;
        }
        ContentResolver contentResolver = this.mContext.getContentResolver();
        if (Settings.Global.getInt(contentResolver, "automatic_power_save_mode", 0) != 0 || Settings.Global.getInt(contentResolver, "low_power_trigger_level", 0) <= 0) {
            String str = NumberFormat.getPercentInstance().format(((double) this.mCurrentBatterySnapshot.batteryLevel) / 100.0d);
            String string2 = this.mContext.getString(R.string.battery_low_title);
            String string3 = this.mContext.getString(R.string.battery_low_description, str);
            Notification.Builder builderExtend = new Notification.Builder(this.mContext, "BAT").setSmallIcon(R.drawable.ic_power_low).setWhen(this.mWarningTriggerTimeMs).setShowWhen(false).setContentText(string3).setContentTitle(string2).setOnlyAlertOnce(true).setDeleteIntent(pendingBroadcast("PNW.dismissedWarning")).setStyle(new Notification.BigTextStyle().bigText(string3)).setVisibility(1).extend(new Notification.TvExtender().setChannelId("powernotifications.battery.tv"));
            if (this.mOpenBatterySettings.resolveActivity(this.mContext.getPackageManager()) != null) {
                builderExtend.setContentIntent(pendingBroadcast("PNW.batterySaverSettings"));
            }
            this.mCurrentBatterySnapshot.getClass();
            if (this.mBucket >= -1) {
                this.mCurrentBatterySnapshot.getClass();
                this.mCurrentBatterySnapshot.getClass();
            } else {
                builderExtend.setColor(Utils.getColorAttrDefaultColor(android.R.attr.colorError, 0, this.mContext));
            }
            if (!this.mPowerMan.isPowerSaveMode()) {
                builderExtend.addAction(0, this.mContext.getString(R.string.battery_saver_dismiss_action), pendingBroadcast("PNW.dismissedWarning"));
                builderExtend.addAction(0, this.mContext.getString(R.string.battery_saver_start_action), pendingBroadcast("PNW.startSaver"));
            }
            builderExtend.setOnlyAlertOnce(!this.mPlaySound);
            this.mPlaySound = false;
            NotificationUtils.overrideNotificationAppName(this.mContext, builderExtend, false);
            Notification notificationBuild2 = builderExtend.build();
            NotificationManager notificationManager3 = this.mNoMan;
            UserHandle userHandle3 = UserHandle.ALL;
            notificationManager3.cancelAsUser("low_battery", 2, userHandle3);
            this.mNoMan.notifyAsUser("low_battery", 3, notificationBuild2, userHandle3);
        }
        this.mShowing = 1;
    }
}
