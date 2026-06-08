package com.android.settingslib.notification.modes;

import android.R;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.service.notification.Condition;
import android.service.notification.ZenModeConfig;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.util.Slog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import com.android.internal.policy.PhoneWindow;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EnableDndDialogFactory {
    protected static final int COUNTDOWN_ALARM_CONDITION_INDEX = 2;
    protected static final int COUNTDOWN_CONDITION_INDEX = 1;
    public static final boolean DEBUG = Log.isLoggable("EnableDndDialogFactory", 3);
    public static final int DEFAULT_BUCKET_INDEX;
    protected static final int FOREVER_CONDITION_INDEX = 0;
    public static final int MAX_BUCKET_MINUTES;
    public static final int[] MINUTE_BUCKETS;
    public static final int MIN_BUCKET_MINUTES;
    public AlarmManager mAlarmManager;
    public int mBucketIndex = -1;
    protected Context mContext;
    protected Uri mForeverId;
    protected LayoutInflater mLayoutInflater;
    public final EnableDndDialogMetricsLogger mMetricsLogger;
    protected NotificationManager mNotificationManager;
    public int mUserId;
    protected TextView mZenAlarmWarning;
    public RadioGroup mZenRadioGroup;
    protected LinearLayout mZenRadioGroupContent;

    /* JADX INFO: renamed from: com.android.settingslib.notification.modes.EnableDndDialogFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DialogInterface.OnClickListener {
        public /* synthetic */ EnableDndDialogFactory this$0;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ConditionTag conditionTagAt = this.this$0.getConditionTagAt(this.this$0.mZenRadioGroup.getCheckedRadioButtonId());
            if (this.this$0.isForever(conditionTagAt.condition)) {
                this.this$0.mMetricsLogger.logOnEnableZenModeForever();
            } else if (this.this$0.isAlarm(conditionTagAt.condition)) {
                this.this$0.mMetricsLogger.logOnEnableZenModeUntilAlarm();
            } else if (this.this$0.isCountdown(conditionTagAt.condition)) {
                this.this$0.mMetricsLogger.logOnEnableZenModeUntilCountdown();
            } else {
                Slog.d("EnableDndDialogFactory", "Invalid manual condition: " + conditionTagAt.condition);
            }
            EnableDndDialogFactory enableDndDialogFactory = this.this$0;
            NotificationManager notificationManager = enableDndDialogFactory.mNotificationManager;
            Condition condition = conditionTagAt.condition;
            notificationManager.setZenMode(1, (enableDndDialogFactory.isForever(condition) || condition == null) ? null : condition.id, "EnableDndDialogFactory", true);
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.notification.modes.EnableDndDialogFactory$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements CompoundButton.OnCheckedChangeListener {
        public /* synthetic */ EnableDndDialogFactory this$0;
        public /* synthetic */ Uri val$conditionId;
        public /* synthetic */ ConditionTag val$tag;

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                if (EnableDndDialogFactory.DEBUG) {
                    Log.d("EnableDndDialogFactory", "onCheckedChanged " + this.val$conditionId);
                }
                this.this$0.mMetricsLogger.logOnConditionSelected();
                EnableDndDialogFactory enableDndDialogFactory = this.this$0;
                String strComputeAlarmWarningText = enableDndDialogFactory.computeAlarmWarningText(this.val$tag.condition);
                enableDndDialogFactory.mZenAlarmWarning.setText(strComputeAlarmWarningText);
                enableDndDialogFactory.mZenAlarmWarning.setVisibility(strComputeAlarmWarningText == null ? 8 : 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.notification.modes.EnableDndDialogFactory$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ EnableDndDialogFactory this$0;
        public /* synthetic */ View val$row;
        public /* synthetic */ int val$rowId;
        public /* synthetic */ ConditionTag val$tag;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    EnableDndDialogFactory.m906$$Nest$monClickTimeButton(this.this$0, this.val$row, this.val$tag, false, this.val$rowId);
                    this.val$tag.rb.setAccessibilityLiveRegion(1);
                    break;
                default:
                    EnableDndDialogFactory.m906$$Nest$monClickTimeButton(this.this$0, this.val$row, this.val$tag, true, this.val$rowId);
                    this.val$tag.rb.setAccessibilityLiveRegion(1);
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class ConditionTag {
        public Condition condition;
        public RadioButton rb;
    }

    /* JADX INFO: renamed from: -$$Nest$monClickTimeButton, reason: not valid java name */
    public static void m906$$Nest$monClickTimeButton(EnableDndDialogFactory enableDndDialogFactory, View view, ConditionTag conditionTag, boolean z, int i) {
        Condition timeCondition;
        enableDndDialogFactory.mMetricsLogger.logOnClickTimeButton(z);
        int[] iArr = MINUTE_BUCKETS;
        int length = iArr.length;
        int i2 = enableDndDialogFactory.mBucketIndex;
        if (i2 == -1) {
            Condition condition = conditionTag.condition;
            timeCondition = null;
            long jTryParseCountdownConditionId = ZenModeConfig.tryParseCountdownConditionId(condition != null ? condition.id : null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (int i3 = 0; i3 < length; i3++) {
                int i4 = z ? i3 : (length - 1) - i3;
                int i5 = iArr[i4];
                long j = jCurrentTimeMillis + ((long) (60000 * i5));
                if ((z && j > jTryParseCountdownConditionId) || (!z && j < jTryParseCountdownConditionId)) {
                    enableDndDialogFactory.mBucketIndex = i4;
                    timeCondition = ZenModeConfig.toTimeCondition(enableDndDialogFactory.mContext, j, i5, ActivityManager.getCurrentUser(), false);
                    break;
                }
            }
            if (timeCondition == null) {
                int i6 = DEFAULT_BUCKET_INDEX;
                enableDndDialogFactory.mBucketIndex = i6;
                timeCondition = ZenModeConfig.toTimeCondition(enableDndDialogFactory.mContext, iArr[i6], ActivityManager.getCurrentUser());
            }
        } else {
            int iMax = Math.max(0, Math.min(length - 1, i2 + (z ? 1 : -1)));
            enableDndDialogFactory.mBucketIndex = iMax;
            timeCondition = ZenModeConfig.toTimeCondition(enableDndDialogFactory.mContext, iArr[iMax], ActivityManager.getCurrentUser());
        }
        enableDndDialogFactory.bind(timeCondition, view, i);
        String strComputeAlarmWarningText = enableDndDialogFactory.computeAlarmWarningText(conditionTag.condition);
        enableDndDialogFactory.mZenAlarmWarning.setText(strComputeAlarmWarningText);
        enableDndDialogFactory.mZenAlarmWarning.setVisibility(strComputeAlarmWarningText == null ? 8 : 0);
        conditionTag.rb.setChecked(true);
    }

    static {
        int[] iArr = ZenModeConfig.MINUTE_BUCKETS;
        MINUTE_BUCKETS = iArr;
        MIN_BUCKET_MINUTES = iArr[0];
        MAX_BUCKET_MINUTES = iArr[iArr.length - 1];
        DEFAULT_BUCKET_INDEX = Arrays.binarySearch(iArr, 60);
    }

    public EnableDndDialogFactory(Context context, EnableDndDialogMetricsLogger enableDndDialogMetricsLogger) {
        this.mContext = context;
        this.mMetricsLogger = enableDndDialogMetricsLogger;
    }

    public void bind(Condition condition, View view, int i) {
        if (condition == null) {
            throw new IllegalArgumentException("condition must not be null");
        }
        int i2 = 0;
        boolean z = true;
        boolean z2 = condition.state == 1;
        ConditionTag conditionTag = view.getTag() != null ? (ConditionTag) view.getTag() : new ConditionTag();
        view.setTag(conditionTag);
        RadioButton radioButton = conditionTag.rb;
        boolean z3 = radioButton == null;
        if (radioButton == null) {
            conditionTag.rb = (RadioButton) this.mZenRadioGroup.getChildAt(i);
        }
        conditionTag.condition = condition;
        Uri uri = condition.id;
        if (DEBUG) {
            Log.d("EnableDndDialogFactory", "bind i=" + this.mZenRadioGroupContent.indexOfChild(view) + " first=" + z3 + " condition=" + uri);
        }
        conditionTag.rb.setEnabled(z2);
        RadioButton radioButton2 = conditionTag.rb;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.val$conditionId = uri;
        anonymousClass2.val$tag = conditionTag;
        VarHandle.storeStoreFence();
        radioButton2.setOnCheckedChangeListener(anonymousClass2);
        String str = !TextUtils.isEmpty(condition.line1) ? condition.line1 : condition.summary;
        String str2 = condition.line2;
        if (TextUtils.isEmpty(str2)) {
            conditionTag.rb.setText(str);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) str).append((CharSequence) "\n").append(str2, new RelativeSizeSpan(0.875f), 0);
            conditionTag.rb.setText(spannableStringBuilder);
        }
        long jTryParseCountdownConditionId = ZenModeConfig.tryParseCountdownConditionId(uri);
        ImageView imageView = (ImageView) view.findViewById(R.id.button1);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.button2);
        if (i != 1 || jTryParseCountdownConditionId <= 0) {
            if (imageView != null) {
                ((ViewGroup) view).removeView(imageView);
            }
            if (imageView2 != null) {
                ((ViewGroup) view).removeView(imageView2);
            }
        } else {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(i2);
            anonymousClass3.this$0 = this;
            anonymousClass3.val$row = view;
            anonymousClass3.val$tag = conditionTag;
            anonymousClass3.val$rowId = i;
            VarHandle.storeStoreFence();
            imageView.setOnClickListener(anonymousClass3);
            AnonymousClass3 anonymousClass32 = new AnonymousClass3(z ? 1 : 0);
            anonymousClass32.this$0 = this;
            anonymousClass32.val$row = view;
            anonymousClass32.val$tag = conditionTag;
            anonymousClass32.val$rowId = i;
            VarHandle.storeStoreFence();
            imageView2.setOnClickListener(anonymousClass32);
            int i3 = this.mBucketIndex;
            if (i3 > -1) {
                imageView.setEnabled(i3 > 0);
                imageView2.setEnabled(this.mBucketIndex < MINUTE_BUCKETS.length - 1);
            } else {
                imageView.setEnabled(jTryParseCountdownConditionId - System.currentTimeMillis() > ((long) (MIN_BUCKET_MINUTES * 60000)));
                imageView2.setEnabled(!Objects.equals(condition.summary, ZenModeConfig.toTimeCondition(this.mContext, MAX_BUCKET_MINUTES, ActivityManager.getCurrentUser()).summary));
            }
            imageView.setAlpha(imageView.isEnabled() ? 1.0f : 0.5f);
            imageView2.setAlpha(imageView2.isEnabled() ? 1.0f : 0.5f);
        }
        view.setVisibility(0);
    }

    public void bindConditions(Condition condition) {
        bind(forever(), this.mZenRadioGroupContent.getChildAt(0), 0);
        if (condition == null) {
            bindGenericCountdown();
            bindNextAlarm(getTimeUntilNextAlarmCondition());
            return;
        }
        if (isForever(condition)) {
            getConditionTagAt(0).rb.setChecked(true);
            bindGenericCountdown();
            bindNextAlarm(getTimeUntilNextAlarmCondition());
        } else if (isAlarm(condition)) {
            bindGenericCountdown();
            bindNextAlarm(condition);
            getConditionTagAt(2).rb.setChecked(true);
        } else if (isCountdown(condition)) {
            bindNextAlarm(getTimeUntilNextAlarmCondition());
            bind(condition, this.mZenRadioGroupContent.getChildAt(1), 1);
            getConditionTagAt(1).rb.setChecked(true);
        } else {
            Slog.d("EnableDndDialogFactory", "Invalid manual condition: " + condition);
        }
    }

    public void bindGenericCountdown() {
        int i = DEFAULT_BUCKET_INDEX;
        this.mBucketIndex = i;
        bind(ZenModeConfig.toTimeCondition(this.mContext, MINUTE_BUCKETS[i], ActivityManager.getCurrentUser()), this.mZenRadioGroupContent.getChildAt(1), 1);
    }

    public void bindNextAlarm(Condition condition) {
        View childAt = this.mZenRadioGroupContent.getChildAt(2);
        if (condition != null) {
            bind(condition, childAt, 2);
        }
        ConditionTag conditionTag = (ConditionTag) childAt.getTag();
        boolean z = (conditionTag == null || conditionTag.condition == null) ? false : true;
        this.mZenRadioGroup.getChildAt(2).setVisibility(z ? 0 : 8);
        childAt.setVisibility(z ? 0 : 8);
    }

    public String computeAlarmWarningText(Condition condition) {
        int i;
        if ((this.mNotificationManager.getNotificationPolicy().priorityCategories & 32) != 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AlarmManager.AlarmClockInfo nextAlarmClock = this.mAlarmManager.getNextAlarmClock(this.mUserId);
        long triggerTime = nextAlarmClock != null ? nextAlarmClock.getTriggerTime() : 0L;
        if (triggerTime < jCurrentTimeMillis) {
            return null;
        }
        if (condition == null || isForever(condition)) {
            i = com.android.wm.shell.R.string.zen_alarm_warning_indef;
        } else {
            long jTryParseCountdownConditionId = ZenModeConfig.tryParseCountdownConditionId(condition.id);
            i = (jTryParseCountdownConditionId <= jCurrentTimeMillis || triggerTime >= jTryParseCountdownConditionId) ? 0 : com.android.wm.shell.R.string.zen_alarm_warning;
        }
        if (i == 0) {
            return null;
        }
        return this.mContext.getResources().getString(i, getTime(triggerTime, jCurrentTimeMillis));
    }

    public final AlertDialog createDialog() {
        this.mNotificationManager = (NotificationManager) this.mContext.getSystemService("notification");
        this.mForeverId = Condition.newId(this.mContext).appendPath("forever").build();
        this.mAlarmManager = (AlarmManager) this.mContext.getSystemService("alarm");
        this.mUserId = this.mContext.getUserId();
        AlertDialog.Builder title = new AlertDialog.Builder(this.mContext, com.android.wm.shell.R.style.Theme_SystemUI_Dialog).setTitle(com.android.wm.shell.R.string.zen_mode_settings_turn_on_dialog_title);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        AlertDialog.Builder positiveButton = title.setPositiveButton(com.android.wm.shell.R.string.zen_mode_enable_dialog_turn_on, anonymousClass1);
        positiveButton.setNeutralButton(R.string.cancel, (DialogInterface.OnClickListener) null);
        if (this.mLayoutInflater == null) {
            this.mLayoutInflater = new PhoneWindow(this.mContext).getLayoutInflater();
        }
        View viewInflate = this.mLayoutInflater.inflate(com.android.wm.shell.R.layout.zen_mode_turn_on_dialog_container, (ViewGroup) null);
        ScrollView scrollView = (ScrollView) viewInflate.findViewById(com.android.wm.shell.R.id.container);
        this.mZenRadioGroup = (RadioGroup) scrollView.findViewById(com.android.wm.shell.R.id.zen_radio_buttons);
        this.mZenRadioGroupContent = (LinearLayout) scrollView.findViewById(com.android.wm.shell.R.id.zen_radio_buttons_content);
        this.mZenAlarmWarning = (TextView) scrollView.findViewById(com.android.wm.shell.R.id.zen_alarm_warning);
        for (int i = 0; i < 3; i++) {
            View viewInflate2 = this.mLayoutInflater.inflate(com.android.wm.shell.R.layout.zen_mode_radio_button, (ViewGroup) this.mZenRadioGroup, false);
            this.mZenRadioGroup.addView(viewInflate2);
            viewInflate2.setId(i);
            View viewInflate3 = this.mLayoutInflater.inflate(com.android.wm.shell.R.layout.zen_mode_condition_plusminus, (ViewGroup) this.mZenRadioGroupContent, false);
            viewInflate3.setId(i + 3);
            this.mZenRadioGroupContent.addView(viewInflate3);
        }
        int childCount = this.mZenRadioGroupContent.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            this.mZenRadioGroupContent.getChildAt(i2).setVisibility(8);
        }
        this.mZenAlarmWarning.setVisibility(8);
        bindConditions(forever());
        positiveButton.setView(viewInflate);
        return positiveButton.create();
    }

    public final Condition forever() {
        return new Condition(Condition.newId(this.mContext).appendPath("forever").build(), this.mContext.getString(17042224), "", "", 0, 1, 0);
    }

    public ConditionTag getConditionTagAt(int i) {
        return (ConditionTag) this.mZenRadioGroupContent.getChildAt(i).getTag();
    }

    public String getTime(long j, long j2) {
        boolean z = j - j2 < 86400000;
        boolean zIs24HourFormat = DateFormat.is24HourFormat(this.mContext, ActivityManager.getCurrentUser());
        return this.mContext.getResources().getString(z ? com.android.wm.shell.R.string.alarm_template : com.android.wm.shell.R.string.alarm_template_far, DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), z ? zIs24HourFormat ? "Hm" : "hma" : zIs24HourFormat ? "EEEHm" : "EEEhma"), j));
    }

    public Condition getTimeUntilNextAlarmCondition() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(11, 0);
        gregorianCalendar.set(12, 0);
        gregorianCalendar.set(13, 0);
        gregorianCalendar.set(14, 0);
        gregorianCalendar.add(5, 6);
        AlarmManager.AlarmClockInfo nextAlarmClock = this.mAlarmManager.getNextAlarmClock(this.mUserId);
        long triggerTime = nextAlarmClock != null ? nextAlarmClock.getTriggerTime() : 0L;
        if (triggerTime <= 0) {
            return null;
        }
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTimeInMillis(triggerTime);
        gregorianCalendar2.set(11, 0);
        gregorianCalendar2.set(12, 0);
        gregorianCalendar2.set(13, 0);
        gregorianCalendar2.set(14, 0);
        if (gregorianCalendar.compareTo((Calendar) gregorianCalendar2) >= 0) {
            return ZenModeConfig.toNextAlarmCondition(this.mContext, triggerTime, ActivityManager.getCurrentUser());
        }
        return null;
    }

    public boolean isAlarm(Condition condition) {
        return condition != null && ZenModeConfig.isValidCountdownToAlarmConditionId(condition.id);
    }

    public boolean isCountdown(Condition condition) {
        return condition != null && ZenModeConfig.isValidCountdownConditionId(condition.id);
    }

    public final boolean isForever(Condition condition) {
        return condition != null && this.mForeverId.equals(condition.id);
    }
}
