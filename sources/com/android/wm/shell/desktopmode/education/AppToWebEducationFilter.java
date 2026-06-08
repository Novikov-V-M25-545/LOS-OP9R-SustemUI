package com.android.wm.shell.desktopmode.education;

import android.content.Context;
import android.os.SystemProperties;
import android.provider.Settings;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository;
import com.android.wm.shell.desktopmode.education.data.WindowingEducationProto;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppToWebEducationFilter {
    public static final boolean REMOVE_APP_TO_WEB_EDUCATION_LIMIT = SystemProperties.getBoolean("persist.wm.debug.remove_app_to_web_education_limit_for_testing", false);
    public AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepository;
    public AppToWebRepository appToWebRepository;
    public Context context;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.education.AppToWebEducationFilter$shouldShowAppToWebEducation$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AppToWebEducationFilter.this.shouldShowAppToWebEducation(null, this);
        }
    }

    public static boolean isEducationViewLimitReached(WindowingEducationProto windowingEducationProto) {
        return !REMOVE_APP_TO_WEB_EDUCATION_LIMIT && windowingEducationProto.getAppToWebEducation().getEducationShownCount() >= 2;
    }

    public final boolean isOtherEducationShowing() {
        return Settings.Secure.getInt(this.context.getContentResolver(), "launcher_taskbar_education_showing", 0) == 1 || Settings.Secure.getInt(this.context.getContentResolver(), "compat_ui_education_showing", 0) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0163  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object shouldShowAppToWebEducation(com.android.wm.shell.desktopmode.CaptionState r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppToWebEducationFilter.shouldShowAppToWebEducation(com.android.wm.shell.desktopmode.CaptionState, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
