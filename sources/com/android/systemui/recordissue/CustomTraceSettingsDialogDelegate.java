package com.android.systemui.recordissue;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;
import com.android.systemui.recordissue.RecordIssueDialogDelegate$onIssueTypeClicked$1$1$1;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.traceur.PresetTraceConfigs;
import com.android.traceur.TraceConfig;
import com.android.wm.shell.R;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTraceSettingsDialogDelegate implements SystemUIDialog.Delegate {
    public TraceConfig.Builder builder;
    public CustomTraceState customTraceState;
    public SystemUIDialog.Factory factory;
    public RecordIssueDialogDelegate$onIssueTypeClicked$1$1$1.AnonymousClass1 onSave;
    public Set tagTitles;

    /* JADX INFO: renamed from: com.android.systemui.recordissue.CustomTraceSettingsDialogDelegate$setupSingleChoiceText$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ int $alertTitleRes;
        public /* synthetic */ String[] $names;
        public /* synthetic */ Consumer $onChosen;
        public /* synthetic */ int $startingIndex;
        public /* synthetic */ TextView $this_setupSingleChoiceText;
        public /* synthetic */ List $values;
        public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = this.$this_setupSingleChoiceText.getContext();
            int i = this.$alertTitleRes;
            String[] strArr = this.$names;
            int i2 = this.$startingIndex;
            TextView textView = this.$this_setupSingleChoiceText;
            Consumer consumer = this.$onChosen;
            List list = this.$values;
            AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.Theme_SystemUI_Dialog_Alert);
            builder.setTitle(i);
            CustomTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1 customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1 = new CustomTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1();
            customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1.$this_setupSingleChoiceText = textView;
            customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1.$alertTitleRes = i;
            customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1.$names = strArr;
            customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1.$onChosen = consumer;
            customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1.$values = list;
            VarHandle.storeStoreFence();
            builder.setSingleChoiceItems(strArr, i2, customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1);
            AlertDialog alertDialogCreate = builder.create();
            SystemUIDialog.applyFlags(alertDialogCreate, true);
            alertDialogCreate.show();
        }
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void beforeCreate(Dialog dialog) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        systemUIDialog.setTitle(R.string.custom_trace_settings_dialog_title);
        systemUIDialog.setView(LayoutInflater.from(systemUIDialog.getContext()).inflate(R.layout.custom_trace_settings_dialog, (ViewGroup) null));
        CustomTraceSettingsDialogDelegate$beforeCreate$1$1 customTraceSettingsDialogDelegate$beforeCreate$1$1 = new CustomTraceSettingsDialogDelegate$beforeCreate$1$1();
        customTraceSettingsDialogDelegate$beforeCreate$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        systemUIDialog.setPositiveButton(R.string.save, customTraceSettingsDialogDelegate$beforeCreate$1$1);
        systemUIDialog.setNegativeButton(R.string.cancel, CustomTraceSettingsDialogDelegate$beforeCreate$1$2.INSTANCE, true);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.factory;
        return factory.create(factory.mContext, this);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) throws IOException {
        String string;
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        TraceConfig.Builder builder = this.builder;
        TextView textView = (TextView) systemUIDialog.requireViewById(R.id.categories);
        String string2 = textView.getContext().getString(R.string.categories);
        Set set = builder.tags;
        if (set == null || set.equals(PresetTraceConfigs.getDefaultConfig().tags)) {
            string = textView.getContext().getString(R.string.notification_alert_title);
        } else {
            Set set2 = this.tagTitles;
            ArrayList arrayList = new ArrayList();
            for (Object obj : set2) {
                Set set3 = builder.tags;
                set3.getClass();
                if (set3.contains(StringsKt.substringBefore$default((String) obj, ": "))) {
                    arrayList.add(obj);
                }
            }
            string = CollectionsKt.joinToString$default(arrayList, null, null, null, null, 63);
        }
        textView.setText(string2 + "\n" + string);
        CustomTraceSettingsDialogDelegate$onCreate$1$1$2 customTraceSettingsDialogDelegate$onCreate$1$1$2 = new CustomTraceSettingsDialogDelegate$onCreate$1$1$2();
        customTraceSettingsDialogDelegate$onCreate$1$1$2.this$0 = this;
        customTraceSettingsDialogDelegate$onCreate$1$1$2.$this_apply = textView;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(customTraceSettingsDialogDelegate$onCreate$1$1$2);
        String string3 = systemUIDialog.getContext().getString(R.string.attach_to_bug_report);
        Switch r1 = (Switch) systemUIDialog.requireViewById(R.id.attach_to_bugreport_switch);
        r1.setChecked(builder.attachToBugreport);
        CustomTraceSettingsDialogDelegate$onCreate$1$2$1 customTraceSettingsDialogDelegate$onCreate$1$2$1 = new CustomTraceSettingsDialogDelegate$onCreate$1$2$1(0);
        customTraceSettingsDialogDelegate$onCreate$1$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        r1.setOnCheckedChangeListener(customTraceSettingsDialogDelegate$onCreate$1$2$1);
        r1.setContentDescription(string3);
        TextView textView2 = (TextView) systemUIDialog.requireViewById(R.id.cpu_buffer_size);
        int i = builder.bufferSizeKb;
        CustomTraceSettingsDialogDelegate$onCreate$1$3 customTraceSettingsDialogDelegate$onCreate$1$3 = new CustomTraceSettingsDialogDelegate$onCreate$1$3(0);
        customTraceSettingsDialogDelegate$onCreate$1$3.this$0 = this;
        VarHandle.storeStoreFence();
        setupSingleChoiceText(textView2, R.array.buffer_size_values, R.array.buffer_size_names, i, R.string.buffer_size, customTraceSettingsDialogDelegate$onCreate$1$3);
        TextView textView3 = (TextView) systemUIDialog.requireViewById(R.id.long_trace_size);
        int i2 = builder.maxLongTraceSizeMb;
        CustomTraceSettingsDialogDelegate$onCreate$1$3 customTraceSettingsDialogDelegate$onCreate$1$32 = new CustomTraceSettingsDialogDelegate$onCreate$1$3(2);
        customTraceSettingsDialogDelegate$onCreate$1$32.this$0 = this;
        VarHandle.storeStoreFence();
        setupSingleChoiceText(textView3, R.array.long_trace_size_values, R.array.long_trace_size_names, i2, R.string.max_long_trace_size, customTraceSettingsDialogDelegate$onCreate$1$32);
        TextView textView4 = (TextView) systemUIDialog.requireViewById(R.id.long_trace_duration);
        int i3 = builder.maxLongTraceDurationMinutes;
        CustomTraceSettingsDialogDelegate$onCreate$1$3 customTraceSettingsDialogDelegate$onCreate$1$33 = new CustomTraceSettingsDialogDelegate$onCreate$1$3(1);
        customTraceSettingsDialogDelegate$onCreate$1$33.this$0 = this;
        VarHandle.storeStoreFence();
        setupSingleChoiceText(textView4, R.array.long_trace_duration_values, R.array.long_trace_duration_names, i3, R.string.max_long_trace_duration, customTraceSettingsDialogDelegate$onCreate$1$33);
        String string4 = systemUIDialog.getContext().getString(R.string.long_traces);
        Switch r3 = (Switch) systemUIDialog.requireViewById(R.id.long_traces_switch);
        r3.setChecked(builder.longTrace);
        CustomTraceSettingsDialogDelegate$$ExternalSyntheticLambda0 customTraceSettingsDialogDelegate$$ExternalSyntheticLambda0 = new CustomTraceSettingsDialogDelegate$$ExternalSyntheticLambda0();
        customTraceSettingsDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
        customTraceSettingsDialogDelegate$$ExternalSyntheticLambda0.f$1 = r3;
        VarHandle.storeStoreFence();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(customTraceSettingsDialogDelegate$$ExternalSyntheticLambda0);
        float fFloatValue = r3.isChecked() ? 1.0f : ((Number) lazy.getValue()).floatValue();
        textView4.setAlpha(fFloatValue);
        textView3.setAlpha(fFloatValue);
        CustomTraceSettingsDialogDelegate$onCreate$1$4$1 customTraceSettingsDialogDelegate$onCreate$1$4$1 = new CustomTraceSettingsDialogDelegate$onCreate$1$4$1();
        customTraceSettingsDialogDelegate$onCreate$1$4$1.this$0 = this;
        customTraceSettingsDialogDelegate$onCreate$1$4$1.$longTraceDurationText = textView4;
        customTraceSettingsDialogDelegate$onCreate$1$4$1.$longTraceSizeText = textView3;
        customTraceSettingsDialogDelegate$onCreate$1$4$1.$disabledAlpha$delegate = lazy;
        VarHandle.storeStoreFence();
        r3.setOnCheckedChangeListener(customTraceSettingsDialogDelegate$onCreate$1$4$1);
        r3.setContentDescription(string4);
        String string5 = systemUIDialog.getContext().getString(R.string.winscope_tracing);
        Switch r32 = (Switch) systemUIDialog.requireViewById(R.id.winscope_switch);
        r32.setChecked(builder.winscope);
        CustomTraceSettingsDialogDelegate$onCreate$1$2$1 customTraceSettingsDialogDelegate$onCreate$1$2$12 = new CustomTraceSettingsDialogDelegate$onCreate$1$2$1(1);
        customTraceSettingsDialogDelegate$onCreate$1$2$12.this$0 = this;
        VarHandle.storeStoreFence();
        r32.setOnCheckedChangeListener(customTraceSettingsDialogDelegate$onCreate$1$2$12);
        r32.setContentDescription(string5);
        String string6 = systemUIDialog.getContext().getString(R.string.trace_debuggable_applications);
        Switch r4 = (Switch) systemUIDialog.requireViewById(R.id.trace_debuggable_apps_switch);
        r4.setChecked(builder.apps);
        CustomTraceSettingsDialogDelegate$onCreate$1$2$1 customTraceSettingsDialogDelegate$onCreate$1$2$13 = new CustomTraceSettingsDialogDelegate$onCreate$1$2$1(2);
        customTraceSettingsDialogDelegate$onCreate$1$2$13.this$0 = this;
        VarHandle.storeStoreFence();
        r4.setOnCheckedChangeListener(customTraceSettingsDialogDelegate$onCreate$1$2$13);
        r4.setContentDescription(string6);
        ((TextView) systemUIDialog.requireViewById(R.id.long_traces_switch_label)).setText(string4);
        ((TextView) systemUIDialog.requireViewById(R.id.debuggable_apps_switch_label)).setText(string6);
        ((TextView) systemUIDialog.requireViewById(R.id.winscope_switch_label)).setText(string5);
        ((TextView) systemUIDialog.requireViewById(R.id.attach_to_bugreport_switch_label)).setText(string3);
    }

    public final void setupSingleChoiceText(TextView textView, int i, int i2, int i3, int i4, Consumer consumer) {
        String[] stringArray = textView.getResources().getStringArray(i);
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            arrayList.add(Integer.valueOf(Integer.parseInt(str)));
        }
        String[] stringArray2 = textView.getResources().getStringArray(i2);
        int iIndexOf = arrayList.indexOf(Integer.valueOf(i3));
        textView.setText(textView.getResources().getString(i4) + "\n" + stringArray2[iIndexOf]);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$this_setupSingleChoiceText = textView;
        anonymousClass1.$alertTitleRes = i4;
        anonymousClass1.$names = stringArray2;
        anonymousClass1.$startingIndex = iIndexOf;
        anonymousClass1.$onChosen = consumer;
        anonymousClass1.$values = arrayList;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(anonymousClass1);
    }
}
