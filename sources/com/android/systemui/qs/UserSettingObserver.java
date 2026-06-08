package com.android.systemui.qs;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import com.android.systemui.util.settings.UserSettingsProxy;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class UserSettingObserver extends ContentObserver {
    public final int mDefaultValue;
    public boolean mListening;
    public int mObservedValue;
    public final String mSettingName;
    public final UserSettingsProxy mSettingsProxy;
    public int mUserId;

    public UserSettingObserver(UserSettingsProxy userSettingsProxy, Handler handler, String str, int i, int i2) {
        super(handler);
        this.mSettingsProxy = userSettingsProxy;
        this.mSettingName = str;
        this.mDefaultValue = i2;
        this.mObservedValue = i2;
        this.mUserId = i;
    }

    public final int getValue() {
        if (this.mListening) {
            return this.mObservedValue;
        }
        return this.mSettingsProxy.getIntForUser(this.mDefaultValue, this.mSettingName, this.mUserId);
    }

    public abstract void handleValueChanged(int i);

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        int intForUser = this.mSettingsProxy.getIntForUser(this.mDefaultValue, this.mSettingName, this.mUserId);
        this.mObservedValue = intForUser;
        handleValueChanged(intForUser);
    }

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
    public final void setListening(boolean z) {
        if (z == this.mListening) {
            return;
        }
        this.mListening = z;
        if (!z) {
            this.mSettingsProxy.unregisterContentObserverAsync(this);
            this.mObservedValue = this.mDefaultValue;
            return;
        }
        this.mObservedValue = this.mSettingsProxy.getIntForUser(this.mDefaultValue, this.mSettingName, this.mUserId);
        UserSettingsProxy userSettingsProxy = this.mSettingsProxy;
        Uri uriFor = userSettingsProxy.getUriFor(this.mSettingName);
        int i = this.mUserId;
        UserSettingObserver$$ExternalSyntheticLambda0 userSettingObserver$$ExternalSyntheticLambda0 = new UserSettingObserver$$ExternalSyntheticLambda0();
        userSettingObserver$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        userSettingsProxy.registerContentObserverForUserAsync(uriFor, this, i, userSettingObserver$$ExternalSyntheticLambda0);
    }

    public final void setUserId(int i) {
        this.mUserId = i;
        if (this.mListening) {
            setListening(false);
            setListening(true);
        }
    }
}
