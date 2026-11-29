package com.windukk.mod.hooks;
import Z.*;
import ni.shikatu.kotlinx.serialization.KSerializer;
import ni.shikatu.kotlinx.serialization.UnknownFieldException;
import ni.shikatu.kotlinx.serialization.builtins.BuiltinSerializersKt;
import ni.shikatu.kotlinx.serialization.descriptors.SerialDescriptor;
import ni.shikatu.kotlinx.serialization.encoding.CompositeDecoder;
import ni.shikatu.kotlinx.serialization.encoding.CompositeEncoder;
import ni.shikatu.kotlinx.serialization.encoding.Decoder;
import ni.shikatu.kotlinx.serialization.encoding.Encoder;
import ni.shikatu.kotlinx.serialization.internal.BooleanSerializer;
import ni.shikatu.kotlinx.serialization.internal.GeneratedSerializer;
import ni.shikatu.kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import ni.shikatu.kotlinx.serialization.internal.StringSerializer;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final  class BrowserHooks implements GeneratedSerializer {
    public static final BrowserHooks a;
    public static final PluginGeneratedSerialDescriptor b;

    static {
        BrowserHooks y1Var = new BrowserHooks();
        a = y1Var;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.windukk.mod.hooks.badge.BadgePayload", y1Var, 7);
        pluginGeneratedSerialDescriptor.addElement("uid", false);
        pluginGeneratedSerialDescriptor.addElement("isDeveloper", true);
        pluginGeneratedSerialDescriptor.addElement("status", true);
        pluginGeneratedSerialDescriptor.addElement("badgeUrl", true);
        pluginGeneratedSerialDescriptor.addElement("tinted", true);
        pluginGeneratedSerialDescriptor.addElement("text", true);
        pluginGeneratedSerialDescriptor.addElement("bannerUrl", true);
        b = pluginGeneratedSerialDescriptor;
    }

    public final KSerializer[] childSerializers() {
        KSerializer kSerializer = StringSerializer.INSTANCE;
        KSerializer kSerializer2 = BooleanSerializer.INSTANCE;
        return new KSerializer[]{kSerializer, kSerializer2, BuiltinSerializersKt.getNullable(kSerializer), BuiltinSerializersKt.getNullable(kSerializer), BuiltinSerializersKt.getNullable(kSerializer2), BuiltinSerializersKt.getNullable(kSerializer), BuiltinSerializersKt.getNullable(kSerializer)};
    }

    public final Object deserialize(Decoder decoder) {
        String str;
        int i;
        String str2;
        String str3;
        Boolean bool;
        String str4;
        String str5;
        boolean z;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = b;
        CompositeDecoder beginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 0);
            boolean decodeBooleanElement = beginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 1);
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            String str6 = (String) beginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, stringSerializer, (Object) null);
            String str7 = (String) beginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, stringSerializer, (Object) null);
            Boolean bool2 = (Boolean) beginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, BooleanSerializer.INSTANCE, (Object) null);
            String str8 = (String) beginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, stringSerializer, (Object) null);
            str = decodeStringElement;
            str2 = (String) beginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, stringSerializer, (Object) null);
            str3 = str8;
            str4 = str7;
            bool = bool2;
            str5 = str6;
            z = decodeBooleanElement;
            i = 127;
        } else {
            boolean z2 = true;
            boolean z3 = false;
            str = null;
            String str9 = null;
            String str10 = null;
            Boolean bool3 = null;
            String str11 = null;
            i = 0;
            String str12 = null;
            while (z2) {
                int decodeElementIndex = beginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z2 = false;
                    case 0:
                        i |= 1;
                        str = beginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 0);
                    case 1:
                        z3 = beginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 1);
                        i |= 2;
                    case 2:
                        str9 = (String) beginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, StringSerializer.INSTANCE, str9);
                        i |= 4;
                    case 3:
                        str10 = (String) beginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, StringSerializer.INSTANCE, str10);
                        i |= 8;
                    case 4:
                        bool3 = (Boolean) beginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, BooleanSerializer.INSTANCE, bool3);
                        i |= 16;
                    case 5:
                        str11 = (String) beginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, StringSerializer.INSTANCE, str11);
                        i |= 32;
                    case 6:
                        str12 = (String) beginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, StringSerializer.INSTANCE, str12);
                        i |= 64;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            str2 = str12;
            str3 = str11;
            bool = bool3;
            str4 = str10;
            str5 = str9;
            z = z3;
        }
        beginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new z1(i, str, z, str5, str4, bool, str3, str2);
    }

    public final SerialDescriptor getDescriptor() {
        return b;
    }

    public final void serialize(Encoder encoder, Object obj) {
        z1 z1Var = (z1) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = b;
        CompositeEncoder beginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        beginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 0, z1Var.a);
        if (beginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || z1Var.b) {
            beginStructure.encodeBooleanElement(pluginGeneratedSerialDescriptor, 1, z1Var.b);
        }
        if (beginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || z1Var.c != null) {
            beginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, StringSerializer.INSTANCE, z1Var.c);
        }
        if (beginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || z1Var.d != null) {
            beginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, StringSerializer.INSTANCE, z1Var.d);
        }
        if (beginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || z1Var.e != null) {
            beginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, BooleanSerializer.INSTANCE, z1Var.e);
        }
        if (beginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || z1Var.f != null) {
            beginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, StringSerializer.INSTANCE, z1Var.f);
        }
        if (beginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || z1Var.g != null) {
            beginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, StringSerializer.INSTANCE, z1Var.g);
        }
        beginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
