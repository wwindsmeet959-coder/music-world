.class public final synthetic Lcom/ar/music/app/data/Settings$$serializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/Settings;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld3/w;"
    }
.end annotation

.annotation runtime Lq2/c;
.end annotation


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/ar/music/app/data/Settings$$serializer;

.field private static final descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/ar/music/app/data/Settings$$serializer;

    invoke-direct {v0}, Lcom/ar/music/app/data/Settings$$serializer;-><init>()V

    sput-object v0, Lcom/ar/music/app/data/Settings$$serializer;->INSTANCE:Lcom/ar/music/app/data/Settings$$serializer;

    const/16 v1, 0x8

    sput v1, Lcom/ar/music/app/data/Settings$$serializer;->$stable:I

    new-instance v1, Ld3/O;

    const-string v2, "com.ar.music.app.data.Settings"

    const/16 v3, 0x17

    invoke-direct {v1, v2, v0, v3}, Ld3/O;-><init>(Ljava/lang/String;Ld3/w;I)V

    const-string v0, "theme"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "quality"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "glassIntensity"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "frostIntensity"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "refractionIntensity"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "reflectionIntensity"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "thicknessIntensity"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "animationSpeed"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "physicsSensitivity"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "reducedMotion"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "artworkTransition"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "lyricStyle"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "visualizer"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "crossfade"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "gapless"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "playbackSpeed"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "equalizerEnabled"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "equalizer"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "volume"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "muted"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "launchAnimation"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "launchSound"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "launchDuration"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    sput-object v1, Lcom/ar/music/app/data/Settings$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final childSerializers()[Lkotlinx/serialization/KSerializer;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation

    invoke-static {}, Lcom/ar/music/app/data/Settings;->access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;

    move-result-object v0

    const/16 v1, 0x11

    aget-object v0, v0, v1

    const/16 v2, 0x17

    new-array v2, v2, [Lkotlinx/serialization/KSerializer;

    sget-object v3, Ld3/a0;->a:Ld3/a0;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    const/4 v4, 0x1

    aput-object v3, v2, v4

    sget-object v4, Ld3/v;->a:Ld3/v;

    const/4 v5, 0x2

    aput-object v4, v2, v5

    const/4 v5, 0x3

    aput-object v4, v2, v5

    const/4 v5, 0x4

    aput-object v4, v2, v5

    const/4 v5, 0x5

    aput-object v4, v2, v5

    const/4 v5, 0x6

    aput-object v4, v2, v5

    const/4 v5, 0x7

    aput-object v4, v2, v5

    const/16 v5, 0x8

    aput-object v4, v2, v5

    sget-object v5, Ld3/f;->a:Ld3/f;

    const/16 v6, 0x9

    aput-object v5, v2, v6

    const/16 v6, 0xa

    aput-object v3, v2, v6

    const/16 v6, 0xb

    aput-object v3, v2, v6

    const/16 v3, 0xc

    aput-object v5, v2, v3

    sget-object v3, Ld3/B;->a:Ld3/B;

    const/16 v6, 0xd

    aput-object v3, v2, v6

    const/16 v3, 0xe

    aput-object v5, v2, v3

    const/16 v3, 0xf

    aput-object v4, v2, v3

    const/16 v3, 0x10

    aput-object v5, v2, v3

    aput-object v0, v2, v1

    const/16 v0, 0x12

    aput-object v4, v2, v0

    const/16 v0, 0x13

    aput-object v5, v2, v0

    const/16 v0, 0x14

    aput-object v5, v2, v0

    const/16 v0, 0x15

    aput-object v5, v2, v0

    const/16 v0, 0x16

    aput-object v4, v2, v0

    return-object v2
.end method

.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Lcom/ar/music/app/data/Settings;
    .locals 33

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    sget-object v1, Lcom/ar/music/app/data/Settings$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    invoke-interface {v0, v1}, Lkotlinx/serialization/encoding/Decoder;->a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/a;

    move-result-object v0

    invoke-static {}, Lcom/ar/music/app/data/Settings;->access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;

    move-result-object v2

    const/4 v3, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v9, v5

    move-object v10, v9

    move-object/from16 v19, v10

    move-object/from16 v20, v19

    move v11, v6

    move v12, v11

    move v13, v12

    move v14, v13

    move v15, v14

    move/from16 v16, v15

    move/from16 v17, v16

    move/from16 v24, v17

    move/from16 v27, v24

    move/from16 v31, v27

    const/4 v8, 0x0

    const/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    move v6, v3

    :goto_0
    if-eqz v6, :cond_0

    invoke-interface {v0, v1}, Lc3/a;->m(Lkotlinx/serialization/descriptors/SerialDescriptor;)I

    move-result v7

    packed-switch v7, :pswitch_data_0

    new-instance v0, LZ2/d;

    invoke-direct {v0, v7}, LZ2/d;-><init>(I)V

    throw v0

    :pswitch_0
    const/16 v7, 0x16

    invoke-interface {v0, v1, v7}, Lc3/a;->C(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F

    move-result v31

    const/high16 v7, 0x400000

    :goto_1
    or-int/2addr v8, v7

    goto :goto_0

    :pswitch_1
    const/16 v7, 0x15

    invoke-interface {v0, v1, v7}, Lc3/a;->e(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z

    move-result v30

    const/high16 v7, 0x200000

    goto :goto_1

    :pswitch_2
    const/16 v7, 0x14

    invoke-interface {v0, v1, v7}, Lc3/a;->e(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z

    move-result v29

    const/high16 v7, 0x100000

    goto :goto_1

    :pswitch_3
    const/16 v7, 0x13

    invoke-interface {v0, v1, v7}, Lc3/a;->e(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z

    move-result v28

    const/high16 v7, 0x80000

    goto :goto_1

    :pswitch_4
    const/16 v7, 0x12

    invoke-interface {v0, v1, v7}, Lc3/a;->C(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F

    move-result v27

    const/high16 v7, 0x40000

    goto :goto_1

    :pswitch_5
    const/16 v7, 0x11

    aget-object v4, v2, v7

    invoke-interface {v0, v1, v7, v4, v5}, Lc3/a;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Ljava/util/List;

    const/high16 v4, 0x20000

    :goto_2
    or-int/2addr v8, v4

    goto :goto_0

    :pswitch_6
    const/16 v4, 0x10

    invoke-interface {v0, v1, v4}, Lc3/a;->e(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z

    move-result v25

    const/high16 v4, 0x10000

    goto :goto_2

    :pswitch_7
    const/16 v4, 0xf

    invoke-interface {v0, v1, v4}, Lc3/a;->C(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F

    move-result v24

    const v4, 0x8000

    goto :goto_2

    :pswitch_8
    const/16 v4, 0xe

    invoke-interface {v0, v1, v4}, Lc3/a;->e(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z

    move-result v23

    or-int/lit16 v8, v8, 0x4000

    goto :goto_0

    :pswitch_9
    const/16 v4, 0xd

    invoke-interface {v0, v1, v4}, Lc3/a;->v(Lkotlinx/serialization/descriptors/SerialDescriptor;I)I

    move-result v22

    or-int/lit16 v8, v8, 0x2000

    goto :goto_0

    :pswitch_a
    const/16 v4, 0xc

    invoke-interface {v0, v1, v4}, Lc3/a;->e(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z

    move-result v21

    or-int/lit16 v8, v8, 0x1000

    goto :goto_0

    :pswitch_b
    const/16 v4, 0xb

    invoke-interface {v0, v1, v4}, Lc3/a;->h(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;

    move-result-object v20

    or-int/lit16 v8, v8, 0x800

    goto/16 :goto_0

    :pswitch_c
    const/16 v4, 0xa

    invoke-interface {v0, v1, v4}, Lc3/a;->h(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;

    move-result-object v19

    or-int/lit16 v8, v8, 0x400

    goto/16 :goto_0

    :pswitch_d
    const/16 v4, 0x9

    invoke-interface {v0, v1, v4}, Lc3/a;->e(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z

    move-result v18

    or-int/lit16 v8, v8, 0x200

    goto/16 :goto_0

    :pswitch_e
    const/16 v4, 0x8

    invoke-interface {v0, v1, v4}, Lc3/a;->C(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F

    move-result v17

    or-int/lit16 v8, v8, 0x100

    goto/16 :goto_0

    :pswitch_f
    const/4 v4, 0x7

    invoke-interface {v0, v1, v4}, Lc3/a;->C(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F

    move-result v16

    or-int/lit16 v8, v8, 0x80

    goto/16 :goto_0

    :pswitch_10
    const/4 v4, 0x6

    invoke-interface {v0, v1, v4}, Lc3/a;->C(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F

    move-result v15

    or-int/lit8 v8, v8, 0x40

    goto/16 :goto_0

    :pswitch_11
    const/4 v4, 0x5

    invoke-interface {v0, v1, v4}, Lc3/a;->C(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F

    move-result v14

    or-int/lit8 v8, v8, 0x20

    goto/16 :goto_0

    :pswitch_12
    const/4 v4, 0x4

    invoke-interface {v0, v1, v4}, Lc3/a;->C(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F

    move-result v13

    or-int/lit8 v8, v8, 0x10

    goto/16 :goto_0

    :pswitch_13
    const/4 v4, 0x3

    invoke-interface {v0, v1, v4}, Lc3/a;->C(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F

    move-result v12

    or-int/lit8 v8, v8, 0x8

    goto/16 :goto_0

    :pswitch_14
    const/4 v4, 0x2

    invoke-interface {v0, v1, v4}, Lc3/a;->C(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F

    move-result v11

    or-int/lit8 v8, v8, 0x4

    goto/16 :goto_0

    :pswitch_15
    invoke-interface {v0, v1, v3}, Lc3/a;->h(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;

    move-result-object v10

    or-int/lit8 v8, v8, 0x2

    goto/16 :goto_0

    :pswitch_16
    const/4 v4, 0x0

    invoke-interface {v0, v1, v4}, Lc3/a;->h(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;

    move-result-object v9

    or-int/lit8 v8, v8, 0x1

    goto/16 :goto_0

    :pswitch_17
    const/4 v4, 0x0

    move v6, v4

    goto/16 :goto_0

    :cond_0
    invoke-interface {v0, v1}, Lc3/a;->b(Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    new-instance v0, Lcom/ar/music/app/data/Settings;

    move-object v7, v0

    const/16 v32, 0x0

    move-object/from16 v26, v5

    invoke-direct/range {v7 .. v32}, Lcom/ar/music/app/data/Settings;-><init>(ILjava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFLd3/W;)V

    return-object v0

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public bridge synthetic deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/ar/music/app/data/Settings$$serializer;->deserialize(Lkotlinx/serialization/encoding/Decoder;)Lcom/ar/music/app/data/Settings;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/Settings$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Lcom/ar/music/app/data/Settings;)V
    .locals 1

    const-string v0, "encoder"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    sget-object v0, Lcom/ar/music/app/data/Settings$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/Encoder;->a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/b;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/ar/music/app/data/Settings;->write$Self$app_release(Lcom/ar/music/app/data/Settings;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    invoke-interface {p1, v0}, Lc3/b;->b(Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    return-void
.end method

.method public bridge synthetic serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/ar/music/app/data/Settings;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/Settings$$serializer;->serialize(Lkotlinx/serialization/encoding/Encoder;Lcom/ar/music/app/data/Settings;)V

    return-void
.end method

.method public typeParametersSerializers()[Lkotlinx/serialization/KSerializer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation

    sget-object v0, Ld3/M;->b:[Lkotlinx/serialization/KSerializer;

    return-object v0
.end method
