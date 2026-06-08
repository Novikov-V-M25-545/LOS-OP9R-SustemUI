package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.Context;
import android.content.pm.LauncherActivityInfo;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutIcon;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import com.android.wm.shell.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AppsShortcutCategoryRepository$categories$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Context $context;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ AppsShortcutCategoryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppsShortcutCategoryRepository$categories$1(Context context, AppsShortcutCategoryRepository appsShortcutCategoryRepository, Continuation continuation) {
        super(3, continuation);
        this.$context = context;
        this.this$0 = appsShortcutCategoryRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AppsShortcutCategoryRepository$categories$1 appsShortcutCategoryRepository$categories$1 = new AppsShortcutCategoryRepository$categories$1(this.$context, this.this$0, (Continuation) obj3);
        appsShortcutCategoryRepository$categories$1.L$0 = (ShortcutHelperState) obj;
        appsShortcutCategoryRepository$categories$1.L$1 = (List) obj2;
        return appsShortcutCategoryRepository$categories$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ShortcutHelperState shortcutHelperState = (ShortcutHelperState) this.L$0;
        List<LauncherActivityInfo> list = (List) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if ((shortcutHelperState instanceof ShortcutHelperState.Inactive) || list.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        String string = this.$context.getString(R.string.keyboard_shortcut_group_applications);
        this.this$0.getClass();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (LauncherActivityInfo launcherActivityInfo : list) {
            arrayList.add(new Shortcut(launcherActivityInfo.getLabel().toString(), (List) EmptyList.INSTANCE, new ShortcutIcon(launcherActivityInfo.getApplicationInfo().packageName, launcherActivityInfo.getApplicationInfo().iconRes), false, launcherActivityInfo.getComponentName().getPackageName(), launcherActivityInfo.getComponentName().getClassName(), 24));
        }
        return Collections.singletonList(new ShortcutCategory(ShortcutCategoryType.AppCategories.INSTANCE, Arrays.asList(new ShortcutSubCategory(string, arrayList))));
    }
}
