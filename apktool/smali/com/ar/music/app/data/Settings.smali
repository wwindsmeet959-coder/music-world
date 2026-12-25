.class public final Lcom/ar/music/app/data/Settings;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/Settings$$serializer;,
        Lcom/ar/music/app/data/Settings$Companion;
    }
.end annotation


# static fields
.field private static final $childSerializers:[Lkotlinx/serialization/KSerializer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation
.end field

.field public static final $stable:I

.field public static final Companion:Lcom/ar/music/app/data/Settings$Companion;

.field public static final EQ_BANDS:I = 0x5

.field private static final EQ_BASS:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private static final EQ_BRIGHT:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private static final EQ_FLAT:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private static final EQ_WARM:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private static final SPEEDS:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final animationSpeed:F

.field private final artworkTransition:Ljava/lang/String;

.field private final crossfade:I

.field private final equalizer:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private final equalizerEnabled:Z

.field private final frostIntensity:F

.field private final gapless:Z

.field private final glassIntensity:F

.field private final launchAnimation:Z

.field private final launchDuration:F

.field private final launchSound:Z

.field private final lyricStyle:Ljava/lang/String;

.field private final muted:Z

.field private final physicsSensitivity:F

.field private final playbackSpeed:F

.field private final quality:Ljava/lang/String;

.field private final reducedMotion:Z

.field private final reflectionIntensity:F

.field private final refractionIntensity:F

.field private final theme:Ljava/lang/String;

.field private final thicknessIntensity:F

.field private final visualizer:Z

.field private final volume:F


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lcom/ar/music/app/data/Settings$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/Settings$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/Settings;->Companion:Lcom/ar/music/app/data/Settings$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/data/Settings;->$stable:I

    new-instance v2, Ld3/c;

    sget-object v3, Ld3/v;->a:Ld3/v;

    invoke-direct {v2, v3}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    const/16 v3, 0x17

    new-array v3, v3, [Lkotlinx/serialization/KSerializer;

    const/4 v4, 0x0

    aput-object v1, v3, v4

    const/4 v4, 0x1

    aput-object v1, v3, v4

    const/4 v4, 0x2

    aput-object v1, v3, v4

    const/4 v4, 0x3

    aput-object v1, v3, v4

    const/4 v4, 0x4

    aput-object v1, v3, v4

    const/4 v4, 0x5

    aput-object v1, v3, v4

    const/4 v4, 0x6

    aput-object v1, v3, v4

    const/4 v4, 0x7

    aput-object v1, v3, v4

    aput-object v1, v3, v0

    const/16 v0, 0x9

    aput-object v1, v3, v0

    const/16 v0, 0xa

    aput-object v1, v3, v0

    const/16 v0, 0xb

    aput-object v1, v3, v0

    const/16 v0, 0xc

    aput-object v1, v3, v0

    const/16 v0, 0xd

    aput-object v1, v3, v0

    const/16 v0, 0xe

    aput-object v1, v3, v0

    const/16 v0, 0xf

    aput-object v1, v3, v0

    const/16 v0, 0x10

    aput-object v1, v3, v0

    const/16 v0, 0x11

    aput-object v2, v3, v0

    const/16 v0, 0x12

    aput-object v1, v3, v0

    const/16 v0, 0x13

    aput-object v1, v3, v0

    const/16 v0, 0x14

    aput-object v1, v3, v0

    const/16 v0, 0x15

    aput-object v1, v3, v0

    const/16 v0, 0x16

    aput-object v1, v3, v0

    sput-object v3, Lcom/ar/music/app/data/Settings;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    const/high16 v0, 0x3f400000    # 0.75f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    const/high16 v2, 0x3fa00000    # 1.25f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    const/high16 v3, 0x3fc00000    # 1.5f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    const/high16 v4, 0x40000000    # 2.0f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    filled-new-array {v0, v1, v2, v3, v4}, [Ljava/lang/Float;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/Settings;->SPEEDS:Ljava/util/List;

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    filled-new-array {v0, v0, v0, v0, v0}, [Ljava/lang/Float;

    move-result-object v1

    invoke-static {v1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sput-object v1, Lcom/ar/music/app/data/Settings;->EQ_FLAT:Ljava/util/List;

    const v1, 0x3eb33333    # 0.35f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    const v2, 0x3e19999a    # 0.15f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    const v3, 0x3dcccccd    # 0.1f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    const/high16 v4, 0x3e800000    # 0.25f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    filled-new-array {v1, v2, v0, v3, v4}, [Ljava/lang/Float;

    move-result-object v1

    invoke-static {v1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sput-object v1, Lcom/ar/music/app/data/Settings;->EQ_WARM:Ljava/util/List;

    const v1, 0x3d4ccccd    # 0.05f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    const v2, 0x3e4ccccd    # 0.2f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    const v5, 0x3ecccccd    # 0.4f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    filled-new-array {v4, v1, v0, v2, v5}, [Ljava/lang/Float;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/Settings;->EQ_BRIGHT:Ljava/util/List;

    const v0, -0x42b33333    # -0.05f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    filled-new-array {v5, v2, v0, v3, v2}, [Ljava/lang/Float;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/Settings;->EQ_BASS:Ljava/util/List;

    return-void
.end method

.method public constructor <init>()V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    const v24, 0x7fffff

    const/16 v25, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    invoke-direct/range {v0 .. v25}, Lcom/ar/music/app/data/Settings;-><init>(Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILE2/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFLd3/W;)V
    .locals 9

    move-object v0, p0

    move v1, p1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v2, v1, 0x1

    if-nez v2, :cond_0

    .line 3
    const-string v2, "light"

    .line 4
    :goto_0
    iput-object v2, v0, Lcom/ar/music/app/data/Settings;->theme:Ljava/lang/String;

    goto :goto_1

    :cond_0
    move-object v2, p2

    goto :goto_0

    :goto_1
    and-int/lit8 v2, v1, 0x2

    if-nez v2, :cond_1

    .line 5
    const-string v2, "auto"

    .line 6
    :goto_2
    iput-object v2, v0, Lcom/ar/music/app/data/Settings;->quality:Ljava/lang/String;

    goto :goto_3

    :cond_1
    move-object v2, p3

    goto :goto_2

    :goto_3
    and-int/lit8 v2, v1, 0x4

    const v3, 0x3f1eb852    # 0.62f

    if-nez v2, :cond_2

    iput v3, v0, Lcom/ar/music/app/data/Settings;->glassIntensity:F

    goto :goto_4

    :cond_2
    move v2, p4

    iput v2, v0, Lcom/ar/music/app/data/Settings;->glassIntensity:F

    :goto_4
    and-int/lit8 v2, v1, 0x8

    if-nez v2, :cond_3

    const v2, 0x3ec28f5c    # 0.38f

    :goto_5
    iput v2, v0, Lcom/ar/music/app/data/Settings;->frostIntensity:F

    goto :goto_6

    :cond_3
    move v2, p5

    goto :goto_5

    :goto_6
    and-int/lit8 v2, v1, 0x10

    if-nez v2, :cond_4

    const v2, 0x3f19999a    # 0.6f

    :goto_7
    iput v2, v0, Lcom/ar/music/app/data/Settings;->refractionIntensity:F

    goto :goto_8

    :cond_4
    move v2, p6

    goto :goto_7

    :goto_8
    and-int/lit8 v2, v1, 0x20

    if-nez v2, :cond_5

    iput v3, v0, Lcom/ar/music/app/data/Settings;->reflectionIntensity:F

    goto :goto_9

    :cond_5
    move/from16 v2, p7

    iput v2, v0, Lcom/ar/music/app/data/Settings;->reflectionIntensity:F

    :goto_9
    and-int/lit8 v2, v1, 0x40

    if-nez v2, :cond_6

    const v2, 0x3f147ae1    # 0.58f

    :goto_a
    iput v2, v0, Lcom/ar/music/app/data/Settings;->thicknessIntensity:F

    goto :goto_b

    :cond_6
    move/from16 v2, p8

    goto :goto_a

    :goto_b
    and-int/lit16 v2, v1, 0x80

    const/high16 v3, 0x3f800000    # 1.0f

    if-nez v2, :cond_7

    iput v3, v0, Lcom/ar/music/app/data/Settings;->animationSpeed:F

    goto :goto_c

    :cond_7
    move/from16 v2, p9

    iput v2, v0, Lcom/ar/music/app/data/Settings;->animationSpeed:F

    :goto_c
    and-int/lit16 v2, v1, 0x100

    if-nez v2, :cond_8

    const v2, 0x3f333333    # 0.7f

    :goto_d
    iput v2, v0, Lcom/ar/music/app/data/Settings;->physicsSensitivity:F

    goto :goto_e

    :cond_8
    move/from16 v2, p10

    goto :goto_d

    :goto_e
    and-int/lit16 v2, v1, 0x200

    const/4 v4, 0x0

    if-nez v2, :cond_9

    iput-boolean v4, v0, Lcom/ar/music/app/data/Settings;->reducedMotion:Z

    goto :goto_f

    :cond_9
    move/from16 v2, p11

    iput-boolean v2, v0, Lcom/ar/music/app/data/Settings;->reducedMotion:Z

    :goto_f
    and-int/lit16 v2, v1, 0x400

    if-nez v2, :cond_a

    .line 7
    const-string v2, "liquid-morph"

    .line 8
    :goto_10
    iput-object v2, v0, Lcom/ar/music/app/data/Settings;->artworkTransition:Ljava/lang/String;

    goto :goto_11

    :cond_a
    move-object/from16 v2, p12

    goto :goto_10

    :goto_11
    and-int/lit16 v2, v1, 0x800

    if-nez v2, :cond_b

    .line 9
    const-string v2, "karaoke"

    .line 10
    :goto_12
    iput-object v2, v0, Lcom/ar/music/app/data/Settings;->lyricStyle:Ljava/lang/String;

    goto :goto_13

    :cond_b
    move-object/from16 v2, p13

    goto :goto_12

    :goto_13
    and-int/lit16 v2, v1, 0x1000

    const/4 v5, 0x1

    if-nez v2, :cond_c

    iput-boolean v5, v0, Lcom/ar/music/app/data/Settings;->visualizer:Z

    goto :goto_14

    :cond_c
    move/from16 v2, p14

    iput-boolean v2, v0, Lcom/ar/music/app/data/Settings;->visualizer:Z

    :goto_14
    and-int/lit16 v2, v1, 0x2000

    if-nez v2, :cond_d

    iput v4, v0, Lcom/ar/music/app/data/Settings;->crossfade:I

    goto :goto_15

    :cond_d
    move/from16 v2, p15

    iput v2, v0, Lcom/ar/music/app/data/Settings;->crossfade:I

    :goto_15
    and-int/lit16 v2, v1, 0x4000

    if-nez v2, :cond_e

    iput-boolean v5, v0, Lcom/ar/music/app/data/Settings;->gapless:Z

    goto :goto_16

    :cond_e
    move/from16 v2, p16

    iput-boolean v2, v0, Lcom/ar/music/app/data/Settings;->gapless:Z

    :goto_16
    const v2, 0x8000

    and-int/2addr v2, v1

    if-nez v2, :cond_f

    iput v3, v0, Lcom/ar/music/app/data/Settings;->playbackSpeed:F

    goto :goto_17

    :cond_f
    move/from16 v2, p17

    iput v2, v0, Lcom/ar/music/app/data/Settings;->playbackSpeed:F

    :goto_17
    const/high16 v2, 0x10000

    and-int/2addr v2, v1

    if-nez v2, :cond_10

    iput-boolean v4, v0, Lcom/ar/music/app/data/Settings;->equalizerEnabled:Z

    goto :goto_18

    :cond_10
    move/from16 v2, p18

    iput-boolean v2, v0, Lcom/ar/music/app/data/Settings;->equalizerEnabled:Z

    :goto_18
    const/high16 v2, 0x20000

    and-int/2addr v2, v1

    if-nez v2, :cond_11

    const/4 v2, 0x0

    .line 11
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    filled-new-array {v3, v6, v7, v8, v2}, [Ljava/lang/Float;

    move-result-object v2

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    .line 12
    :goto_19
    iput-object v2, v0, Lcom/ar/music/app/data/Settings;->equalizer:Ljava/util/List;

    goto :goto_1a

    :cond_11
    move-object/from16 v2, p19

    goto :goto_19

    :goto_1a
    const/high16 v2, 0x40000

    and-int/2addr v2, v1

    if-nez v2, :cond_12

    const v2, 0x3f47ae14    # 0.78f

    :goto_1b
    iput v2, v0, Lcom/ar/music/app/data/Settings;->volume:F

    goto :goto_1c

    :cond_12
    move/from16 v2, p20

    goto :goto_1b

    :goto_1c
    const/high16 v2, 0x80000

    and-int/2addr v2, v1

    if-nez v2, :cond_13

    iput-boolean v4, v0, Lcom/ar/music/app/data/Settings;->muted:Z

    goto :goto_1d

    :cond_13
    move/from16 v2, p21

    iput-boolean v2, v0, Lcom/ar/music/app/data/Settings;->muted:Z

    :goto_1d
    const/high16 v2, 0x100000

    and-int/2addr v2, v1

    if-nez v2, :cond_14

    iput-boolean v5, v0, Lcom/ar/music/app/data/Settings;->launchAnimation:Z

    goto :goto_1e

    :cond_14
    move/from16 v2, p22

    iput-boolean v2, v0, Lcom/ar/music/app/data/Settings;->launchAnimation:Z

    :goto_1e
    const/high16 v2, 0x200000

    and-int/2addr v2, v1

    if-nez v2, :cond_15

    iput-boolean v5, v0, Lcom/ar/music/app/data/Settings;->launchSound:Z

    goto :goto_1f

    :cond_15
    move/from16 v2, p23

    iput-boolean v2, v0, Lcom/ar/music/app/data/Settings;->launchSound:Z

    :goto_1f
    const/high16 v2, 0x400000

    and-int/2addr v1, v2

    if-nez v1, :cond_16

    const v1, 0x40333333    # 2.8f

    :goto_20
    iput v1, v0, Lcom/ar/music/app/data/Settings;->launchDuration:F

    goto :goto_21

    :cond_16
    move/from16 v1, p24

    goto :goto_20

    :goto_21
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZF)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "FFFFFFFZ",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "ZIZFZ",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;FZZZF)V"
        }
    .end annotation

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object/from16 v3, p11

    move-object/from16 v4, p12

    move-object/from16 v5, p18

    const-string v6, "theme"

    invoke-static {v6, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v6, "quality"

    invoke-static {v6, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v6, "artworkTransition"

    invoke-static {v6, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v6, "lyricStyle"

    invoke-static {v6, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v6, "equalizer"

    invoke-static {v6, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object v1, v0, Lcom/ar/music/app/data/Settings;->theme:Ljava/lang/String;

    .line 15
    iput-object v2, v0, Lcom/ar/music/app/data/Settings;->quality:Ljava/lang/String;

    move v1, p3

    .line 16
    iput v1, v0, Lcom/ar/music/app/data/Settings;->glassIntensity:F

    move v1, p4

    .line 17
    iput v1, v0, Lcom/ar/music/app/data/Settings;->frostIntensity:F

    move v1, p5

    .line 18
    iput v1, v0, Lcom/ar/music/app/data/Settings;->refractionIntensity:F

    move v1, p6

    .line 19
    iput v1, v0, Lcom/ar/music/app/data/Settings;->reflectionIntensity:F

    move v1, p7

    .line 20
    iput v1, v0, Lcom/ar/music/app/data/Settings;->thicknessIntensity:F

    move v1, p8

    .line 21
    iput v1, v0, Lcom/ar/music/app/data/Settings;->animationSpeed:F

    move/from16 v1, p9

    .line 22
    iput v1, v0, Lcom/ar/music/app/data/Settings;->physicsSensitivity:F

    move/from16 v1, p10

    .line 23
    iput-boolean v1, v0, Lcom/ar/music/app/data/Settings;->reducedMotion:Z

    .line 24
    iput-object v3, v0, Lcom/ar/music/app/data/Settings;->artworkTransition:Ljava/lang/String;

    .line 25
    iput-object v4, v0, Lcom/ar/music/app/data/Settings;->lyricStyle:Ljava/lang/String;

    move/from16 v1, p13

    .line 26
    iput-boolean v1, v0, Lcom/ar/music/app/data/Settings;->visualizer:Z

    move/from16 v1, p14

    .line 27
    iput v1, v0, Lcom/ar/music/app/data/Settings;->crossfade:I

    move/from16 v1, p15

    .line 28
    iput-boolean v1, v0, Lcom/ar/music/app/data/Settings;->gapless:Z

    move/from16 v1, p16

    .line 29
    iput v1, v0, Lcom/ar/music/app/data/Settings;->playbackSpeed:F

    move/from16 v1, p17

    .line 30
    iput-boolean v1, v0, Lcom/ar/music/app/data/Settings;->equalizerEnabled:Z

    .line 31
    iput-object v5, v0, Lcom/ar/music/app/data/Settings;->equalizer:Ljava/util/List;

    move/from16 v1, p19

    .line 32
    iput v1, v0, Lcom/ar/music/app/data/Settings;->volume:F

    move/from16 v1, p20

    .line 33
    iput-boolean v1, v0, Lcom/ar/music/app/data/Settings;->muted:Z

    move/from16 v1, p21

    .line 34
    iput-boolean v1, v0, Lcom/ar/music/app/data/Settings;->launchAnimation:Z

    move/from16 v1, p22

    .line 35
    iput-boolean v1, v0, Lcom/ar/music/app/data/Settings;->launchSound:Z

    move/from16 v1, p23

    .line 36
    iput v1, v0, Lcom/ar/music/app/data/Settings;->launchDuration:F

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILE2/g;)V
    .locals 24

    move/from16 v0, p24

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    .line 37
    const-string v1, "light"

    goto :goto_0

    :cond_0
    move-object/from16 v1, p1

    :goto_0
    and-int/lit8 v2, v0, 0x2

    if-eqz v2, :cond_1

    .line 38
    const-string v2, "auto"

    goto :goto_1

    :cond_1
    move-object/from16 v2, p2

    :goto_1
    and-int/lit8 v3, v0, 0x4

    const v4, 0x3f1eb852    # 0.62f

    if-eqz v3, :cond_2

    move v3, v4

    goto :goto_2

    :cond_2
    move/from16 v3, p3

    :goto_2
    and-int/lit8 v5, v0, 0x8

    if-eqz v5, :cond_3

    const v5, 0x3ec28f5c    # 0.38f

    goto :goto_3

    :cond_3
    move/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v0, 0x10

    if-eqz v6, :cond_4

    const v6, 0x3f19999a    # 0.6f

    goto :goto_4

    :cond_4
    move/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v0, 0x20

    if-eqz v7, :cond_5

    goto :goto_5

    :cond_5
    move/from16 v4, p6

    :goto_5
    and-int/lit8 v7, v0, 0x40

    if-eqz v7, :cond_6

    const v7, 0x3f147ae1    # 0.58f

    goto :goto_6

    :cond_6
    move/from16 v7, p7

    :goto_6
    and-int/lit16 v8, v0, 0x80

    if-eqz v8, :cond_7

    const/high16 v8, 0x3f800000    # 1.0f

    goto :goto_7

    :cond_7
    move/from16 v8, p8

    :goto_7
    and-int/lit16 v10, v0, 0x100

    if-eqz v10, :cond_8

    const v10, 0x3f333333    # 0.7f

    goto :goto_8

    :cond_8
    move/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v0, 0x200

    if-eqz v11, :cond_9

    const/4 v11, 0x0

    goto :goto_9

    :cond_9
    move/from16 v11, p10

    :goto_9
    and-int/lit16 v13, v0, 0x400

    if-eqz v13, :cond_a

    .line 39
    const-string v13, "liquid-morph"

    goto :goto_a

    :cond_a
    move-object/from16 v13, p11

    :goto_a
    and-int/lit16 v14, v0, 0x800

    if-eqz v14, :cond_b

    .line 40
    const-string v14, "karaoke"

    goto :goto_b

    :cond_b
    move-object/from16 v14, p12

    :goto_b
    and-int/lit16 v15, v0, 0x1000

    const/16 v16, 0x1

    if-eqz v15, :cond_c

    move/from16 v15, v16

    goto :goto_c

    :cond_c
    move/from16 v15, p13

    :goto_c
    and-int/lit16 v9, v0, 0x2000

    if-eqz v9, :cond_d

    const/4 v9, 0x0

    goto :goto_d

    :cond_d
    move/from16 v9, p14

    :goto_d
    and-int/lit16 v12, v0, 0x4000

    if-eqz v12, :cond_e

    move/from16 v12, v16

    goto :goto_e

    :cond_e
    move/from16 v12, p15

    :goto_e
    const v17, 0x8000

    and-int v17, v0, v17

    if-eqz v17, :cond_f

    const/high16 v17, 0x3f800000    # 1.0f

    goto :goto_f

    :cond_f
    move/from16 v17, p16

    :goto_f
    const/high16 v18, 0x10000

    and-int v18, v0, v18

    if-eqz v18, :cond_10

    const/16 v18, 0x0

    goto :goto_10

    :cond_10
    move/from16 v18, p17

    :goto_10
    const/high16 v19, 0x20000

    and-int v19, v0, v19

    if-eqz v19, :cond_11

    const/16 v19, 0x0

    move/from16 p25, v12

    .line 41
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    move/from16 v20, v9

    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    move/from16 v21, v15

    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v15

    move-object/from16 v22, v14

    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v14

    move-object/from16 v23, v13

    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    filled-new-array {v12, v9, v15, v14, v13}, [Ljava/lang/Float;

    move-result-object v9

    invoke-static {v9}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    goto :goto_11

    :cond_11
    move/from16 v20, v9

    move/from16 p25, v12

    move-object/from16 v23, v13

    move-object/from16 v22, v14

    move/from16 v21, v15

    move-object/from16 v9, p18

    :goto_11
    const/high16 v12, 0x40000

    and-int/2addr v12, v0

    if-eqz v12, :cond_12

    const v12, 0x3f47ae14    # 0.78f

    goto :goto_12

    :cond_12
    move/from16 v12, p19

    :goto_12
    const/high16 v13, 0x80000

    and-int/2addr v13, v0

    if-eqz v13, :cond_13

    const/4 v13, 0x0

    goto :goto_13

    :cond_13
    move/from16 v13, p20

    :goto_13
    const/high16 v14, 0x100000

    and-int/2addr v14, v0

    if-eqz v14, :cond_14

    move/from16 v14, v16

    goto :goto_14

    :cond_14
    move/from16 v14, p21

    :goto_14
    const/high16 v15, 0x200000

    and-int/2addr v15, v0

    if-eqz v15, :cond_15

    goto :goto_15

    :cond_15
    move/from16 v16, p22

    :goto_15
    const/high16 v15, 0x400000

    and-int/2addr v0, v15

    if-eqz v0, :cond_16

    const v0, 0x40333333    # 2.8f

    goto :goto_16

    :cond_16
    move/from16 v0, p23

    :goto_16
    move-object/from16 p1, p0

    move-object/from16 p2, v1

    move-object/from16 p3, v2

    move/from16 p4, v3

    move/from16 p5, v5

    move/from16 p6, v6

    move/from16 p7, v4

    move/from16 p8, v7

    move/from16 p9, v8

    move/from16 p10, v10

    move/from16 p11, v11

    move-object/from16 p12, v23

    move-object/from16 p13, v22

    move/from16 p14, v21

    move/from16 p15, v20

    move/from16 p16, p25

    move/from16 p17, v17

    move/from16 p18, v18

    move-object/from16 p19, v9

    move/from16 p20, v12

    move/from16 p21, v13

    move/from16 p22, v14

    move/from16 p23, v16

    move/from16 p24, v0

    .line 42
    invoke-direct/range {p1 .. p24}, Lcom/ar/music/app/data/Settings;-><init>(Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZF)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/Settings;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-object v0
.end method

.method public static final synthetic access$getEQ_BASS$cp()Ljava/util/List;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/Settings;->EQ_BASS:Ljava/util/List;

    return-object v0
.end method

.method public static final synthetic access$getEQ_BRIGHT$cp()Ljava/util/List;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/Settings;->EQ_BRIGHT:Ljava/util/List;

    return-object v0
.end method

.method public static final synthetic access$getEQ_FLAT$cp()Ljava/util/List;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/Settings;->EQ_FLAT:Ljava/util/List;

    return-object v0
.end method

.method public static final synthetic access$getEQ_WARM$cp()Ljava/util/List;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/Settings;->EQ_WARM:Ljava/util/List;

    return-object v0
.end method

.method public static final synthetic access$getSPEEDS$cp()Ljava/util/List;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/Settings;->SPEEDS:Ljava/util/List;

    return-object v0
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;
    .locals 17

    move-object/from16 v0, p0

    move/from16 v1, p24

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/ar/music/app/data/Settings;->theme:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/ar/music/app/data/Settings;->quality:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget v4, v0, Lcom/ar/music/app/data/Settings;->glassIntensity:F

    goto :goto_2

    :cond_2
    move/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget v5, v0, Lcom/ar/music/app/data/Settings;->frostIntensity:F

    goto :goto_3

    :cond_3
    move/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget v6, v0, Lcom/ar/music/app/data/Settings;->refractionIntensity:F

    goto :goto_4

    :cond_4
    move/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget v7, v0, Lcom/ar/music/app/data/Settings;->reflectionIntensity:F

    goto :goto_5

    :cond_5
    move/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget v8, v0, Lcom/ar/music/app/data/Settings;->thicknessIntensity:F

    goto :goto_6

    :cond_6
    move/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    iget v9, v0, Lcom/ar/music/app/data/Settings;->animationSpeed:F

    goto :goto_7

    :cond_7
    move/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    iget v10, v0, Lcom/ar/music/app/data/Settings;->physicsSensitivity:F

    goto :goto_8

    :cond_8
    move/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_9

    iget-boolean v11, v0, Lcom/ar/music/app/data/Settings;->reducedMotion:Z

    goto :goto_9

    :cond_9
    move/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v1, 0x400

    if-eqz v12, :cond_a

    iget-object v12, v0, Lcom/ar/music/app/data/Settings;->artworkTransition:Ljava/lang/String;

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v1, 0x800

    if-eqz v13, :cond_b

    iget-object v13, v0, Lcom/ar/music/app/data/Settings;->lyricStyle:Ljava/lang/String;

    goto :goto_b

    :cond_b
    move-object/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v1, 0x1000

    if-eqz v14, :cond_c

    iget-boolean v14, v0, Lcom/ar/music/app/data/Settings;->visualizer:Z

    goto :goto_c

    :cond_c
    move/from16 v14, p13

    :goto_c
    and-int/lit16 v15, v1, 0x2000

    if-eqz v15, :cond_d

    iget v15, v0, Lcom/ar/music/app/data/Settings;->crossfade:I

    goto :goto_d

    :cond_d
    move/from16 v15, p14

    :goto_d
    move/from16 p14, v15

    and-int/lit16 v15, v1, 0x4000

    if-eqz v15, :cond_e

    iget-boolean v15, v0, Lcom/ar/music/app/data/Settings;->gapless:Z

    goto :goto_e

    :cond_e
    move/from16 v15, p15

    :goto_e
    const v16, 0x8000

    and-int v16, v1, v16

    move/from16 p15, v15

    if-eqz v16, :cond_f

    iget v15, v0, Lcom/ar/music/app/data/Settings;->playbackSpeed:F

    goto :goto_f

    :cond_f
    move/from16 v15, p16

    :goto_f
    const/high16 v16, 0x10000

    and-int v16, v1, v16

    move/from16 p16, v15

    if-eqz v16, :cond_10

    iget-boolean v15, v0, Lcom/ar/music/app/data/Settings;->equalizerEnabled:Z

    goto :goto_10

    :cond_10
    move/from16 v15, p17

    :goto_10
    const/high16 v16, 0x20000

    and-int v16, v1, v16

    move/from16 p17, v15

    if-eqz v16, :cond_11

    iget-object v15, v0, Lcom/ar/music/app/data/Settings;->equalizer:Ljava/util/List;

    goto :goto_11

    :cond_11
    move-object/from16 v15, p18

    :goto_11
    const/high16 v16, 0x40000

    and-int v16, v1, v16

    move-object/from16 p18, v15

    if-eqz v16, :cond_12

    iget v15, v0, Lcom/ar/music/app/data/Settings;->volume:F

    goto :goto_12

    :cond_12
    move/from16 v15, p19

    :goto_12
    const/high16 v16, 0x80000

    and-int v16, v1, v16

    move/from16 p19, v15

    if-eqz v16, :cond_13

    iget-boolean v15, v0, Lcom/ar/music/app/data/Settings;->muted:Z

    goto :goto_13

    :cond_13
    move/from16 v15, p20

    :goto_13
    const/high16 v16, 0x100000

    and-int v16, v1, v16

    move/from16 p20, v15

    if-eqz v16, :cond_14

    iget-boolean v15, v0, Lcom/ar/music/app/data/Settings;->launchAnimation:Z

    goto :goto_14

    :cond_14
    move/from16 v15, p21

    :goto_14
    const/high16 v16, 0x200000

    and-int v16, v1, v16

    move/from16 p21, v15

    if-eqz v16, :cond_15

    iget-boolean v15, v0, Lcom/ar/music/app/data/Settings;->launchSound:Z

    goto :goto_15

    :cond_15
    move/from16 v15, p22

    :goto_15
    const/high16 v16, 0x400000

    and-int v1, v1, v16

    if-eqz v1, :cond_16

    iget v1, v0, Lcom/ar/music/app/data/Settings;->launchDuration:F

    goto :goto_16

    :cond_16
    move/from16 v1, p23

    :goto_16
    move-object/from16 p1, v2

    move-object/from16 p2, v3

    move/from16 p3, v4

    move/from16 p4, v5

    move/from16 p5, v6

    move/from16 p6, v7

    move/from16 p7, v8

    move/from16 p8, v9

    move/from16 p9, v10

    move/from16 p10, v11

    move-object/from16 p11, v12

    move-object/from16 p12, v13

    move/from16 p13, v14

    move/from16 p22, v15

    move/from16 p23, v1

    invoke-virtual/range {p0 .. p23}, Lcom/ar/music/app/data/Settings;->copy(Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZF)Lcom/ar/music/app/data/Settings;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic write$Self$app_release(Lcom/ar/music/app/data/Settings;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 8

    sget-object v0, Lcom/ar/music/app/data/Settings;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->theme:Ljava/lang/String;

    const-string v2, "light"

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    :goto_0
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->theme:Ljava/lang/String;

    move-object v2, p1

    check-cast v2, Lf3/r;

    const/4 v3, 0x0

    invoke-virtual {v2, p2, v3, v1}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_1
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->quality:Ljava/lang/String;

    const-string v3, "auto"

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    :goto_1
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->quality:Ljava/lang/String;

    move-object v3, p1

    check-cast v3, Lf3/r;

    invoke-virtual {v3, p2, v2, v1}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_3
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    const v3, 0x3f1eb852    # 0.62f

    if-eqz v1, :cond_4

    goto :goto_2

    :cond_4
    iget v1, p0, Lcom/ar/music/app/data/Settings;->glassIntensity:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_5

    :goto_2
    iget v1, p0, Lcom/ar/music/app/data/Settings;->glassIntensity:F

    move-object v4, p1

    check-cast v4, Lf3/r;

    const/4 v5, 0x2

    invoke-virtual {v4, p2, v5, v1}, Lf3/r;->u(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V

    :cond_5
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_6

    goto :goto_3

    :cond_6
    iget v1, p0, Lcom/ar/music/app/data/Settings;->frostIntensity:F

    const v4, 0x3ec28f5c    # 0.38f

    invoke-static {v1, v4}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_7

    :goto_3
    iget v1, p0, Lcom/ar/music/app/data/Settings;->frostIntensity:F

    move-object v4, p1

    check-cast v4, Lf3/r;

    const/4 v5, 0x3

    invoke-virtual {v4, p2, v5, v1}, Lf3/r;->u(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V

    :cond_7
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_8

    goto :goto_4

    :cond_8
    iget v1, p0, Lcom/ar/music/app/data/Settings;->refractionIntensity:F

    const v4, 0x3f19999a    # 0.6f

    invoke-static {v1, v4}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_9

    :goto_4
    iget v1, p0, Lcom/ar/music/app/data/Settings;->refractionIntensity:F

    move-object v4, p1

    check-cast v4, Lf3/r;

    const/4 v5, 0x4

    invoke-virtual {v4, p2, v5, v1}, Lf3/r;->u(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V

    :cond_9
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_a

    goto :goto_5

    :cond_a
    iget v1, p0, Lcom/ar/music/app/data/Settings;->reflectionIntensity:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_b

    :goto_5
    iget v1, p0, Lcom/ar/music/app/data/Settings;->reflectionIntensity:F

    move-object v3, p1

    check-cast v3, Lf3/r;

    const/4 v4, 0x5

    invoke-virtual {v3, p2, v4, v1}, Lf3/r;->u(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V

    :cond_b
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_c

    goto :goto_6

    :cond_c
    iget v1, p0, Lcom/ar/music/app/data/Settings;->thicknessIntensity:F

    const v3, 0x3f147ae1    # 0.58f

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_d

    :goto_6
    iget v1, p0, Lcom/ar/music/app/data/Settings;->thicknessIntensity:F

    move-object v3, p1

    check-cast v3, Lf3/r;

    const/4 v4, 0x6

    invoke-virtual {v3, p2, v4, v1}, Lf3/r;->u(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V

    :cond_d
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    const/high16 v3, 0x3f800000    # 1.0f

    if-eqz v1, :cond_e

    goto :goto_7

    :cond_e
    iget v1, p0, Lcom/ar/music/app/data/Settings;->animationSpeed:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_f

    :goto_7
    iget v1, p0, Lcom/ar/music/app/data/Settings;->animationSpeed:F

    move-object v4, p1

    check-cast v4, Lf3/r;

    const/4 v5, 0x7

    invoke-virtual {v4, p2, v5, v1}, Lf3/r;->u(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V

    :cond_f
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_10

    goto :goto_8

    :cond_10
    iget v1, p0, Lcom/ar/music/app/data/Settings;->physicsSensitivity:F

    const v4, 0x3f333333    # 0.7f

    invoke-static {v1, v4}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_11

    :goto_8
    iget v1, p0, Lcom/ar/music/app/data/Settings;->physicsSensitivity:F

    move-object v4, p1

    check-cast v4, Lf3/r;

    const/16 v5, 0x8

    invoke-virtual {v4, p2, v5, v1}, Lf3/r;->u(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V

    :cond_11
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_12

    goto :goto_9

    :cond_12
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->reducedMotion:Z

    if-eqz v1, :cond_13

    :goto_9
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->reducedMotion:Z

    move-object v4, p1

    check-cast v4, Lf3/r;

    const/16 v5, 0x9

    invoke-virtual {v4, p2, v5, v1}, Lf3/r;->s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V

    :cond_13
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_14

    goto :goto_a

    :cond_14
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->artworkTransition:Ljava/lang/String;

    const-string v4, "liquid-morph"

    invoke-static {v1, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    :goto_a
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->artworkTransition:Ljava/lang/String;

    move-object v4, p1

    check-cast v4, Lf3/r;

    const/16 v5, 0xa

    invoke-virtual {v4, p2, v5, v1}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_15
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_16

    goto :goto_b

    :cond_16
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->lyricStyle:Ljava/lang/String;

    const-string v4, "karaoke"

    invoke-static {v1, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    :goto_b
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->lyricStyle:Ljava/lang/String;

    move-object v4, p1

    check-cast v4, Lf3/r;

    const/16 v5, 0xb

    invoke-virtual {v4, p2, v5, v1}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_17
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_18

    goto :goto_c

    :cond_18
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->visualizer:Z

    if-eq v1, v2, :cond_19

    :goto_c
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->visualizer:Z

    move-object v4, p1

    check-cast v4, Lf3/r;

    const/16 v5, 0xc

    invoke-virtual {v4, p2, v5, v1}, Lf3/r;->s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V

    :cond_19
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_1a

    goto :goto_d

    :cond_1a
    iget v1, p0, Lcom/ar/music/app/data/Settings;->crossfade:I

    if-eqz v1, :cond_1b

    :goto_d
    iget v1, p0, Lcom/ar/music/app/data/Settings;->crossfade:I

    move-object v4, p1

    check-cast v4, Lf3/r;

    const/16 v5, 0xd

    invoke-virtual {v4, v5, v1, p2}, Lf3/r;->w(IILkotlinx/serialization/descriptors/SerialDescriptor;)V

    :cond_1b
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_1c

    goto :goto_e

    :cond_1c
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->gapless:Z

    if-eq v1, v2, :cond_1d

    :goto_e
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->gapless:Z

    move-object v4, p1

    check-cast v4, Lf3/r;

    const/16 v5, 0xe

    invoke-virtual {v4, p2, v5, v1}, Lf3/r;->s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V

    :cond_1d
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_1e

    goto :goto_f

    :cond_1e
    iget v1, p0, Lcom/ar/music/app/data/Settings;->playbackSpeed:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_1f

    :goto_f
    iget v1, p0, Lcom/ar/music/app/data/Settings;->playbackSpeed:F

    move-object v3, p1

    check-cast v3, Lf3/r;

    const/16 v4, 0xf

    invoke-virtual {v3, p2, v4, v1}, Lf3/r;->u(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V

    :cond_1f
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_20

    goto :goto_10

    :cond_20
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->equalizerEnabled:Z

    if-eqz v1, :cond_21

    :goto_10
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->equalizerEnabled:Z

    move-object v3, p1

    check-cast v3, Lf3/r;

    const/16 v4, 0x10

    invoke-virtual {v3, p2, v4, v1}, Lf3/r;->s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V

    :cond_21
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_22

    goto :goto_11

    :cond_22
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->equalizer:Ljava/util/List;

    const/4 v3, 0x0

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    filled-new-array {v4, v5, v6, v7, v3}, [Ljava/lang/Float;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    :goto_11
    const/16 v1, 0x11

    aget-object v0, v0, v1

    iget-object v3, p0, Lcom/ar/music/app/data/Settings;->equalizer:Ljava/util/List;

    move-object v4, p1

    check-cast v4, Lf3/r;

    invoke-virtual {v4, p2, v1, v0, v3}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_23
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_24

    goto :goto_12

    :cond_24
    iget v0, p0, Lcom/ar/music/app/data/Settings;->volume:F

    const v1, 0x3f47ae14    # 0.78f

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_25

    :goto_12
    iget v0, p0, Lcom/ar/music/app/data/Settings;->volume:F

    move-object v1, p1

    check-cast v1, Lf3/r;

    const/16 v3, 0x12

    invoke-virtual {v1, p2, v3, v0}, Lf3/r;->u(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V

    :cond_25
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_26

    goto :goto_13

    :cond_26
    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->muted:Z

    if-eqz v0, :cond_27

    :goto_13
    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->muted:Z

    move-object v1, p1

    check-cast v1, Lf3/r;

    const/16 v3, 0x13

    invoke-virtual {v1, p2, v3, v0}, Lf3/r;->s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V

    :cond_27
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_28

    goto :goto_14

    :cond_28
    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->launchAnimation:Z

    if-eq v0, v2, :cond_29

    :goto_14
    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->launchAnimation:Z

    move-object v1, p1

    check-cast v1, Lf3/r;

    const/16 v3, 0x14

    invoke-virtual {v1, p2, v3, v0}, Lf3/r;->s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V

    :cond_29
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_2a

    goto :goto_15

    :cond_2a
    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->launchSound:Z

    if-eq v0, v2, :cond_2b

    :goto_15
    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->launchSound:Z

    move-object v1, p1

    check-cast v1, Lf3/r;

    const/16 v2, 0x15

    invoke-virtual {v1, p2, v2, v0}, Lf3/r;->s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V

    :cond_2b
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_2c

    goto :goto_16

    :cond_2c
    iget v0, p0, Lcom/ar/music/app/data/Settings;->launchDuration:F

    const v1, 0x40333333    # 2.8f

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_2d

    :goto_16
    iget p0, p0, Lcom/ar/music/app/data/Settings;->launchDuration:F

    check-cast p1, Lf3/r;

    const/16 v0, 0x16

    invoke-virtual {p1, p2, v0, p0}, Lf3/r;->u(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V

    :cond_2d
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Settings;->theme:Ljava/lang/String;

    return-object v0
.end method

.method public final component10()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->reducedMotion:Z

    return v0
.end method

.method public final component11()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Settings;->artworkTransition:Ljava/lang/String;

    return-object v0
.end method

.method public final component12()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Settings;->lyricStyle:Ljava/lang/String;

    return-object v0
.end method

.method public final component13()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->visualizer:Z

    return v0
.end method

.method public final component14()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->crossfade:I

    return v0
.end method

.method public final component15()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->gapless:Z

    return v0
.end method

.method public final component16()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->playbackSpeed:F

    return v0
.end method

.method public final component17()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->equalizerEnabled:Z

    return v0
.end method

.method public final component18()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/Settings;->equalizer:Ljava/util/List;

    return-object v0
.end method

.method public final component19()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->volume:F

    return v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Settings;->quality:Ljava/lang/String;

    return-object v0
.end method

.method public final component20()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->muted:Z

    return v0
.end method

.method public final component21()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->launchAnimation:Z

    return v0
.end method

.method public final component22()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->launchSound:Z

    return v0
.end method

.method public final component23()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->launchDuration:F

    return v0
.end method

.method public final component3()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->glassIntensity:F

    return v0
.end method

.method public final component4()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->frostIntensity:F

    return v0
.end method

.method public final component5()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->refractionIntensity:F

    return v0
.end method

.method public final component6()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->reflectionIntensity:F

    return v0
.end method

.method public final component7()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->thicknessIntensity:F

    return v0
.end method

.method public final component8()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->animationSpeed:F

    return v0
.end method

.method public final component9()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->physicsSensitivity:F

    return v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZF)Lcom/ar/music/app/data/Settings;
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "FFFFFFFZ",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "ZIZFZ",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;FZZZF)",
            "Lcom/ar/music/app/data/Settings;"
        }
    .end annotation

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    move/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move/from16 v8, p8

    move/from16 v9, p9

    move/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move/from16 v13, p13

    move/from16 v14, p14

    move/from16 v15, p15

    move/from16 v16, p16

    move/from16 v17, p17

    move-object/from16 v18, p18

    move/from16 v19, p19

    move/from16 v20, p20

    move/from16 v21, p21

    move/from16 v22, p22

    move/from16 v23, p23

    const-string v0, "theme"

    move-object/from16 v24, v1

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "quality"

    move-object/from16 v1, p2

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artworkTransition"

    move-object/from16 v1, p11

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "lyricStyle"

    move-object/from16 v1, p12

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "equalizer"

    move-object/from16 v1, p18

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v25, Lcom/ar/music/app/data/Settings;

    move-object/from16 v0, v25

    move-object/from16 v1, v24

    invoke-direct/range {v0 .. v23}, Lcom/ar/music/app/data/Settings;-><init>(Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZF)V

    return-object v25
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/Settings;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/Settings;

    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->theme:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Settings;->theme:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->quality:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Settings;->quality:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget v1, p0, Lcom/ar/music/app/data/Settings;->glassIntensity:F

    iget v3, p1, Lcom/ar/music/app/data/Settings;->glassIntensity:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_4

    return v2

    :cond_4
    iget v1, p0, Lcom/ar/music/app/data/Settings;->frostIntensity:F

    iget v3, p1, Lcom/ar/music/app/data/Settings;->frostIntensity:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_5

    return v2

    :cond_5
    iget v1, p0, Lcom/ar/music/app/data/Settings;->refractionIntensity:F

    iget v3, p1, Lcom/ar/music/app/data/Settings;->refractionIntensity:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_6

    return v2

    :cond_6
    iget v1, p0, Lcom/ar/music/app/data/Settings;->reflectionIntensity:F

    iget v3, p1, Lcom/ar/music/app/data/Settings;->reflectionIntensity:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_7

    return v2

    :cond_7
    iget v1, p0, Lcom/ar/music/app/data/Settings;->thicknessIntensity:F

    iget v3, p1, Lcom/ar/music/app/data/Settings;->thicknessIntensity:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_8

    return v2

    :cond_8
    iget v1, p0, Lcom/ar/music/app/data/Settings;->animationSpeed:F

    iget v3, p1, Lcom/ar/music/app/data/Settings;->animationSpeed:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_9

    return v2

    :cond_9
    iget v1, p0, Lcom/ar/music/app/data/Settings;->physicsSensitivity:F

    iget v3, p1, Lcom/ar/music/app/data/Settings;->physicsSensitivity:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_a

    return v2

    :cond_a
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->reducedMotion:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/Settings;->reducedMotion:Z

    if-eq v1, v3, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->artworkTransition:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Settings;->artworkTransition:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    return v2

    :cond_c
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->lyricStyle:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Settings;->lyricStyle:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    return v2

    :cond_d
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->visualizer:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/Settings;->visualizer:Z

    if-eq v1, v3, :cond_e

    return v2

    :cond_e
    iget v1, p0, Lcom/ar/music/app/data/Settings;->crossfade:I

    iget v3, p1, Lcom/ar/music/app/data/Settings;->crossfade:I

    if-eq v1, v3, :cond_f

    return v2

    :cond_f
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->gapless:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/Settings;->gapless:Z

    if-eq v1, v3, :cond_10

    return v2

    :cond_10
    iget v1, p0, Lcom/ar/music/app/data/Settings;->playbackSpeed:F

    iget v3, p1, Lcom/ar/music/app/data/Settings;->playbackSpeed:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_11

    return v2

    :cond_11
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->equalizerEnabled:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/Settings;->equalizerEnabled:Z

    if-eq v1, v3, :cond_12

    return v2

    :cond_12
    iget-object v1, p0, Lcom/ar/music/app/data/Settings;->equalizer:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/Settings;->equalizer:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    return v2

    :cond_13
    iget v1, p0, Lcom/ar/music/app/data/Settings;->volume:F

    iget v3, p1, Lcom/ar/music/app/data/Settings;->volume:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_14

    return v2

    :cond_14
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->muted:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/Settings;->muted:Z

    if-eq v1, v3, :cond_15

    return v2

    :cond_15
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->launchAnimation:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/Settings;->launchAnimation:Z

    if-eq v1, v3, :cond_16

    return v2

    :cond_16
    iget-boolean v1, p0, Lcom/ar/music/app/data/Settings;->launchSound:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/Settings;->launchSound:Z

    if-eq v1, v3, :cond_17

    return v2

    :cond_17
    iget v1, p0, Lcom/ar/music/app/data/Settings;->launchDuration:F

    iget p1, p1, Lcom/ar/music/app/data/Settings;->launchDuration:F

    invoke-static {v1, p1}, Ljava/lang/Float;->compare(FF)I

    move-result p1

    if-eqz p1, :cond_18

    return v2

    :cond_18
    return v0
.end method

.method public final getAnimationSpeed()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->animationSpeed:F

    return v0
.end method

.method public final getArtworkTransition()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Settings;->artworkTransition:Ljava/lang/String;

    return-object v0
.end method

.method public final getCrossfade()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->crossfade:I

    return v0
.end method

.method public final getEqualizer()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/Settings;->equalizer:Ljava/util/List;

    return-object v0
.end method

.method public final getEqualizerEnabled()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->equalizerEnabled:Z

    return v0
.end method

.method public final getFrostIntensity()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->frostIntensity:F

    return v0
.end method

.method public final getGapless()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->gapless:Z

    return v0
.end method

.method public final getGlassIntensity()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->glassIntensity:F

    return v0
.end method

.method public final getLaunchAnimation()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->launchAnimation:Z

    return v0
.end method

.method public final getLaunchDuration()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->launchDuration:F

    return v0
.end method

.method public final getLaunchSound()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->launchSound:Z

    return v0
.end method

.method public final getLyricStyle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Settings;->lyricStyle:Ljava/lang/String;

    return-object v0
.end method

.method public final getMuted()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->muted:Z

    return v0
.end method

.method public final getPhysicsSensitivity()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->physicsSensitivity:F

    return v0
.end method

.method public final getPlaybackSpeed()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->playbackSpeed:F

    return v0
.end method

.method public final getQuality()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Settings;->quality:Ljava/lang/String;

    return-object v0
.end method

.method public final getReducedMotion()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->reducedMotion:Z

    return v0
.end method

.method public final getReflectionIntensity()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->reflectionIntensity:F

    return v0
.end method

.method public final getRefractionIntensity()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->refractionIntensity:F

    return v0
.end method

.method public final getTheme()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Settings;->theme:Ljava/lang/String;

    return-object v0
.end method

.method public final getThicknessIntensity()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->thicknessIntensity:F

    return v0
.end method

.method public final getVisualizer()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Settings;->visualizer:Z

    return v0
.end method

.method public final getVolume()F
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Settings;->volume:F

    return v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/Settings;->theme:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/Settings;->quality:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget v2, p0, Lcom/ar/music/app/data/Settings;->glassIntensity:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v2, p0, Lcom/ar/music/app/data/Settings;->frostIntensity:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v2, p0, Lcom/ar/music/app/data/Settings;->refractionIntensity:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v2, p0, Lcom/ar/music/app/data/Settings;->reflectionIntensity:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v2, p0, Lcom/ar/music/app/data/Settings;->thicknessIntensity:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v2, p0, Lcom/ar/music/app/data/Settings;->animationSpeed:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v2, p0, Lcom/ar/music/app/data/Settings;->physicsSensitivity:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/Settings;->reducedMotion:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Settings;->artworkTransition:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Settings;->lyricStyle:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/Settings;->visualizer:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget v2, p0, Lcom/ar/music/app/data/Settings;->crossfade:I

    invoke-static {v2, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/Settings;->gapless:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget v2, p0, Lcom/ar/music/app/data/Settings;->playbackSpeed:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/Settings;->equalizerEnabled:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Settings;->equalizer:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget v2, p0, Lcom/ar/music/app/data/Settings;->volume:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/Settings;->muted:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/Settings;->launchAnimation:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/Settings;->launchSound:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget v1, p0, Lcom/ar/music/app/data/Settings;->launchDuration:F

    invoke-static {v1}, Ljava/lang/Float;->hashCode(F)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 26

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/ar/music/app/data/Settings;->theme:Ljava/lang/String;

    iget-object v2, v0, Lcom/ar/music/app/data/Settings;->quality:Ljava/lang/String;

    iget v3, v0, Lcom/ar/music/app/data/Settings;->glassIntensity:F

    iget v4, v0, Lcom/ar/music/app/data/Settings;->frostIntensity:F

    iget v5, v0, Lcom/ar/music/app/data/Settings;->refractionIntensity:F

    iget v6, v0, Lcom/ar/music/app/data/Settings;->reflectionIntensity:F

    iget v7, v0, Lcom/ar/music/app/data/Settings;->thicknessIntensity:F

    iget v8, v0, Lcom/ar/music/app/data/Settings;->animationSpeed:F

    iget v9, v0, Lcom/ar/music/app/data/Settings;->physicsSensitivity:F

    iget-boolean v10, v0, Lcom/ar/music/app/data/Settings;->reducedMotion:Z

    iget-object v11, v0, Lcom/ar/music/app/data/Settings;->artworkTransition:Ljava/lang/String;

    iget-object v12, v0, Lcom/ar/music/app/data/Settings;->lyricStyle:Ljava/lang/String;

    iget-boolean v13, v0, Lcom/ar/music/app/data/Settings;->visualizer:Z

    iget v14, v0, Lcom/ar/music/app/data/Settings;->crossfade:I

    iget-boolean v15, v0, Lcom/ar/music/app/data/Settings;->gapless:Z

    move/from16 v16, v15

    iget v15, v0, Lcom/ar/music/app/data/Settings;->playbackSpeed:F

    move/from16 v17, v15

    iget-boolean v15, v0, Lcom/ar/music/app/data/Settings;->equalizerEnabled:Z

    move/from16 v18, v15

    iget-object v15, v0, Lcom/ar/music/app/data/Settings;->equalizer:Ljava/util/List;

    move-object/from16 v19, v15

    iget v15, v0, Lcom/ar/music/app/data/Settings;->volume:F

    move/from16 v20, v15

    iget-boolean v15, v0, Lcom/ar/music/app/data/Settings;->muted:Z

    move/from16 v21, v15

    iget-boolean v15, v0, Lcom/ar/music/app/data/Settings;->launchAnimation:Z

    move/from16 v22, v15

    iget-boolean v15, v0, Lcom/ar/music/app/data/Settings;->launchSound:Z

    move/from16 v23, v15

    iget v15, v0, Lcom/ar/music/app/data/Settings;->launchDuration:F

    const-string v0, "Settings(theme="

    move/from16 v24, v15

    const-string v15, ", quality="

    move/from16 v25, v14

    const-string v14, ", glassIntensity="

    invoke-static {v0, v1, v15, v2, v14}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", frostIntensity="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", refractionIntensity="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", reflectionIntensity="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", thicknessIntensity="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", animationSpeed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", physicsSensitivity="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", reducedMotion="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", artworkTransition="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", lyricStyle="

    const-string v2, ", visualizer="

    invoke-static {v0, v11, v1, v12, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", crossfade="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v25

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", gapless="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v16

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", playbackSpeed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v17

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", equalizerEnabled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v18

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", equalizer="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", volume="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v20

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", muted="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v21

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", launchAnimation="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v22

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", launchSound="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v23

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", launchDuration="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v24

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
