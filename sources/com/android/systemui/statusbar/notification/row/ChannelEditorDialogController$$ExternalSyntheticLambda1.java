package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ChannelEditorDialogController$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ChannelEditorDialogController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                NotificationChannelGroup notificationChannelGroup = (NotificationChannelGroup) obj;
                CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(notificationChannelGroup.getChannels());
                ChannelEditorDialogController$getDisplayableChannels$lambda$4$$inlined$compareBy$1 channelEditorDialogController$getDisplayableChannels$lambda$4$$inlined$compareBy$1 = new ChannelEditorDialogController$getDisplayableChannels$lambda$4$$inlined$compareBy$1();
                channelEditorDialogController$getDisplayableChannels$lambda$4$$inlined$compareBy$1.$group$inlined = notificationChannelGroup;
                VarHandle.storeStoreFence();
                return SequencesKt.filterNot(SequencesKt.sortedWith(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence, channelEditorDialogController$getDisplayableChannels$lambda$4$$inlined$compareBy$1), new ChannelEditorDialogController$$ExternalSyntheticLambda1(1));
            default:
                return Boolean.valueOf(((NotificationChannel) obj).isImportanceLockedByCriticalDeviceFunction());
        }
    }
}
