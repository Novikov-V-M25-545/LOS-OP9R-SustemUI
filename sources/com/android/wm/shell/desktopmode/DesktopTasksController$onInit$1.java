package com.android.wm.shell.desktopmode;

import android.R;
import android.os.SystemProperties;
import android.util.IndentingPrintWriter;
import android.window.DesktopExperienceFlags;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.data.Desk;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.BiConsumer;
import kotlin.Triple;
import kotlin.collections.AbstractList;
import kotlin.collections.AbstractList.IteratorImpl;
import kotlin.collections.CollectionsKt;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$onInit$1 implements BiConsumer {
    public /* synthetic */ DesktopTasksController $tmp0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i;
        int i2;
        PrintWriter printWriter = (PrintWriter) obj;
        String str = (String) obj2;
        DesktopTasksController desktopTasksController = this.$tmp0;
        String strM = TextUndoManager$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + "DesktopTasksController");
        DesktopConfigImpl desktopConfigImpl = (DesktopConfigImpl) desktopTasksController.desktopConfig;
        desktopConfigImpl.getClass();
        new IndentingPrintWriter(printWriter, "  ", strM).increaseIndent();
        printWriter.println("DesktopConfig");
        printWriter.println("maxTaskLimit=" + desktopConfigImpl.maxTaskLimit);
        printWriter.print("maxTaskLimit config override=" + desktopConfigImpl.context.getResources().getInteger(R.integer.config_mobile_mtu));
        SystemProperties.Handle handleFind = SystemProperties.find("persist.wm.debug.desktop_max_task_limit");
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("maxTaskLimit sysprop=", handleFind != null ? Integer.valueOf(handleFind.getInt(-1)) : "null", printWriter);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "showAppHandle config override=", desktopConfigImpl.desktopState.overridesShowAppHandle());
        DesktopUserRepositories desktopUserRepositories = desktopTasksController.userRepositories;
        desktopUserRepositories.getClass();
        String strConcat = strM.concat("    ");
        printWriter.println(strM.concat("DesktopUserRepositories:"));
        printWriter.println(strConcat + "currentUserId=" + desktopUserRepositories.userId);
        DesktopUserRepositories$desktopRepoByUserId$1 desktopUserRepositories$desktopRepoByUserId$1 = desktopUserRepositories.desktopRepoByUserId;
        int size = desktopUserRepositories$desktopRepoByUserId$1.size();
        int i3 = 0;
        while (i3 < size) {
            desktopUserRepositories$desktopRepoByUserId$1.keyAt(i3);
            DesktopRepository desktopRepository = (DesktopRepository) desktopUserRepositories$desktopRepoByUserId$1.valueAt(i3);
            desktopRepository.getClass();
            String strConcat2 = strConcat.concat("  ");
            printWriter.println(strConcat.concat("DesktopRepository"));
            printWriter.println(strConcat2 + "userId=" + desktopRepository.userId);
            String strConcat3 = strConcat2.concat("  ");
            DesktopRepository.MultiDesktopData multiDesktopData = desktopRepository.desktopData;
            Sequence sequenceDesksSequence = multiDesktopData.desksSequence();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj3 : sequenceDesksSequence) {
                Integer numValueOf = Integer.valueOf(((Desk) obj3).displayId);
                Object obj4 = linkedHashMap.get(numValueOf);
                if (obj4 == null) {
                    ArrayList arrayList = new ArrayList();
                    linkedHashMap.put(numValueOf, arrayList);
                    obj4 = arrayList;
                }
                ((List) obj4).add(obj3);
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                List list = (List) entry.getValue();
                DesktopUserRepositories$desktopRepoByUserId$1 desktopUserRepositories$desktopRepoByUserId$12 = desktopUserRepositories$desktopRepoByUserId$1;
                Integer numValueOf2 = Integer.valueOf(iIntValue);
                Desk activeDesk = multiDesktopData.getActiveDesk(iIntValue);
                arrayList2.add(new Triple(numValueOf2, activeDesk != null ? Integer.valueOf(activeDesk.deskId) : null, list));
                desktopUserRepositories$desktopRepoByUserId$1 = desktopUserRepositories$desktopRepoByUserId$12;
            }
            DesktopUserRepositories$desktopRepoByUserId$1 desktopUserRepositories$desktopRepoByUserId$13 = desktopUserRepositories$desktopRepoByUserId$1;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj5 = arrayList2.get(i4);
                i4++;
                Triple triple = (Triple) obj5;
                int iIntValue2 = ((Number) triple.component1()).intValue();
                Integer num = (Integer) triple.component2();
                List<Desk> list2 = (List) triple.component3();
                StringBuilder sb = new StringBuilder();
                sb.append(strConcat2);
                int i5 = size2;
                sb.append("Display #");
                sb.append(iIntValue2);
                sb.append(":");
                printWriter.println(sb.toString());
                int size3 = list2.size();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strConcat3);
                int i6 = size;
                sb2.append("numOfDesks=");
                sb2.append(size3);
                printWriter.println(sb2.toString());
                printWriter.println(strConcat3 + "activeDesk=" + num);
                printWriter.println(strConcat3.concat("desks:"));
                String strConcat4 = strConcat3.concat("  ");
                for (Desk desk : list2) {
                    printWriter.println(strConcat4 + "Desk #" + desk.deskId + ":");
                    printWriter.print(strConcat4.concat("  activeTasks="));
                    printWriter.println(CollectionsKt.joinToString$default(desk.activeTasks, ", ", "[", "]", null, 56));
                    printWriter.print(strConcat4.concat("  visibleTasks="));
                    printWriter.println(CollectionsKt.joinToString$default(desk.visibleTasks, ", ", "[", "]", null, 56));
                    printWriter.print(strConcat4.concat("  freeformTasksInZOrder="));
                    printWriter.println(CollectionsKt.joinToString$default(desk.freeformTasksInZOrder, ", ", "[", "]", null, 56));
                    printWriter.print(strConcat4.concat("  minimizedTasks="));
                    printWriter.println(CollectionsKt.joinToString$default(desk.minimizedTasks, ", ", "[", "]", null, 56));
                    printWriter.print(strConcat4.concat("  fullImmersiveTaskId="));
                    printWriter.println(desk.fullImmersiveTaskId);
                    printWriter.print(strConcat4.concat("  topTransparentFullscreenTaskData="));
                    printWriter.println(desk.topTransparentFullscreenTaskData);
                    strConcat = strConcat;
                }
                size2 = i5;
                size = i6;
            }
            printWriter.println(strConcat2 + "activeTasksListeners=" + desktopRepository.activeTasksListeners.size());
            printWriter.println(strConcat2 + "visibleTasksListeners=" + desktopRepository.visibleTasksListeners.size());
            i3++;
            size = size;
            desktopUserRepositories$desktopRepoByUserId$1 = desktopUserRepositories$desktopRepoByUserId$13;
            strConcat = strConcat;
        }
        String strM2 = TextUndoManager$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + "DesktopExperienceFlags");
        printWriter.println(str + "  Status: " + (DesktopExperienceFlags.getToggleOverride() ? "enabled" : "disabled"));
        Iterator it = ((AbstractList) DesktopTasksController.EntriesMappings.entries$0).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int length = ((DesktopExperienceFlags) it.next()).getFlagName().length();
        loop5: while (true) {
            i = length;
            while (it.hasNext()) {
                length = ((DesktopExperienceFlags) it.next()).getFlagName().length();
                if (i < length) {
                    break;
                }
            }
        }
        AbstractList abstractList = (AbstractList) DesktopTasksController.EntriesMappings.entries$0;
        abstractList.getClass();
        AbstractList.IteratorImpl iteratorImpl = abstractList.new IteratorImpl();
        while (iteratorImpl.hasNext()) {
            DesktopExperienceFlags desktopExperienceFlags = (DesktopExperienceFlags) iteratorImpl.next();
            DesktopTasksController.dumpFlags$dumpFlag(printWriter, strM2, desktopExperienceFlags.getFlagName(), i + 1, desktopExperienceFlags.isTrue(), desktopExperienceFlags.getFlagValue(), desktopExperienceFlags.isOverridable());
        }
        List<DesktopExperienceFlags.DesktopExperienceFlag> registeredFlags = DesktopExperienceFlags.getRegisteredFlags();
        registeredFlags.getClass();
        Iterator it2 = registeredFlags.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int length2 = ((DesktopExperienceFlags.DesktopExperienceFlag) it2.next()).getFlagName().length();
        loop8: while (true) {
            i2 = length2;
            while (it2.hasNext()) {
                length2 = ((DesktopExperienceFlags.DesktopExperienceFlag) it2.next()).getFlagName().length();
                if (i2 < length2) {
                    break;
                }
            }
        }
        printWriter.println(str + "DesktopExperienceFlags.DesktopExperienceFlag");
        for (DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag : registeredFlags) {
            desktopExperienceFlag.getClass();
            DesktopTasksController.dumpFlags$dumpFlag(printWriter, strM2, desktopExperienceFlag.getFlagName(), i2 + 1, desktopExperienceFlag.isTrue(), desktopExperienceFlag.getFlagValue(), desktopExperienceFlag.isOverridable());
        }
    }
}
