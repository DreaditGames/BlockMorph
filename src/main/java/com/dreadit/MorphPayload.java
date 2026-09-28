package com.dreadit;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record MorphPayload(String variantName, int batchCount) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<MorphPayload> ID = new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("blockmorph", "morph"));

    public static final StreamCodec<FriendlyByteBuf, MorphPayload> CODEC = StreamCodec.of(
            (buf, payload) -> {
                buf.writeUtf(payload.variantName());
                buf.writeInt(payload.batchCount());
            },
            buf -> new MorphPayload(buf.readUtf(), buf.readInt())
    );

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}