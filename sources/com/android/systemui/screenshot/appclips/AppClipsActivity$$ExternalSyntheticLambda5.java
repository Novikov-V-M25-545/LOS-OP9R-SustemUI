package com.android.systemui.screenshot.appclips;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.ListPopupWindow;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.lifecycle.Observer;
import com.android.settingslib.Utils;
import com.android.systemui.screenshot.appclips.InternalBacklinksData;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsActivity$$ExternalSyntheticLambda5 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppClipsActivity f$0;

    public /* synthetic */ AppClipsActivity$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.$r8$classId;
        final AppClipsActivity appClipsActivity = this.f$0;
        switch (i) {
            case 0:
                Uri uri = (Uri) obj;
                if (appClipsActivity.mResultReceiver != null) {
                    appClipsActivity.grantUriPermission(appClipsActivity.mCallingPackageName, uri, 1);
                    Bundle bundle = new Bundle();
                    bundle.putInt("android.intent.extra.CAPTURE_CONTENT_FOR_NOTE_STATUS_CODE", 0);
                    bundle.putParcelable(AppClipsTrampolineActivity.EXTRA_SCREENSHOT_URI, uri);
                    InternalBacklinksData internalBacklinksData = (InternalBacklinksData) appClipsActivity.mViewModel.mSelectedBacklinksLiveData.getValue();
                    if (appClipsActivity.mBacklinksIncludeDataCheckBox.getVisibility() == 0 && appClipsActivity.mBacklinksIncludeDataCheckBox.isChecked() && (internalBacklinksData instanceof InternalBacklinksData.BacklinksData)) {
                        bundle.putParcelable(AppClipsTrampolineActivity.EXTRA_CLIP_DATA, ((InternalBacklinksData.BacklinksData) internalBacklinksData).clipData);
                        boolean z = Build.IS_DEBUGGABLE;
                        String simpleName = Reflection.getOrCreateKotlinClass(appClipsActivity.getClass()).getSimpleName();
                        if (simpleName == null) {
                            simpleName = "";
                        }
                        if (z) {
                            Log.println(3, simpleName, "setResultThenFinish: sending notes app ClipData");
                        }
                    }
                    try {
                        appClipsActivity.mResultReceiver.send(-1, bundle);
                        appClipsActivity.mUiEventLogger.log(AppClipsEvent.SCREENSHOT_FOR_NOTE_ACCEPTED, appClipsActivity.mCallingPackageUid, appClipsActivity.mCallingPackageName);
                    } catch (Exception e) {
                        Log.e("AppClipsActivity", "Error while sending data to trampoline activity", e);
                    }
                    appClipsActivity.mResultReceiver = null;
                    appClipsActivity.finish();
                    break;
                }
                break;
            case 1:
                PackageManager.ApplicationInfoFlags applicationInfoFlags = AppClipsActivity.APPLICATION_INFO_FLAGS;
                appClipsActivity.getClass();
                appClipsActivity.mRoot.setBackgroundColor(Utils.getColorAttr(R.attr.colorBackgroundFloating, appClipsActivity).getDefaultColor());
                appClipsActivity.mPreview.setImageDrawable(new BitmapDrawable(appClipsActivity.getResources(), (Bitmap) obj));
                appClipsActivity.mPreview.setAlpha(1.0f);
                appClipsActivity.setContentView(appClipsActivity.mLayout);
                appClipsActivity.mRoot.requestApplyInsets();
                break;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                PackageManager.ApplicationInfoFlags applicationInfoFlags2 = AppClipsActivity.APPLICATION_INFO_FLAGS;
                appClipsActivity.setError(iIntValue);
                appClipsActivity.finish();
                break;
            case 3:
                final List list = (List) obj;
                appClipsActivity.mBacklinksIncludeDataCheckBox.setVisibility(0);
                appClipsActivity.mBacklinksDataTextView.setVisibility(appClipsActivity.mBacklinksIncludeDataCheckBox.isChecked() ? 0 : 8);
                if (list.size() > 1) {
                    HashMap map = new HashMap();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        BacklinkDisplayInfo backlinkDisplayInfo = ((InternalBacklinksData) it.next()).backlinkDisplayInfo;
                        if (map.containsKey(backlinkDisplayInfo.displayLabel)) {
                            int iIntValue2 = ((Integer) map.get(backlinkDisplayInfo.displayLabel)).intValue();
                            if (iIntValue2 == 0) {
                                map.put(backlinkDisplayInfo.displayLabel, 2);
                            } else {
                                map.put(backlinkDisplayInfo.displayLabel, Integer.valueOf(iIntValue2 + 1));
                            }
                        } else {
                            map.put(backlinkDisplayInfo.displayLabel, 0);
                        }
                    }
                    for (InternalBacklinksData internalBacklinksData2 : list.reversed()) {
                        String str = internalBacklinksData2.backlinkDisplayInfo.displayLabel;
                        Integer num = (Integer) map.get(str);
                        int iIntValue3 = num.intValue();
                        if (iIntValue3 > 0) {
                            internalBacklinksData2.backlinkDisplayInfo.displayLabel = appClipsActivity.getString(com.android.wm.shell.R.string.backlinks_duplicate_label_format, new Object[]{str, num});
                            map.put(str, Integer.valueOf(iIntValue3 - 1));
                        }
                    }
                    TextView textView = appClipsActivity.mBacklinksDataTextView;
                    ListPopupWindow listPopupWindow = new ListPopupWindow(appClipsActivity);
                    listPopupWindow.setAnchorView(textView);
                    listPopupWindow.setOverlapAnchor(true);
                    listPopupWindow.setBackgroundDrawable(AppCompatResources.getDrawable(com.android.wm.shell.R.drawable.backlinks_rounded_rectangle, appClipsActivity));
                    AppClipsActivity$$ExternalSyntheticLambda9 appClipsActivity$$ExternalSyntheticLambda9 = new AppClipsActivity$$ExternalSyntheticLambda9();
                    appClipsActivity$$ExternalSyntheticLambda9.f$0 = appClipsActivity;
                    appClipsActivity$$ExternalSyntheticLambda9.f$1 = list;
                    appClipsActivity$$ExternalSyntheticLambda9.f$2 = listPopupWindow;
                    VarHandle.storeStoreFence();
                    listPopupWindow.setOnItemClickListener(appClipsActivity$$ExternalSyntheticLambda9);
                    ArrayAdapter arrayAdapter = new ArrayAdapter(appClipsActivity) { // from class: com.android.systemui.screenshot.appclips.AppClipsActivity.2
                        public final /* synthetic */ List val$backlinksData;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass2(final Context appClipsActivity2, final List list2) {
                            super(appClipsActivity2, com.android.wm.shell.R.layout.app_clips_backlinks_drop_down_entry);
                            list = list2;
                        }

                        @Override // android.widget.ArrayAdapter, android.widget.Adapter
                        public final View getView(int i2, View view, ViewGroup viewGroup) {
                            TextView textView2 = (TextView) super.getView(i2, view, viewGroup);
                            InternalBacklinksData internalBacklinksData3 = (InternalBacklinksData) list.get(i2);
                            textView2.setText(internalBacklinksData3.backlinkDisplayInfo.displayLabel);
                            Drawable drawable = internalBacklinksData3.backlinkDisplayInfo.appIcon;
                            AppClipsActivity appClipsActivity2 = AppClipsActivity.this;
                            PackageManager.ApplicationInfoFlags applicationInfoFlags3 = AppClipsActivity.APPLICATION_INFO_FLAGS;
                            int dimensionPixelSize = appClipsActivity2.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.appclips_backlinks_icon_size);
                            Rect rect = new Rect();
                            rect.set(0, 0, dimensionPixelSize, dimensionPixelSize);
                            drawable.setBounds(rect);
                            textView2.setCompoundDrawablesRelative(drawable, null, null, null);
                            return textView2;
                        }
                    };
                    arrayAdapter.addAll(list2);
                    listPopupWindow.setAdapter(arrayAdapter);
                    TextView textView2 = appClipsActivity2.mBacklinksDataTextView;
                    AppClipsActivity$$ExternalSyntheticLambda1 appClipsActivity$$ExternalSyntheticLambda1 = new AppClipsActivity$$ExternalSyntheticLambda1(1);
                    appClipsActivity$$ExternalSyntheticLambda1.f$0 = listPopupWindow;
                    VarHandle.storeStoreFence();
                    textView2.setOnClickListener(appClipsActivity$$ExternalSyntheticLambda1);
                }
                break;
            default:
                InternalBacklinksData internalBacklinksData3 = (InternalBacklinksData) obj;
                appClipsActivity2.mBacklinksDataTextView.setText(internalBacklinksData3.backlinkDisplayInfo.displayLabel);
                Drawable drawable = internalBacklinksData3.backlinkDisplayInfo.appIcon;
                int dimensionPixelSize = appClipsActivity2.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.appclips_backlinks_icon_size);
                Rect rect = new Rect();
                rect.set(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawable.setBounds(rect);
                Drawable drawable2 = appClipsActivity2.mBacklinksDataTextView.getCompoundDrawablesRelative()[2];
                if (((List) appClipsActivity2.mViewModel.mBacklinksLiveData.getValue()).size() > 1 && drawable2 == null) {
                    drawable2 = AppCompatResources.getDrawable(com.android.wm.shell.R.drawable.arrow_pointing_down, appClipsActivity2);
                    drawable2.setBounds(rect);
                    drawable2.setTint(Utils.getColorAttr(R.attr.textColorSecondary, appClipsActivity2).getDefaultColor());
                }
                appClipsActivity2.mBacklinksDataTextView.setCompoundDrawablesRelative(drawable, null, drawable2, null);
                appClipsActivity2.mBacklinksIncludeDataCheckBox.setOnCheckedChangeListener(null);
                if (internalBacklinksData3 instanceof InternalBacklinksData.CrossProfileError) {
                    appClipsActivity2.mBacklinksIncludeDataCheckBox.setEnabled(false);
                    appClipsActivity2.mBacklinksIncludeDataCheckBox.setChecked(false);
                    appClipsActivity2.mBacklinksIncludeDataCheckBox.setAlpha(0.5f);
                    appClipsActivity2.mBacklinksCrossProfileError.setVisibility(0);
                } else {
                    appClipsActivity2.mBacklinksIncludeDataCheckBox.setEnabled(true);
                    appClipsActivity2.mBacklinksIncludeDataCheckBox.setChecked(true);
                    appClipsActivity2.mBacklinksIncludeDataCheckBox.setAlpha(1.0f);
                    appClipsActivity2.mBacklinksCrossProfileError.setVisibility(8);
                }
                CheckBox checkBox = appClipsActivity2.mBacklinksIncludeDataCheckBox;
                AppClipsActivity$$ExternalSyntheticLambda3 appClipsActivity$$ExternalSyntheticLambda3 = new AppClipsActivity$$ExternalSyntheticLambda3();
                appClipsActivity$$ExternalSyntheticLambda3.f$0 = appClipsActivity2;
                VarHandle.storeStoreFence();
                checkBox.setOnCheckedChangeListener(appClipsActivity$$ExternalSyntheticLambda3);
                break;
        }
    }
}
