.class public final Lcom/ar/music/app/data/Settings$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/Settings;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LE2/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ar/music/app/data/Settings$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getEQ_BASS()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/ar/music/app/data/Settings;->access$getEQ_BASS$cp()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final getEQ_BRIGHT()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/ar/music/app/data/Settings;->access$getEQ_BRIGHT$cp()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final getEQ_FLAT()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/ar/music/app/data/Settings;->access$getEQ_FLAT$cp()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final getEQ_WARM()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/ar/music/app/data/Settings;->access$getEQ_WARM$cp()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final getSPEEDS()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/ar/music/app/data/Settings;->access$getSPEEDS$cp()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final serializer()Lkotlinx/serialization/KSerializer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/Settings$$serializer;->INSTANCE:Lcom/ar/music/app/data/Settings$$serializer;

    return-object v0
.end method
