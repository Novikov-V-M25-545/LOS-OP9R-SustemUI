package com.android.systemui.statusbar.phone.ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.view.ViewGroup;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.Dumpable;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.StatusIconDisplayable;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import com.android.systemui.statusbar.phone.ui.StatusBarIconList;
import com.android.systemui.statusbar.pipeline.StatusBarPipelineFlags;
import com.android.systemui.statusbar.pipeline.icons.shared.BindableIconsRegistryImpl;
import com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon;
import com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.tuner.TunerService;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarIconControllerImpl implements TunerService.Tunable, ConfigurationController.ConfigurationListener, Dumpable, StatusBarIconController, DemoMode {
    protected static final String EXTERNAL_SLOT_SUFFIX = "__external";
    public final AnonymousClass1 mCommandQueueCallbacks;
    public final Context mContext;
    public final ArrayList mIconGroups = new ArrayList();
    public final ArraySet mIconHideList = new ArraySet();
    public final StatusBarIconList mStatusBarIconList;
    public final StatusBarPipelineFlags mStatusBarPipelineFlags;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements CommandQueue.Callbacks {
        public /* synthetic */ StatusBarIconControllerImpl this$0;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void removeIcon(String str) {
            StatusBarIconControllerImpl statusBarIconControllerImpl = this.this$0;
            if (!str.endsWith(StatusBarIconControllerImpl.EXTERNAL_SLOT_SUFFIX)) {
                str = str.concat(StatusBarIconControllerImpl.EXTERNAL_SLOT_SUFFIX);
            }
            statusBarIconControllerImpl.removeAllIconsForSlot(str, false);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void setIcon(String str, StatusBarIcon statusBarIcon) {
            StatusBarIconControllerImpl statusBarIconControllerImpl = this.this$0;
            if (statusBarIcon == null) {
                if (!str.endsWith(StatusBarIconControllerImpl.EXTERNAL_SLOT_SUFFIX)) {
                    str = str.concat(StatusBarIconControllerImpl.EXTERNAL_SLOT_SUFFIX);
                }
                statusBarIconControllerImpl.removeAllIconsForSlot(str, false);
            } else {
                if (!str.endsWith(StatusBarIconControllerImpl.EXTERNAL_SLOT_SUFFIX)) {
                    str = str.concat(StatusBarIconControllerImpl.EXTERNAL_SLOT_SUFFIX);
                }
                StatusBarIconHolder statusBarIconHolder = new StatusBarIconHolder();
                statusBarIconHolder.icon = statusBarIcon;
                statusBarIconControllerImpl.setIcon(str, statusBarIconHolder);
            }
        }
    }

    public StatusBarIconControllerImpl(Context context, CommandQueue commandQueue, DemoModeController demoModeController, ConfigurationController configurationController, TunerService tunerService, DumpManager dumpManager, StatusBarIconList statusBarIconList, StatusBarPipelineFlags statusBarPipelineFlags, BindableIconsRegistryImpl bindableIconsRegistryImpl) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCommandQueueCallbacks = anonymousClass1;
        this.mStatusBarIconList = statusBarIconList;
        this.mContext = context;
        this.mStatusBarPipelineFlags = statusBarPipelineFlags;
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            configurationController.addCallback(this);
        }
        commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass1);
        tunerService.addTunable(this, "icon_blacklist");
        demoModeController.addCallback((DemoMode) this);
        dumpManager.registerDumpable("StatusBarIconControllerImpl", this);
        for (BindableIcon bindableIcon : bindableIconsRegistryImpl.bindableIcons) {
            if (bindableIcon.getShouldBindIcon()) {
                if (this.mStatusBarIconList.getIconHolder(0, bindableIcon.getSlot()) == null) {
                    ModernStatusBarViewCreator initializer = bindableIcon.getInitializer();
                    String slot = bindableIcon.getSlot();
                    StatusBarIconHolder.BindableIconHolder bindableIconHolder = new StatusBarIconHolder.BindableIconHolder();
                    bindableIconHolder.initializer = initializer;
                    bindableIconHolder.slot = slot;
                    bindableIconHolder.isVisible = true;
                    VarHandle.storeStoreFence();
                    setIcon(bindableIcon.getSlot(), bindableIconHolder);
                } else {
                    Log.e("StatusBarIconController", "addBindableIcon called, but icon has already been added. Ignoring");
                }
            }
        }
    }

    public final void addIconGroup(IconManager iconManager) {
        ArrayList arrayList = this.mIconGroups;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((IconManager) obj).mGroup == iconManager.mGroup) {
                Log.e("StatusBarIconController", "Adding new IconManager for the same ViewGroup. This could cause unexpected results.");
            }
        }
        iconManager.mController = this;
        iconManager.mIconSize = iconManager.mContext.getResources().getDimensionPixelSize(R.dimen.text_size_small_material);
        this.mIconGroups.add(iconManager);
        StatusBarIconList statusBarIconList = this.mStatusBarIconList;
        List list = statusBarIconList.mViewOnlySlots;
        for (int i2 = 0; i2 < list.size(); i2++) {
            StatusBarIconList.Slot slot = (StatusBarIconList.Slot) list.get(i2);
            List<StatusBarIconHolder> holderListInViewOrder = slot.getHolderListInViewOrder();
            String str = slot.mName;
            boolean zContains = this.mIconHideList.contains(str);
            for (StatusBarIconHolder statusBarIconHolder : holderListInViewOrder) {
                iconManager.onIconAdded(statusBarIconList.getViewIndex(statusBarIconHolder.tag, str), str, zContains, statusBarIconHolder);
            }
        }
    }

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("status");
        return arrayList;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(Bundle bundle, String str) {
        ArrayList arrayList = this.mIconGroups;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            IconManager iconManager = (IconManager) obj;
            if (iconManager.mDemoable) {
                iconManager.dispatchDemoCommand(bundle, str);
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("StatusBarIconController state:");
        ArrayList arrayList = this.mIconGroups;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            IconManager iconManager = (IconManager) obj;
            if (iconManager.mShouldLog) {
                ViewGroup viewGroup = iconManager.mGroup;
                int childCount = viewGroup.getChildCount();
                printWriter.println("  icon views: " + childCount);
                for (int i2 = 0; i2 < childCount; i2++) {
                    printWriter.println("    [" + i2 + "] icon=" + ((StatusIconDisplayable) viewGroup.getChildAt(i2)));
                }
            }
        }
        StatusBarIconList statusBarIconList = this.mStatusBarIconList;
        statusBarIconList.getClass();
        printWriter.println("StatusBarIconList state:");
        int size2 = statusBarIconList.mSlots.size();
        printWriter.println("  icon slots: " + size2);
        for (int i3 = 0; i3 < size2; i3++) {
            printWriter.printf("    %2d:%s\n", Integer.valueOf(i3), ((StatusBarIconList.Slot) statusBarIconList.mSlots.get(i3)).toString());
        }
    }

    public final void handleSet(String str, StatusBarIconHolder statusBarIconHolder) {
        int viewIndex = this.mStatusBarIconList.getViewIndex(statusBarIconHolder.tag, str);
        ArrayList arrayList = this.mIconGroups;
        StatusBarIconControllerImpl$$ExternalSyntheticLambda0 statusBarIconControllerImpl$$ExternalSyntheticLambda0 = new StatusBarIconControllerImpl$$ExternalSyntheticLambda0();
        statusBarIconControllerImpl$$ExternalSyntheticLambda0.f$0 = viewIndex;
        statusBarIconControllerImpl$$ExternalSyntheticLambda0.f$1 = statusBarIconHolder;
        VarHandle.storeStoreFence();
        arrayList.forEach(statusBarIconControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        ArrayList arrayList = this.mIconGroups;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            IconManager iconManager = (IconManager) obj;
            if (iconManager.mDemoable) {
                iconManager.onDemoModeFinished();
            }
        }
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        ArrayList arrayList = this.mIconGroups;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            IconManager iconManager = (IconManager) obj;
            if (iconManager.mDemoable) {
                iconManager.onDemoModeStarted();
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        StatusBarConnectedDisplays.assertInLegacyMode();
        StatusBarConnectedDisplays.assertInLegacyMode();
        for (int size = this.mIconGroups.size() - 1; size >= 0; size--) {
            IconManager iconManager = (IconManager) this.mIconGroups.get(size);
            removeIconGroup(iconManager);
            addIconGroup(iconManager);
        }
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        int i;
        if ("icon_blacklist".equals(str)) {
            this.mIconHideList.clear();
            this.mIconHideList.addAll(StatusBarIconController.getIconHideList(this.mContext, str2));
            List list = this.mStatusBarIconList.mViewOnlySlots;
            ArrayMap arrayMap = new ArrayMap();
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                StatusBarIconList.Slot slot = (StatusBarIconList.Slot) list.get(size);
                slot.getClass();
                ArrayList arrayList = new ArrayList();
                StatusBarIconHolder statusBarIconHolder = slot.mHolder;
                if (statusBarIconHolder != null) {
                    arrayList.add(statusBarIconHolder);
                }
                ArrayList arrayList2 = slot.mSubSlots;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                arrayMap.put(slot, arrayList);
                removeAllIconsForSlot(slot.mName, false);
            }
            for (i = 0; i < list.size(); i++) {
                StatusBarIconList.Slot slot2 = (StatusBarIconList.Slot) list.get(i);
                List list2 = (List) arrayMap.get(slot2);
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        setIcon(slot2.mName, (StatusBarIconHolder) it.next());
                    }
                }
            }
        }
    }

    public final void removeAllIconsForSlot(String str, boolean z) {
        ArrayList arrayList;
        if (!z) {
            StatusBarPipelineFlags statusBarPipelineFlags = this.mStatusBarPipelineFlags;
            if (Intrinsics.areEqual(str, statusBarPipelineFlags.wifiSlot) || Intrinsics.areEqual(str, statusBarPipelineFlags.mobileSlot)) {
                Log.i("StatusBarIconController", "Ignoring removal of (" + str + "). It should be controlled elsewhere");
                return;
            }
        }
        StatusBarIconList statusBarIconList = this.mStatusBarIconList;
        StatusBarIconList.Slot slot = (StatusBarIconList.Slot) statusBarIconList.mSlots.get(statusBarIconList.findOrInsertSlot(str));
        if (slot.mHolder == null && ((arrayList = slot.mSubSlots) == null || arrayList.size() <= 0)) {
            return;
        }
        for (StatusBarIconHolder statusBarIconHolder : slot.getHolderListInViewOrder()) {
            int viewIndex = statusBarIconList.getViewIndex(statusBarIconHolder.tag, str);
            int i = statusBarIconHolder.tag;
            if (i == 0) {
                slot.mHolder = null;
            } else {
                int indexForTag = slot.getIndexForTag(i);
                if (indexForTag != -1) {
                    slot.mSubSlots.remove(indexForTag);
                }
            }
            ArrayList arrayList2 = this.mIconGroups;
            StatusBarIconControllerImpl$$ExternalSyntheticLambda2 statusBarIconControllerImpl$$ExternalSyntheticLambda2 = new StatusBarIconControllerImpl$$ExternalSyntheticLambda2();
            statusBarIconControllerImpl$$ExternalSyntheticLambda2.f$0 = viewIndex;
            VarHandle.storeStoreFence();
            arrayList2.forEach(statusBarIconControllerImpl$$ExternalSyntheticLambda2);
        }
    }

    public final void removeIconGroup(IconManager iconManager) {
        iconManager.destroy();
        this.mIconGroups.remove(iconManager);
    }

    public final void setIcon(String str, StatusBarIconHolder statusBarIconHolder) {
        int i = statusBarIconHolder.tag;
        StatusBarIconList statusBarIconList = this.mStatusBarIconList;
        boolean z = statusBarIconList.getIconHolder(i, str) == null;
        StatusBarIconList.Slot slot = (StatusBarIconList.Slot) statusBarIconList.mSlots.get(statusBarIconList.findOrInsertSlot(str));
        slot.getClass();
        int i2 = statusBarIconHolder.tag;
        if (i2 == 0) {
            slot.mHolder = statusBarIconHolder;
        } else if (slot.mSubSlots == null) {
            ArrayList arrayList = new ArrayList();
            slot.mSubSlots = arrayList;
            arrayList.add(statusBarIconHolder);
        } else if (slot.getIndexForTag(i2) == -1) {
            slot.mSubSlots.add(statusBarIconHolder);
        }
        if (!z) {
            handleSet(str, statusBarIconHolder);
            return;
        }
        int viewIndex = statusBarIconList.getViewIndex(statusBarIconHolder.tag, str);
        boolean zContains = this.mIconHideList.contains(str);
        ArrayList arrayList2 = this.mIconGroups;
        StatusBarIconControllerImpl$$ExternalSyntheticLambda1 statusBarIconControllerImpl$$ExternalSyntheticLambda1 = new StatusBarIconControllerImpl$$ExternalSyntheticLambda1();
        statusBarIconControllerImpl$$ExternalSyntheticLambda1.f$0 = viewIndex;
        statusBarIconControllerImpl$$ExternalSyntheticLambda1.f$1 = str;
        statusBarIconControllerImpl$$ExternalSyntheticLambda1.f$2 = zContains;
        statusBarIconControllerImpl$$ExternalSyntheticLambda1.f$3 = statusBarIconHolder;
        VarHandle.storeStoreFence();
        arrayList2.forEach(statusBarIconControllerImpl$$ExternalSyntheticLambda1);
    }

    public final void setIconVisibility(String str, boolean z) {
        StatusBarIconHolder iconHolder = this.mStatusBarIconList.getIconHolder(0, str);
        if (iconHolder == null || iconHolder.isVisible() == z) {
            return;
        }
        iconHolder.setVisible(z);
        handleSet(str, iconHolder);
    }

    public final void setNewMobileIconSubIds(List list) {
        String string = this.mContext.getString(R.string.sync_binding_label);
        StatusBarIconList statusBarIconList = this.mStatusBarIconList;
        StatusBarIconList.Slot slot = (StatusBarIconList.Slot) statusBarIconList.mSlots.get(statusBarIconList.findOrInsertSlot(string));
        removeAllIconsForSlot(string, true);
        Collections.reverse(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (slot.getHolderForTag(num.intValue()) == null) {
                int iIntValue = num.intValue();
                StatusBarIconHolder statusBarIconHolder = new StatusBarIconHolder();
                statusBarIconHolder.type = 3;
                statusBarIconHolder.tag = iIntValue;
                setIcon(string, statusBarIconHolder);
            }
        }
    }

    public final void setResourceIconInternal(String str, Icon icon, Drawable drawable, CharSequence charSequence, StatusBarIcon.Type type, StatusBarIcon.Shape shape) {
        boolean z = icon.getType() == 2;
        String str2 = "Expected Icon of TYPE_RESOURCE, but got " + icon.getType();
        if (!z) {
            throw new IllegalArgumentException(str2);
        }
        String resPackage = icon.getResPackage();
        if (TextUtils.isEmpty(resPackage)) {
            resPackage = this.mContext.getPackageName();
        }
        String str3 = resPackage;
        StatusBarIconHolder iconHolder = this.mStatusBarIconList.getIconHolder(0, str);
        if (iconHolder == null) {
            StatusBarIcon statusBarIcon = new StatusBarIcon(UserHandle.SYSTEM, str3, icon, 0, 0, charSequence, type, shape);
            statusBarIcon.preloadedIcon = drawable;
            StatusBarIconHolder statusBarIconHolder = new StatusBarIconHolder();
            statusBarIconHolder.icon = statusBarIcon;
            setIcon(str, statusBarIconHolder);
            return;
        }
        StatusBarIcon statusBarIcon2 = iconHolder.icon;
        statusBarIcon2.pkg = str3;
        statusBarIcon2.icon = icon;
        statusBarIcon2.contentDescription = charSequence;
        statusBarIcon2.type = type;
        statusBarIcon2.shape = shape;
        statusBarIcon2.preloadedIcon = drawable;
        handleSet(str, iconHolder);
    }

    public final void setIcon(CharSequence charSequence, String str, int i) {
        setResourceIconInternal(str, Icon.createWithResource(this.mContext, i), null, charSequence, StatusBarIcon.Type.SystemIcon, StatusBarIcon.Shape.WRAP_CONTENT);
    }
}
